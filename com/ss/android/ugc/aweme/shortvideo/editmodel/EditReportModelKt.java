package com.ss.android.ugc.aweme.shortvideo.editmodel;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.AwemeAigcStruct;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class EditReportModelKt {
    public static final String LJI(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return LJFF(effect, "effect_support_input_resource");
    }

    public static final String getAIType(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        return LJFF(effect, "AIType");
    }

    public static final boolean LJIIIIZZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (!Intrinsics.areEqual(str, "lora_ai") && !Intrinsics.areEqual(str, "lora_ai_ugc")) {
            return false;
        }
        return true;
    }

    public static final boolean LIZIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return new JSONObject(str).optBoolean("isAI", false);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi4.edi10", "gbooex", "org/json/JSONException", ProfileManager.VERSION);
            return false;
        }
    }

    public static final boolean LIZLLL(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String extra = effect.getExtra();
        String str = "";
        if (extra == null) {
            extra = "";
        }
        if (!LIZIZ(extra)) {
            String sdkExtra = effect.getSdkExtra();
            if (sdkExtra != null) {
                str = sdkExtra;
            }
            if (!LIZIZ(str)) {
                return false;
            }
            return true;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final boolean LJIIIZ(String str) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = null;
        if (str != null) {
            try {
                JSONObject jSONObject3 = new JSONObject(str);
                Result.m1866constructorimpl(jSONObject3);
                jSONObject = jSONObject3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.edi4.edi10", "optExtraBooleanField", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                jSONObject = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(jSONObject)) {
                jSONObject2 = jSONObject;
            }
            jSONObject2 = jSONObject2;
        }
        if (jSONObject2 == null) {
            return false;
        }
        return jSONObject2.optBoolean("effect_inherit", false);
    }

    public static final int aigcType(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        int iHashCode = str.hashCode();
        if (iHashCode != -1005044597) {
            if (iHashCode != 352251029) {
                if (iHashCode == 1812565351 && str.equals("lora_ai_ugc")) {
                    return 6;
                }
                return -1;
            }
            if (str.equals("lora_ai")) {
                return 4;
            }
            return -1;
        }
        if (str.equals("aidance")) {
            return 3;
        }
        return -1;
    }

    public static final Pair<Integer, Integer> LIZJ(Effect effect) {
        int iOptInt;
        Intrinsics.checkNotNullParameter(effect, "<this>");
        String sdkExtra = effect.getSdkExtra();
        if (sdkExtra == null) {
            return null;
        }
        int iOptInt2 = 0;
        if (!StringsKt__StringsKt.contains$default((CharSequence) sdkExtra, (CharSequence) "pl", false, 2, (Object) null) || !StringsKt__StringsKt.contains$default((CharSequence) sdkExtra, (CharSequence) "alg", false, 2, (Object) null)) {
            return null;
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(sdkExtra).optJSONObject("pl");
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has("min_count") && jSONObjectOptJSONObject.has("max_count")) {
                iOptInt2 = jSONObjectOptJSONObject.optInt("min_count");
                try {
                    iOptInt = jSONObjectOptJSONObject.optInt("max_count");
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi4.edi10", "gcoulim", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    iOptInt = 0;
                    return new Pair<>(Integer.valueOf(iOptInt2), Integer.valueOf(iOptInt));
                }
            } else {
                iOptInt = 0;
            }
        } catch (Exception e2) {
            e = e2;
            iOptInt2 = 0;
        }
        return new Pair<>(Integer.valueOf(iOptInt2), Integer.valueOf(iOptInt));
    }

    public static final String LJ(String savePath) {
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(savePath);
        sb.append("cover.png");
        String strRelease = StringBuilderCache.release(sb);
        if (FileUtils.LIZJ(strRelease)) {
            return strRelease;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(savePath);
        sb2.append("image_0.png");
        String strRelease2 = StringBuilderCache.release(sb2);
        if (FileUtils.LIZJ(strRelease2)) {
            return strRelease2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(savePath);
        sb3.append("image_1.png");
        String strRelease3 = StringBuilderCache.release(sb3);
        if (FileUtils.LIZJ(strRelease3)) {
            return strRelease3;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(savePath);
        sb4.append("reI.png");
        String strRelease4 = StringBuilderCache.release(sb4);
        if (FileUtils.LIZJ(strRelease4)) {
            return strRelease4;
        }
        return "";
    }

    public static final String LJFF(Effect effect, String str) {
        String strOptString = null;
        if (effect == null) {
            return null;
        }
        if (!TextUtils.isEmpty(effect.getSdkExtra())) {
            try {
                strOptString = new JSONObject(effect.getSdkExtra()).optString(str);
                return strOptString;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi4.edi10", "gstrsdkex", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        return strOptString;
    }

    public static final AwemeAigcStruct LJIIJ(EditPageSlideEffectMobModel editPageSlideEffectMobModel, AigcInfoModel aigcInfoModel) {
        boolean zAreEqual;
        String templateId;
        String aIType;
        String aIType2;
        Intrinsics.checkNotNullParameter(editPageSlideEffectMobModel, "<this>");
        String strLIZ = LIZ(editPageSlideEffectMobModel, aigcInfoModel);
        Integer numValueOf = Integer.valueOf(editPageSlideEffectMobModel.isAICreationProp() ? 1 : 0);
        AICreationEditModel aiCreationEditModel = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel != null) {
            zAreEqual = Intrinsics.areEqual(aiCreationEditModel.isAISuite(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String customizedPropId = null;
        if (zAreEqual) {
            Effect effect = editPageSlideEffectMobModel.getEffect();
            if (effect != null) {
                templateId = effect.getEffectId();
            } else {
                templateId = null;
            }
        } else {
            templateId = editPageSlideEffectMobModel.getTemplateId();
        }
        AICreationEditModel aiCreationEditModel2 = editPageSlideEffectMobModel.getAiCreationEditModel();
        if (aiCreationEditModel2 != null && Intrinsics.areEqual(aiCreationEditModel2.isAISuite(), Boolean.TRUE)) {
            Effect effect2 = editPageSlideEffectMobModel.getEffect();
            if (effect2 != null) {
                customizedPropId = effect2.getEffectId();
            }
        } else {
            customizedPropId = editPageSlideEffectMobModel.getCustomizedPropId();
            if (customizedPropId == null) {
                customizedPropId = editPageSlideEffectMobModel.getEffectListString();
            }
        }
        Effect effect3 = editPageSlideEffectMobModel.getEffect();
        int iAigcType = -1;
        if (effect3 != null && (aIType2 = getAIType(effect3)) != null && aigcType(aIType2) == -1) {
            AICreationEditModel aiCreationEditModel3 = editPageSlideEffectMobModel.getAiCreationEditModel();
            if (aiCreationEditModel3 != null) {
                iAigcType = aiCreationEditModel3.getAigcType();
            }
        } else {
            Effect effect4 = editPageSlideEffectMobModel.getEffect();
            if (effect4 != null && (aIType = getAIType(effect4)) != null) {
                iAigcType = aigcType(aIType);
            }
        }
        return new AwemeAigcStruct(numValueOf, templateId, customizedPropId, Integer.valueOf(iAigcType), null, strLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x0091 A[Catch: Exception -> 0x01a7, TryCatch #0 {Exception -> 0x01a7, blocks: (B:3:0x0006, B:5:0x000c, B:9:0x0016, B:13:0x001f, B:17:0x0026, B:19:0x002c, B:21:0x0032, B:24:0x003a, B:28:0x0043, B:32:0x004a, B:34:0x0050, B:35:0x0054, B:37:0x005a, B:38:0x005e, B:42:0x006a, B:49:0x007f, B:55:0x0091, B:56:0x0096, B:58:0x009e, B:52:0x0088, B:59:0x00a1, B:61:0x00a7, B:63:0x00ad, B:64:0x00b2, B:66:0x00b8, B:69:0x00c0, B:74:0x00cb, B:76:0x00d1, B:78:0x00d7, B:81:0x00df, B:83:0x00e7, B:84:0x00eb, B:86:0x00f1, B:88:0x00f9, B:89:0x00fd, B:90:0x0100, B:92:0x0106, B:94:0x010c, B:96:0x0112, B:97:0x011b, B:99:0x0123, B:101:0x0129, B:107:0x0136, B:109:0x013b, B:111:0x0141, B:113:0x0147, B:116:0x014f, B:120:0x0158, B:124:0x015f, B:126:0x0165, B:128:0x016b, B:131:0x0173, B:135:0x017c, B:139:0x0183, B:140:0x0188, B:145:0x019a), top: B:154:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZ(com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r9, com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt.LIZ(com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel, com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.ugc.aweme.AwemeAigcStruct LJIIJJI(com.ss.ugc.aweme.creative.RecordSegmentStickerModel r11, com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel r12, com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel r13) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r3 = r11.getAigcType()
            r2 = 1
            r6 = 0
            r5 = 0
            if (r3 == 0) goto L94
            java.lang.String r1 = "real_camera_ai"
            r0 = 2
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r3, r1, r5, r0, r6)
            if (r0 != r2) goto L94
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L54
            r2.<init>()     // Catch: java.lang.Throwable -> L54
            java.lang.String r0 = r11.getEffectExtra()     // Catch: java.lang.Throwable -> L54
            boolean r0 = LJIIIZ(r0)     // Catch: java.lang.Throwable -> L54
            if (r0 == 0) goto L39
            java.lang.String r0 = r11.getEffectExtra()     // Catch: java.lang.Throwable -> L54
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L54
            if (r0 != 0) goto L39
            java.lang.String r1 = "effect_extra"
            java.lang.String r0 = r11.getEffectExtra()     // Catch: java.lang.Throwable -> L54
            r2.put(r1, r0)     // Catch: java.lang.Throwable -> L54
        L39:
            java.lang.String r8 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)     // Catch: java.lang.Throwable -> L54
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: java.lang.Throwable -> L54
            int r0 = r8.length()     // Catch: java.lang.Throwable -> L54
            if (r0 <= 0) goto L52
            java.lang.String r0 = "{}"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r8, r0)     // Catch: java.lang.Throwable -> L54
            if (r0 != 0) goto L52
        L4e:
            kotlin.Result.m1866constructorimpl(r8)     // Catch: java.lang.Throwable -> L54
            goto L67
        L52:
            r8 = r6
            goto L4e
        L54:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.sho.edi4.edi10"
            java.lang.String r0 = "buaigiex"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r8 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r8)
        L67:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r8)
            if (r0 == 0) goto L6e
            r8 = r6
        L6e:
            java.lang.String r8 = (java.lang.String) r8
            com.ss.ugc.aweme.AwemeAigcStruct r2 = new com.ss.ugc.aweme.AwemeAigcStruct
            java.lang.Integer r3 = java.lang.Integer.valueOf(r5)
            java.lang.String r4 = r11.getOriginalPropId()
            java.lang.String r5 = r11.getStickerId()
            java.lang.String r0 = r11.getAigcType()
            if (r0 == 0) goto L8c
            int r0 = aigcType(r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        L8c:
            java.lang.String r7 = r11.getAigcType()
            r2.<init>(r3, r4, r5, r6, r7, r8)
            return r2
        L94:
            if (r12 == 0) goto Lbc
            java.lang.String r13 = LIZ(r12, r13)
        L9a:
            com.ss.ugc.aweme.AwemeAigcStruct r7 = new com.ss.ugc.aweme.AwemeAigcStruct
            java.lang.Integer r8 = java.lang.Integer.valueOf(r2)
            java.lang.String r9 = r11.getOriginalPropId()
            java.lang.String r10 = r11.getStickerId()
            java.lang.String r0 = r11.getAigcType()
            if (r0 == 0) goto Lb6
            int r0 = aigcType(r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
        Lb6:
            r12 = 0
            r11 = r6
            r7.<init>(r8, r9, r10, r11, r12, r13)
            return r7
        Lbc:
            r13 = r6
            goto L9a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModelKt.LJIIJJI(com.ss.ugc.aweme.creative.RecordSegmentStickerModel, com.ss.android.ugc.aweme.shortvideo.editmodel.EditPageSlideEffectMobModel, com.ss.android.ugc.aweme.shortvideo.editmodel.AigcInfoModel):com.ss.ugc.aweme.AwemeAigcStruct");
    }

    public static final boolean LJII(SlideGenericTemplateModel slideGenericTemplateModel, String str, float f, float f2, float f3, float f4) {
        List<SlotInfo> slotInfo;
        Object next;
        boolean z;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(slideGenericTemplateModel, "<this>");
        if (str == null || (slotInfo = slideGenericTemplateModel.getSlotInfo()) == null) {
            return false;
        }
        Iterator<T> it = slotInfo.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((SlotInfo) next).getSlotUuid(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        SlotInfo slotInfo2 = (SlotInfo) next;
        if (slotInfo2 == null) {
            return false;
        }
        if (f == slotInfo2.getFitScale()) {
            z = true;
        } else {
            z = false;
        }
        boolean z4 = !z;
        if (f2 == slotInfo2.getFitTransX() && f3 == slotInfo2.getFitTransY()) {
            z2 = false;
        } else {
            z2 = true;
        }
        if (f4 == slotInfo2.getFitRotate()) {
            z3 = true;
        } else {
            z3 = false;
        }
        boolean z5 = !z3;
        if (!z4 && !z2 && !z5) {
            return false;
        }
        return true;
    }
}
