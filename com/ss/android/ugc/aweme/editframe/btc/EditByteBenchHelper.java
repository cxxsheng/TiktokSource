package com.ss.android.ugc.aweme.editframe.btc;

import X.C0IJ9;
import X.C0R9I;
import X.C705730RfU;
import X.C705740RfV;
import X.C711390Roc;
import X.C711530Roq;
import X.C748030TFu;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IPublishPrivacyPermissionBizService;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.model.EditPageModelExtension;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class EditByteBenchHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ() {
        C705730RfU.LIZ("edit_page", AFLambdaS314S0000000_16.get$arr$(186));
    }

    public static void LIZJ() {
        C0R9I.LIZ("[EditByteBenchManager:registerEditAdvanceFeature]");
        C705730RfU.LIZIZ("edit_page", "edit_is_advance_edit");
        C705730RfU.LIZ("edit_page", AFLambdaS314S0000000_16.get$arr$(187));
    }

    public static void LJFF() {
        C0R9I.LIZ("[EditByteBenchManager:unregisterEditAdvanceFeature]");
        C705730RfU.LIZIZ("edit_page", "edit_is_advance_edit");
        C705730RfU.LIZ("edit_page", AFLambdaS314S0000000_16.get$arr$(188));
    }

    public static void LIZLLL(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        String shootWay = model.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        String strLJIJJ = VideoPublishEditModelExtKt.LJIJJ(model);
        String strLJIL = VideoPublishEditModelExtKt.LJIL(model);
        Pair<Integer, Integer> pairLJJLIIIJ = MobUtilsKt.LJJLIIIJ(model);
        String strLJ = EditPageModelExtension.LJ(model);
        int iLIZJ = EditPageModelExtension.LIZJ(model);
        int iLIZLLL = EditPageModelExtension.LIZLLL(model);
        long jLIZ = C711390Roc.LIZ(model.getPreviewInfo());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[EditByteBenchManager:registerEditPageFeature1] shootWay:");
        sb.append(shootWay);
        sb.append(", contentSource:");
        sb.append(strLJIJJ);
        sb.append(", contentType:");
        sb.append(strLJIL);
        sb.append(", videoCnt:");
        sb.append(pairLJJLIIIJ.getFirst().intValue());
        sb.append(", picCnt: ");
        sb.append(pairLJJLIIIJ.getSecond().intValue());
        sb.append(", originalResolution: ");
        sb.append(strLJ);
        sb.append(", originalBitrate: ");
        sb.append(iLIZJ);
        sb.append(", originalCodecType: ");
        sb.append(iLIZLLL);
        sb.append(", videoLength: ");
        sb.append(jLIZ);
        sb.append(", ");
        C0R9I.LIZ(StringBuilderCache.release(sb));
        LIZ(pairLJJLIIIJ.getFirst().intValue(), pairLJJLIIIJ.getSecond().intValue(), iLIZJ, jLIZ, shootWay, strLJIJJ, strLJIL, iLIZLLL, strLJ);
    }

    public static void LJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        String shootWay = creationData.getEditReportModel().getShootWay();
        if (shootWay == null) {
            shootWay = "";
        }
        String strLJJIJLIJ = CreationReviewerExtKt.LJJIJLIJ(creationData);
        String strLJJIL = CreationReviewerExtKt.LJJIL(creationData);
        C711530Roq mediaCount = creationData.getEditorData().getMediaCount();
        String strLJJLL = CreationReviewerExtKt.LJJLL(creationData);
        int iLJJLJ = CreationReviewerExtKt.LJJLJ(creationData);
        int iLJJLJLI = CreationReviewerExtKt.LJJLJLI(creationData);
        int iK0 = CreationReviewerExtKt.K0(creationData);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[EditByteBenchManager:registerEditPageFeature2] shootWay:");
        sb.append(shootWay);
        sb.append(", contentSource:");
        sb.append(strLJJIJLIJ);
        sb.append(", contentType:");
        sb.append(strLJJIL);
        sb.append(", videoCnt:");
        sb.append(mediaCount.LIZ);
        sb.append(", picCnt: ");
        sb.append(mediaCount.LIZIZ);
        sb.append(", originalResolution: ");
        sb.append(strLJJLL);
        sb.append(", originalBitrate: ");
        sb.append(iLJJLJ);
        sb.append(", originalCodecType: ");
        sb.append(iLJJLJLI);
        sb.append(", videoLength: ");
        sb.append(iK0);
        sb.append(", ");
        C0R9I.LIZ(StringBuilderCache.release(sb));
        LIZ(mediaCount.LIZ, mediaCount.LIZIZ, iLJJLJ, iK0, shootWay, strLJJIJLIJ, strLJJIL, iLJJLJLI, strLJJLL);
    }

    public static void LIZ(final int i, final int i2, final int i3, final long j, final String str, final String str2, final String str3, final int i4, final String str4) {
        IPublishPrivacyPermissionBizService iPublishPrivacyPermissionBizServicePublishPrivacyPermissionService;
        C748030TFu publishKevaProxy;
        String[] strArrLJI;
        C705730RfU.LIZ("edit_page", new Function0<C705740RfV>() { // from class: com.ss.android.ugc.aweme.editframe.btc.EditByteBenchHelper$innerRegisterEditPageFeature$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C705740RfV invoke() throws JSONException {
                C705740RfV c705740RfV = new C705740RfV();
                String str5 = str;
                String str6 = str2;
                String str7 = str3;
                int i5 = i;
                int i6 = i2;
                String str8 = str4;
                int i7 = i3;
                int i8 = i4;
                long j2 = j;
                c705740RfV.LIZIZ(str5, "edit_shoot_way");
                c705740RfV.LIZIZ(str6, "edit_content_source");
                c705740RfV.LIZIZ(str7, "edit_content_type");
                c705740RfV.LIZ(0, "edit_is_advance_edit");
                c705740RfV.LIZ(i5, "edit_video_cnt");
                c705740RfV.LIZ(i6, "edit_pic_cnt");
                c705740RfV.LIZIZ(str8, "original_resolution");
                c705740RfV.LIZ(i7, "original_bitrate");
                c705740RfV.LIZ(i8, "original_codec_type");
                c705740RfV.LIZ.put("video_length", j2);
                c705740RfV.LIZIZ = true;
                return c705740RfV;
            }
        });
        long j2 = 1048576;
        String strValueOf = String.valueOf(DeviceInfo.getAvailableInternalStorageSize() / j2);
        C0IJ9.LIZ("remain_storage_mb", strValueOf);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update ByteBench feature, remain_storage_mb: ");
        sb.append(strValueOf);
        C0R9I.LIZ(StringBuilderCache.release(sb));
        String strValueOf2 = String.valueOf(DeviceInfo.getTotalInternalStorageSize() / j2);
        C0IJ9.LIZ("total_storage_mb", strValueOf2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update ByteBench feature, total_storage_mb: ");
        sb2.append(strValueOf2);
        C0R9I.LIZ(StringBuilderCache.release(sb2));
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && (iPublishPrivacyPermissionBizServicePublishPrivacyPermissionService = orNull.publishPrivacyPermissionService()) != null && (publishKevaProxy = iPublishPrivacyPermissionBizServicePublishPrivacyPermissionService.getPublishKevaProxy()) != null && (strArrLJI = publishKevaProxy.LJI()) != null) {
            int i5 = 0;
            for (String str5 : strArrLJI) {
                if (Intrinsics.areEqual(str5, "0")) {
                    i5++;
                }
            }
            String strValueOf3 = String.valueOf(Integer.valueOf(i5));
            C0IJ9.LIZ("recent_publish_result_success", strValueOf3);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("update ByteBench feature, recent_publish_result_success: ");
            sb3.append(strValueOf3);
            C0R9I.LIZ(StringBuilderCache.release(sb3));
            int i6 = 0;
            for (String str6 : strArrLJI) {
                if (true ^ Intrinsics.areEqual(str6, "0")) {
                    i6++;
                }
            }
            String strValueOf4 = String.valueOf(i6);
            C0IJ9.LIZ("recent_publish_result_fail", strValueOf4);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("update ByteBench feature, recent_publish_result_fail: ");
            sb4.append(strValueOf4);
            C0R9I.LIZ(StringBuilderCache.release(sb4));
            int i7 = 0;
            for (String str7 : strArrLJI) {
                if (Intrinsics.areEqual(str7, "-211") || Intrinsics.areEqual(str7, "-214")) {
                    i7++;
                }
            }
            String strValueOf5 = String.valueOf(i7);
            C0IJ9.LIZ("recent_publish_result_hw_error", strValueOf5);
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("update ByteBench feature, recent_publish_result_hw_error: ");
            sb5.append(strValueOf5);
            C0R9I.LIZ(StringBuilderCache.release(sb5));
        }
    }
}
