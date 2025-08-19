package com.ss.android.ugc.aweme.tools.extract;

import X.C0T61;
import X.C0TRS;
import X.C0TVE;
import X.C0TVH;
import X.C0TVM;
import X.C0TVN;
import X.C0TVO;
import X.C0TVP;
import X.C0TVQ;
import X.C0TVR;
import X.C0TVS;
import X.C1776250wDM;
import X.C1G59;
import X.C676810QZw;
import X.InterfaceC712790Rqs;
import X.InterfaceC751100TRp;
import Y.ACallableS405S0100000_18;
import Y.AContinuationS667S0100000_18;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import bolts.Task;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.common.base.Function;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.comment.model.CommentVideoModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasExtra;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasInteractContext;
import com.ss.android.ugc.aweme.familiar.canvas.CanvasVideoData;
import com.ss.android.ugc.aweme.services.composer.common.BizDataSchemaCompat;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$2;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$6;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.utils.checker.handler.LinkHashMapWrapper;
import com.ss.android.ugc.aweme.shortvideo.model.ExtractFramesModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.LiveNoticeStruct;
import com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper;
import com.ss.android.ugc.aweme.tools.extract.checker.frame.UploadMonitorInfo;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.creation.BizData;
import com.ss.ugc.aweme.creative.QuickStoryModel;
import com.ss.ugc.aweme.social.SocialData;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS15S1101000_9;
import kotlin.jvm.internal.ALambdaS1S2102000_9;
import kotlin.jvm.internal.ALambdaS3S1102000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class UploadFrameMonitorHelper {
    public static UploadMonitorInfo LIZ;

    @JvmStatic
    public static final void LIZIZ() {
        LIZJ("end: video original frames audit", false);
    }

    @JvmStatic
    public static final void LJIJJ() {
        LIZJ("start: video original frames audit", false);
    }

    public static String LIZLLL() {
        List<C0TRS> uploadFrameInfoList;
        StringBuilder sb = new StringBuilder("{");
        UploadMonitorInfo uploadMonitorInfo = LIZ;
        if (uploadMonitorInfo != null && (uploadFrameInfoList = uploadMonitorInfo.getUploadFrameInfoList()) != null && (!uploadFrameInfoList.isEmpty())) {
            for (C0TRS c0trs : uploadFrameInfoList) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("d:");
                sb2.append(c0trs.LIZIZ);
                sb.append(StringBuilderCache.release(sb2));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(", s:");
                sb3.append(c0trs.LIZJ);
                sb.append(StringBuilderCache.release(sb3));
                sb.append(";");
            }
        }
        sb.append("}");
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @JvmStatic
    public static final void LIZJ(String str, boolean z) {
        if (str != null) {
            if (z) {
                C1G59.LJII(C1776250wDM.LIZIZ, "extract_frame", str);
            } else {
                C1G59.LIZLLL(C1776250wDM.LIZIZ, "extract_frame", str);
            }
        }
    }

    @JvmStatic
    public static final void LJ(Object obj, InterfaceC751100TRp interfaceC751100TRp) {
        if (obj instanceof CreationData) {
            if (SettingsManager.getInstance().getBooleanValue("enable_infini_frame_check", true)) {
                LJIJJ();
                Task.callInBackground(new ACallableS405S0100000_18(obj, 4)).continueWith(new AContinuationS667S0100000_18(obj, interfaceC751100TRp, 1), Task.UI_THREAD_EXECUTOR);
                return;
            }
            return;
        }
        if (!(obj instanceof VideoPublishEditModel)) {
            return;
        }
        LJIJJ();
        Task.callInBackground(new ACallableS405S0100000_18(obj, 5)).continueWith(new AContinuationS667S0100000_18(obj, interfaceC751100TRp, 2), Task.UI_THREAD_EXECUTOR);
    }

    public static void LJIIJJI(CreationData creationData, String mobKey) {
        String shootEnterFrom;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(mobKey, "mobKey");
        CreativeMonitorExperiment.LJFF(mobKey, C0T61.LIZJ(creationData), new ALambdaS135S1100000_9(creationData, mobKey, 57));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("content_type", CreationReviewerExtKt.LJJIL(creationData));
            jSONObject.put("aweme_type", CreationReviewerExtKt.LJJIJIL(creationData));
            EditReportModel editReportModel = creationData.getEditReportModel();
            String enterFrom = null;
            if (editReportModel != null) {
                shootEnterFrom = editReportModel.getShootEnterFrom();
            } else {
                shootEnterFrom = null;
            }
            jSONObject.put("shoot_way", shootEnterFrom);
            EditReportModel editReportModel2 = creationData.getEditReportModel();
            if (editReportModel2 != null) {
                enterFrom = editReportModel2.getEnterFrom();
            }
            jSONObject.put("enter_from", enterFrom);
            LIZ(jSONObject, creationData, mobKey);
            TerminalMonitor.monitorDuration(mobKey, new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.upl6", "mofrachqps", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void LJFF(BaseShortVideoContext baseShortVideoContext, final LinkHashMapWrapper linkHashMapWrapper) {
        int iIntValue;
        int iIntValue2;
        String str = "";
        if (baseShortVideoContext instanceof CreationData) {
            if (SettingsManager.getInstance().getBooleanValue("enable_infini_frame_check", true)) {
                LJIJJ();
                final CreationData creationData = (CreationData) baseShortVideoContext;
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                ArrayList arrayList = (ArrayList) C0TVO.LIZ;
                arrayList.clear();
                arrayList.add(new InterfaceC712790Rqs(creationData, linkHashMapWrapper) { // from class: X.0Rqn
                    public final CreationData LIZ;
                    public final LinkedHashMap<String, String> LIZIZ;
                    public final HashMap<Integer, List<String>> LIZJ;
                    public JSONObject LIZLLL;

                    @Override // X.InterfaceC712790Rqs
                    public final boolean needCheck() {
                        return true;
                    }

                    @Override // X.InterfaceC712790Rqs
                    public final Pair<Integer, String> LIZ() {
                        Object objOpt;
                        Integer num;
                        Object objOpt2;
                        List<Object> list;
                        List list2;
                        JSONArray jSONArray;
                        String str2 = this.LIZIZ.get("sticker_text");
                        if (!TextUtils.isEmpty(str2)) {
                            UploadFrameMonitorHelper.LJIIJJI(this.LIZ, "av_extra_text_frame_qps");
                            try {
                                JSONArray jSONArray2 = new JSONArray(str2);
                                int length = jSONArray2.length();
                                for (int i = 0; i < length; i++) {
                                    Pair pairLIZIZ = C703560Rbz.LIZIZ(this.LIZ, JSONArrayProtectorUtils.getJSONObject(jSONArray2, i));
                                    if (((Number) pairLIZIZ.getFirst()).intValue() == 10401) {
                                        Object first = pairLIZIZ.getFirst();
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("source text:");
                                        sb.append(str2);
                                        sb.append(", extra msg:");
                                        sb.append((String) pairLIZIZ.getSecond());
                                        return new Pair<>(first, StringBuilderCache.release(sb));
                                    }
                                    JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i);
                                    if (jSONObject != null) {
                                        objOpt = jSONObject.opt("type");
                                    } else {
                                        objOpt = null;
                                    }
                                    if (objOpt instanceof Integer) {
                                        num = (Integer) objOpt;
                                    } else {
                                        num = null;
                                    }
                                    if (num != null && num.intValue() == 3) {
                                        this.LIZLLL = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i).optJSONObject("data");
                                        this.LIZJ.put(num, new ArrayList());
                                    } else {
                                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i);
                                        if (jSONObject2 != null) {
                                            objOpt2 = jSONObject2.opt("data");
                                        } else {
                                            objOpt2 = null;
                                        }
                                        if (!(objOpt2 instanceof JSONArray) || (jSONArray = (JSONArray) objOpt2) == null) {
                                            list = null;
                                        } else {
                                            list = JsonExtKt.toList(jSONArray);
                                        }
                                        if (TypeIntrinsics.isMutableList(list) && list != null) {
                                            for (Object obj : list) {
                                                if (num != null) {
                                                    num.intValue();
                                                    if (this.LIZJ.get(num) == null) {
                                                        this.LIZJ.put(num, new ArrayList());
                                                    }
                                                    if ((obj instanceof String) && (list2 = this.LIZJ.get(num)) != null) {
                                                        list2.add(obj);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext3.inf.che.tex.inf138", "ch", "java/lang/Exception", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(str2);
                                sb2.append(',');
                                sb2.append(Log.getStackTraceString(e));
                                return new Pair<>(10006, StringBuilderCache.release(sb2));
                            }
                        }
                        ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(new InterfaceC711260RoP() { // from class: X.0RoV
                            @Override // X.InterfaceC711260RoP
                            public final Pair<Integer, String> LIZ(CreationData creationData2, HashMap<Integer, List<String>> textMapList) {
                                Intrinsics.checkNotNullParameter(creationData2, "creationData");
                                Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                                Iterator it = ((ArrayList) CreationReviewerExtKt.p0(creationData2)).iterator();
                                boolean z = false;
                                boolean z2 = false;
                                while (it.hasNext()) {
                                    StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                                    int i2 = stickerItemModel.type;
                                    if (i2 == 9 || i2 == 13) {
                                        z2 = stickerItemModel.isAddVEEditorSuccess;
                                    }
                                }
                                if (z2) {
                                    List<String> hashtagTextList = creationData2.getPublishModel().getHashtagTextList();
                                    if (hashtagTextList == null || hashtagTextList.isEmpty()) {
                                        z = true;
                                    }
                                    if (z) {
                                        return TuplesKt.to(10008, "hashtag text content not valid");
                                    }
                                    if (!C711380Rob.LIZ(textMapList, 11, CollectionsKt___CollectionsKt.toMutableList((Collection) creationData2.getPublishModel().getHashtagTextList()))) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("hashtag text content not equal:");
                                        sb3.append(creationData2.getPublishModel().getHashtagTextList());
                                        return TuplesKt.to(10008, StringBuilderCache.release(sb3));
                                    }
                                }
                                return TuplesKt.to(11000, "");
                            }
                        });
                        arrayList2.add(new InterfaceC711260RoP() { // from class: X.0RoU
                            @Override // X.InterfaceC711260RoP
                            public final Pair<Integer, String> LIZ(CreationData creationData2, HashMap<Integer, List<String>> textMapList) {
                                Intrinsics.checkNotNullParameter(creationData2, "creationData");
                                Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                                Iterator it = ((ArrayList) CreationReviewerExtKt.p0(creationData2)).iterator();
                                boolean z = false;
                                boolean z2 = false;
                                while (it.hasNext()) {
                                    StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                                    if (stickerItemModel.type == 8) {
                                        z2 = stickerItemModel.isAddVEEditorSuccess;
                                    }
                                }
                                if (z2) {
                                    List<String> mentionTextList = creationData2.getPublishModel().getMentionTextList();
                                    if (mentionTextList == null || mentionTextList.isEmpty()) {
                                        z = true;
                                    }
                                    if (z) {
                                        return TuplesKt.to(10009, "mention text content not valid");
                                    }
                                    if (!C711380Rob.LIZ(textMapList, 10, CollectionsKt___CollectionsKt.toMutableList((Collection) creationData2.getPublishModel().getMentionTextList()))) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("mention text content not equal:");
                                        sb3.append(creationData2.getPublishModel().getMentionTextList());
                                        return TuplesKt.to(10009, StringBuilderCache.release(sb3));
                                    }
                                }
                                return TuplesKt.to(11000, "");
                            }
                        });
                        arrayList2.add(new InterfaceC711260RoP() { // from class: X.0Rs9
                            @Override // X.InterfaceC711260RoP
                            public final Pair<Integer, String> LIZ(CreationData creationData2, HashMap<Integer, List<String>> textMapList) {
                                Intrinsics.checkNotNullParameter(creationData2, "creationData");
                                Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                                ArrayList arrayList3 = new ArrayList();
                                Iterator it = ((ArrayList) CreationReviewerExtKt.p0(creationData2)).iterator();
                                boolean z = false;
                                while (it.hasNext()) {
                                    StickerItemModel stickerItemModel = (StickerItemModel) it.next();
                                    if (stickerItemModel.type == 2) {
                                        z = stickerItemModel.isAddVEEditorSuccess;
                                        arrayList3.add(C744300T1l.LJIIIIZZ(((TextStickerData) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, TextStickerData.class)).getTextWrapList()));
                                    }
                                }
                                if (z) {
                                    if (arrayList3.isEmpty()) {
                                        return TuplesKt.to(10007, "text sticker content not valid");
                                    }
                                    if (!C711380Rob.LIZ(textMapList, 4, arrayList3)) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("text sticker content not equal:");
                                        sb3.append(arrayList3);
                                        return TuplesKt.to(10007, StringBuilderCache.release(sb3));
                                    }
                                }
                                return TuplesKt.to(11000, "");
                            }
                        });
                        final JSONObject jSONObject3 = this.LIZLLL;
                        arrayList2.add(new InterfaceC711260RoP(jSONObject3) { // from class: X.0RsD
                            public final JSONObject LIZ;

                            {
                                this.LIZ = jSONObject3;
                            }

                            @Override // X.InterfaceC711260RoP
                            public final Pair<Integer, String> LIZ(CreationData creationData2, HashMap<Integer, List<String>> textMapList) {
                                String strOptString;
                                Intrinsics.checkNotNullParameter(creationData2, "creationData");
                                Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                                List listLJIIJ = C0TMS.LJIIJ(creationData2, InteractTrackPage.TRACK_PAGE_EDIT);
                                if (listLJIIJ != null && !listLJIIJ.isEmpty() && ((InteractStickerStruct) listLJIIJ.get(0)).getVoteStruct() != null) {
                                    if (!textMapList.keySet().contains(3)) {
                                        return TuplesKt.to(10013, "vote sticker not has content");
                                    }
                                    JSONObject jSONObject4 = this.LIZ;
                                    if (jSONObject4 == null) {
                                        return TuplesKt.to(10013, "vote sticker content not valid");
                                    }
                                    if (TextUtils.isEmpty(jSONObject4.optString("options"))) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("vote error format:");
                                        sb3.append(this.LIZ);
                                        return TuplesKt.to(10013, StringBuilderCache.release(sb3));
                                    }
                                    JSONObject jSONObject5 = this.LIZ;
                                    if (jSONObject5 != null) {
                                        strOptString = jSONObject5.optString("question");
                                    } else {
                                        strOptString = null;
                                    }
                                    if (TextUtils.isEmpty(strOptString)) {
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("vote error format:");
                                        sb4.append(this.LIZ);
                                        return TuplesKt.to(10013, StringBuilderCache.release(sb4));
                                    }
                                }
                                return TuplesKt.to(11000, "");
                            }
                        });
                        arrayList2.add(new InterfaceC711260RoP() { // from class: X.0Roe
                            @Override // X.InterfaceC711260RoP
                            public final Pair<Integer, String> LIZ(CreationData creationData2, HashMap<Integer, List<String>> textMapList) {
                                boolean z;
                                Intrinsics.checkNotNullParameter(creationData2, "creationData");
                                Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                                if (CreationReviewerExtKt.LLJLLL(creationData2)) {
                                    CommentVideoModel commentVideoModel = creationData2.getCommentVideoModel();
                                    Intrinsics.checkNotNull(commentVideoModel);
                                    if (commentVideoModel.isVideoReply()) {
                                        return TuplesKt.to(11000, "");
                                    }
                                    String commentMsg = commentVideoModel.getCommentMsg();
                                    if (commentMsg != null && commentMsg.length() != 0) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z && commentVideoModel.getEmoji() == null) {
                                        return TuplesKt.to(10014, "comment content not valid");
                                    }
                                    String[] strArr = new String[1];
                                    String commentMsg2 = commentVideoModel.getCommentMsg();
                                    if (commentMsg2 == null) {
                                        commentMsg2 = "";
                                    }
                                    strArr[0] = commentMsg2;
                                    if (!C711380Rob.LIZ(textMapList, 8, CollectionsKt__CollectionsKt.mutableListOf(strArr))) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("comment content not equal:");
                                        sb3.append(commentVideoModel.getCommentMsg());
                                        return TuplesKt.to(10014, StringBuilderCache.release(sb3));
                                    }
                                }
                                return TuplesKt.to(11000, "");
                            }
                        });
                        arrayList2.add(new InterfaceC711260RoP() { // from class: X.0RoY
                            @Override // X.InterfaceC711260RoP
                            public final Pair<Integer, String> LIZ(CreationData creationData2, HashMap<Integer, List<String>> textMapList) {
                                String string;
                                boolean z;
                                Intrinsics.checkNotNullParameter(creationData2, "creationData");
                                Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                                List<InfiniPackData> packData = creationData2.getEditorData().getPackData();
                                if (!(packData instanceof Collection) || !packData.isEmpty()) {
                                    Iterator<T> it = packData.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        if (InfiniPackDataReviewerExtKt.LJJIII((InfiniPackData) it.next())) {
                                            Function function = C719040S2h.a;
                                            Function function2 = C719060S2j.a;
                                            StringBuilder sb3 = new StringBuilder();
                                            ArrayList arrayList3 = new ArrayList();
                                            if (CreationReviewerExtKt.LLFII(creationData2)) {
                                                Iterator it2 = ((ArrayList) CreationReviewerExtKt.p0(creationData2)).iterator();
                                                while (it2.hasNext()) {
                                                    Object next = it2.next();
                                                    Object objApply = function.apply(next);
                                                    Intrinsics.checkNotNull(objApply);
                                                    if (((Boolean) objApply).booleanValue()) {
                                                        Intrinsics.checkNotNull(next);
                                                        arrayList3.add(next);
                                                    }
                                                }
                                            }
                                            if (arrayList3.isEmpty()) {
                                                string = sb3.toString();
                                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                            } else {
                                                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList3, new Comparator() { // from class: X.0LM2
                                                    @Override // java.util.Comparator
                                                    public final int compare(Object obj2, Object obj3) {
                                                        StickerItemModel o1 = (StickerItemModel) obj2;
                                                        StickerItemModel o2 = (StickerItemModel) obj3;
                                                        Intrinsics.checkNotNullParameter(o1, "o1");
                                                        Intrinsics.checkNotNullParameter(o2, "o2");
                                                        return o1.startTime - o2.startTime;
                                                    }
                                                });
                                                int size = arrayList3.size();
                                                for (int i2 = 0; i2 < size; i2++) {
                                                    sb3.append((String) function2.apply(arrayList3.get(i2)));
                                                }
                                                string = sb3.toString();
                                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                            }
                                            if (string.length() == 0) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (z) {
                                                return TuplesKt.to(10015, "subtitle content not valid");
                                            }
                                            if (!C711380Rob.LIZ(textMapList, 5, CollectionsKt__CollectionsKt.mutableListOf(string))) {
                                                StringBuilder sb4 = StringBuilderCache.get();
                                                sb4.append("subtitle content not equal:");
                                                sb4.append(string);
                                                return TuplesKt.to(10015, StringBuilderCache.release(sb4));
                                            }
                                        }
                                    }
                                }
                                return TuplesKt.to(11000, "");
                            }
                        });
                        arrayList2.add(new InterfaceC711260RoP() { // from class: X.0RoQ
                            @Override // X.InterfaceC711260RoP
                            public final Pair<Integer, String> LIZ(CreationData creationData2, HashMap<Integer, List<String>> textMapList) {
                                boolean z;
                                Intrinsics.checkNotNullParameter(creationData2, "creationData");
                                Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                                AVMusic music = creationData2.getEditorData().getAudioData().getMusic();
                                SocialData socialData = creationData2.getSocialData();
                                if (socialData != null && socialData.getExtraSocialExpressType() == 5 && music != null) {
                                    String name = music.getName();
                                    if (name != null && name.length() != 0) {
                                        z = false;
                                    } else {
                                        z = true;
                                    }
                                    if (z) {
                                        return TuplesKt.to(10017, "share text music name not valid");
                                    }
                                    String str3 = music.authorName;
                                    if (str3 != null && str3.length() != 0) {
                                        if (!C711380Rob.LIZ(textMapList, 18, CollectionsKt__CollectionsKt.mutableListOf(music.getName(), music.authorName))) {
                                            StringBuilder sb3 = StringBuilderCache.get();
                                            sb3.append("share text content not equal:");
                                            sb3.append(music.getName());
                                            sb3.append(',');
                                            sb3.append(music.authorName);
                                            return TuplesKt.to(10017, StringBuilderCache.release(sb3));
                                        }
                                    } else {
                                        return TuplesKt.to(10017, "share text music authorname not valid");
                                    }
                                }
                                return TuplesKt.to(11000, "");
                            }
                        });
                        arrayList2.add(new InterfaceC711260RoP() { // from class: X.0RoO
                            @Override // X.InterfaceC711260RoP
                            public final Pair<Integer, String> LIZ(CreationData creationData2, HashMap<Integer, List<String>> textMapList) {
                                Intrinsics.checkNotNullParameter(creationData2, "creationData");
                                Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                                creationData2.getSocialData().getExtraSocialExpressType();
                                return TuplesKt.to(11000, "");
                            }
                        });
                        arrayList2.add(new InterfaceC711260RoP() { // from class: X.0RsB
                            @Override // X.InterfaceC711260RoP
                            public final Pair<Integer, String> LIZ(CreationData creationData2, HashMap<Integer, List<String>> textMapList) {
                                boolean z;
                                LiveNoticeStruct liveNoticeStruct;
                                InterfaceC946280ach extra;
                                String title;
                                String title2;
                                Intrinsics.checkNotNullParameter(creationData2, "creationData");
                                Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                                List<InteractStickerStruct> listLJIIIZ = C0TMS.LJIIIZ(creationData2.getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_EDIT);
                                if (listLJIIIZ != null && (!listLJIIIZ.isEmpty())) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    ArrayList arrayList3 = new ArrayList();
                                    for (InteractStickerStruct interactStickerStruct : listLJIIIZ) {
                                        if (interactStickerStruct.getType() == 11 && (liveNoticeStruct = interactStickerStruct.getLiveNoticeStruct()) != null && (extra = liveNoticeStruct.getExtra()) != null && (title = extra.getTitle()) != null && title.length() > 0) {
                                            InterfaceC946280ach extra2 = liveNoticeStruct.getExtra();
                                            if (extra2 == null || (title2 = extra2.getTitle()) == null) {
                                                title2 = "";
                                            }
                                            arrayList3.add(title2);
                                        }
                                    }
                                    if ((!arrayList3.isEmpty()) && !C711380Rob.LIZ(textMapList, 26, arrayList3)) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("live notice sticker value invalid");
                                        sb3.append(arrayList3);
                                        return TuplesKt.to(10007, StringBuilderCache.release(sb3));
                                    }
                                }
                                return TuplesKt.to(11000, "");
                            }
                        });
                        Iterator it = arrayList2.iterator();
                        while (it.hasNext()) {
                            Pair<Integer, String> pairLIZ = ((InterfaceC711260RoP) it.next()).LIZ(this.LIZ, this.LIZJ);
                            if (pairLIZ.getFirst().intValue() != 11000) {
                                Integer first2 = pairLIZ.getFirst();
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("source text:");
                                sb3.append(str2);
                                sb3.append(", extra msg:");
                                sb3.append(pairLIZ.getSecond());
                                return new Pair<>(first2, StringBuilderCache.release(sb3));
                            }
                        }
                        return null;
                    }

                    {
                        Intrinsics.checkNotNullParameter(creationData, "creationData");
                        Intrinsics.checkNotNullParameter(linkHashMapWrapper, "fieldMap");
                        this.LIZ = creationData;
                        this.LIZIZ = linkHashMapWrapper;
                        this.LIZJ = new HashMap<>();
                    }
                });
                arrayList.add(new InterfaceC712790Rqs(creationData, linkHashMapWrapper) { // from class: X.0Rqr
                    public final CreationData LIZ;
                    public final LinkedHashMap<String, String> LIZIZ;

                    @Override // X.InterfaceC712790Rqs
                    public final boolean needCheck() {
                        return CreationReviewerExtKt.LLJL(this.LIZ);
                    }

                    @Override // X.InterfaceC712790Rqs
                    public final Pair<Integer, String> LIZ() {
                        String str2 = this.LIZIZ.get("is_from_avatar");
                        String str3 = this.LIZIZ.get("origin_avatar_uri");
                        String str4 = this.LIZIZ.get("aweme_type");
                        if (!Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                            return new Pair<>(10001, str2);
                        }
                        if (!Intrinsics.areEqual(str3, this.LIZ.getEditContextModel().getOriginAvatarUri())) {
                            return new Pair<>(Integer.valueOf(BuildConfig.VERSION_CODE), str3);
                        }
                        if (!Intrinsics.areEqual(str4, "109")) {
                            return new Pair<>(10003, str4);
                        }
                        UploadFrameMonitorHelper.LJIIJJI(this.LIZ, "av_extra_text_frame_qps");
                        return null;
                    }

                    {
                        Intrinsics.checkNotNullParameter(creationData, "creationData");
                        Intrinsics.checkNotNullParameter(linkHashMapWrapper, "fieldMap");
                        this.LIZ = creationData;
                        this.LIZIZ = linkHashMapWrapper;
                    }
                });
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InterfaceC712790Rqs interfaceC712790Rqs = (InterfaceC712790Rqs) it.next();
                    if (interfaceC712790Rqs.needCheck()) {
                        Pair<Integer, String> pairLIZ = interfaceC712790Rqs.LIZ();
                        if (pairLIZ != null) {
                            iIntValue2 = pairLIZ.getFirst().intValue();
                            String second = pairLIZ.getSecond();
                            if (second != null) {
                                str = second;
                            }
                        }
                    }
                }
                iIntValue2 = 0;
                LJIILIIL(creationData, iIntValue2, str, false, true);
                LIZIZ();
                return;
            }
            return;
        }
        if (!(baseShortVideoContext instanceof VideoPublishEditModel)) {
            return;
        }
        LJIJJ();
        final VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) baseShortVideoContext;
        if (videoPublishEditModel != null) {
            ArrayList arrayList2 = (ArrayList) C0TVO.LIZ;
            arrayList2.clear();
            arrayList2.add(new InterfaceC712790Rqs(videoPublishEditModel, linkHashMapWrapper) { // from class: X.0Rqo
                public final VideoPublishEditModel LIZ;
                public final LinkedHashMap<String, String> LIZIZ;
                public final HashMap<Integer, List<String>> LIZJ;
                public JSONObject LIZLLL;

                @Override // X.InterfaceC712790Rqs
                public final boolean needCheck() {
                    return true;
                }

                @Override // X.InterfaceC712790Rqs
                public final Pair<Integer, String> LIZ() {
                    Object objOpt;
                    Integer num;
                    Object objOpt2;
                    List<Object> list;
                    List list2;
                    JSONArray jSONArray;
                    String str2 = this.LIZIZ.get("sticker_text");
                    if (!TextUtils.isEmpty(str2)) {
                        UploadFrameMonitorHelper.LJIIJ(this.LIZ, "av_extra_text_frame_qps");
                        try {
                            JSONArray jSONArray2 = new JSONArray(str2);
                            int length = jSONArray2.length();
                            for (int i = 0; i < length; i++) {
                                Pair pairLIZ2 = C703560Rbz.LIZ(this.LIZ, JSONArrayProtectorUtils.getJSONObject(jSONArray2, i));
                                if (((Number) pairLIZ2.getFirst()).intValue() == 10401) {
                                    Object first = pairLIZ2.getFirst();
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("source text:");
                                    sb.append(str2);
                                    sb.append(", extra msg:");
                                    sb.append((String) pairLIZ2.getSecond());
                                    return new Pair<>(first, StringBuilderCache.release(sb));
                                }
                                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i);
                                if (jSONObject != null) {
                                    objOpt = jSONObject.opt("type");
                                } else {
                                    objOpt = null;
                                }
                                if (objOpt instanceof Integer) {
                                    num = (Integer) objOpt;
                                } else {
                                    num = null;
                                }
                                if (num != null && num.intValue() == 3) {
                                    this.LIZLLL = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i).optJSONObject("data");
                                    this.LIZJ.put(num, new ArrayList());
                                } else {
                                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i);
                                    if (jSONObject2 != null) {
                                        objOpt2 = jSONObject2.opt("data");
                                    } else {
                                        objOpt2 = null;
                                    }
                                    if (!(objOpt2 instanceof JSONArray) || (jSONArray = (JSONArray) objOpt2) == null) {
                                        list = null;
                                    } else {
                                        list = JsonExtKt.toList(jSONArray);
                                    }
                                    if (TypeIntrinsics.isMutableList(list) && list != null) {
                                        for (Object obj : list) {
                                            if (num != null) {
                                                num.intValue();
                                                if (this.LIZJ.get(num) == null) {
                                                    this.LIZJ.put(num, new ArrayList());
                                                }
                                                if ((obj instanceof String) && (list2 = this.LIZJ.get(num)) != null) {
                                                    list2.add(obj);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext3.che.tex.fie.sti47", "ch", "java/lang/Exception", ProfileManager.VERSION);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(str2);
                            sb2.append(',');
                            sb2.append(Log.getStackTraceString(e));
                            return new Pair<>(10006, StringBuilderCache.release(sb2));
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    arrayList3.add(new InterfaceC711290RoS() { // from class: X.0RoW
                        @Override // X.InterfaceC711290RoS
                        public final Pair<Integer, String> LIZ(VideoPublishEditModel model, HashMap<Integer, List<String>> textMapList) {
                            List<StickerItemModel> list3;
                            Intrinsics.checkNotNullParameter(model, "model");
                            Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                            InfoStickerModel infoStickerModel = model.infoStickerModel;
                            boolean z = false;
                            if (infoStickerModel != null && (list3 = infoStickerModel.stickers) != null) {
                                boolean z2 = false;
                                for (StickerItemModel stickerItemModel : list3) {
                                    int i2 = stickerItemModel.type;
                                    if (i2 == 9 || i2 == 13) {
                                        z2 = stickerItemModel.isAddVEEditorSuccess;
                                    }
                                }
                                if (z2) {
                                    List<String> hashtagTextList = model.getPublishModel().getHashtagTextList();
                                    if (hashtagTextList == null || hashtagTextList.isEmpty()) {
                                        z = true;
                                    }
                                    if (z) {
                                        return TuplesKt.to(10008, "hashtag text content not valid");
                                    }
                                    if (!C711370Roa.LIZ(textMapList, 11, CollectionsKt___CollectionsKt.toMutableList((Collection) model.getPublishModel().getHashtagTextList()))) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("hashtag text content not equal:");
                                        sb3.append(model.getPublishModel().getHashtagTextList());
                                        return TuplesKt.to(10008, StringBuilderCache.release(sb3));
                                    }
                                }
                            }
                            return TuplesKt.to(11000, "");
                        }
                    });
                    arrayList3.add(new InterfaceC711290RoS() { // from class: X.0RoT
                        @Override // X.InterfaceC711290RoS
                        public final Pair<Integer, String> LIZ(VideoPublishEditModel model, HashMap<Integer, List<String>> textMapList) {
                            List<StickerItemModel> list3;
                            Intrinsics.checkNotNullParameter(model, "model");
                            Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                            InfoStickerModel infoStickerModel = model.infoStickerModel;
                            boolean z = false;
                            if (infoStickerModel != null && (list3 = infoStickerModel.stickers) != null) {
                                boolean z2 = false;
                                for (StickerItemModel stickerItemModel : list3) {
                                    if (stickerItemModel.type == 8) {
                                        z2 = stickerItemModel.isAddVEEditorSuccess;
                                    }
                                }
                                if (z2) {
                                    List<String> mentionTextList = model.getPublishModel().getMentionTextList();
                                    if (mentionTextList == null || mentionTextList.isEmpty()) {
                                        z = true;
                                    }
                                    if (z) {
                                        return TuplesKt.to(10009, "mention text content not valid");
                                    }
                                    if (!C711370Roa.LIZ(textMapList, 10, CollectionsKt___CollectionsKt.toMutableList((Collection) model.getPublishModel().getMentionTextList()))) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("mention text content not equal:");
                                        sb3.append(model.getPublishModel().getMentionTextList());
                                        return TuplesKt.to(10009, StringBuilderCache.release(sb3));
                                    }
                                }
                            }
                            return TuplesKt.to(11000, "");
                        }
                    });
                    arrayList3.add(new InterfaceC711290RoS() { // from class: X.0Rs8
                        @Override // X.InterfaceC711290RoS
                        public final Pair<Integer, String> LIZ(VideoPublishEditModel model, HashMap<Integer, List<String>> textMapList) {
                            List<StickerItemModel> list3;
                            Intrinsics.checkNotNullParameter(model, "model");
                            Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                            ArrayList arrayList4 = new ArrayList();
                            InfoStickerModel infoStickerModel = model.infoStickerModel;
                            boolean z = false;
                            if (infoStickerModel != null && (list3 = infoStickerModel.stickers) != null) {
                                for (StickerItemModel stickerItemModel : list3) {
                                    if (stickerItemModel.type == 2) {
                                        z = stickerItemModel.isAddVEEditorSuccess;
                                        arrayList4.add(C744300T1l.LJIIIIZZ(((TextStickerData) GsonProtectorUtils.fromJson(C2268221DjV.LIZ().LJJLIIIJLJLI().getGson(), stickerItemModel.extra, TextStickerData.class)).getTextWrapList()));
                                    }
                                }
                                if (z) {
                                    if (arrayList4.isEmpty()) {
                                        return TuplesKt.to(10007, "text sticker content not valid");
                                    }
                                    if (!C711370Roa.LIZ(textMapList, 4, arrayList4)) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("text sticker content not equal:");
                                        sb3.append(arrayList4);
                                        return TuplesKt.to(10007, StringBuilderCache.release(sb3));
                                    }
                                }
                            }
                            return TuplesKt.to(11000, "");
                        }
                    });
                    final JSONObject jSONObject3 = this.LIZLLL;
                    arrayList3.add(new InterfaceC711290RoS(jSONObject3) { // from class: X.0RsC
                        public final JSONObject LIZ;

                        {
                            this.LIZ = jSONObject3;
                        }

                        @Override // X.InterfaceC711290RoS
                        public final Pair<Integer, String> LIZ(VideoPublishEditModel model, HashMap<Integer, List<String>> textMapList) {
                            String strOptString;
                            Intrinsics.checkNotNullParameter(model, "model");
                            Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                            List listLJIIJ = C0TMS.LJIIJ(model, InteractTrackPage.TRACK_PAGE_EDIT);
                            if (listLJIIJ != null && !listLJIIJ.isEmpty() && ((InteractStickerStruct) listLJIIJ.get(0)).getVoteStruct() != null) {
                                if (!textMapList.keySet().contains(3)) {
                                    return TuplesKt.to(10013, "vote sticker not has content");
                                }
                                JSONObject jSONObject4 = this.LIZ;
                                if (jSONObject4 == null) {
                                    return TuplesKt.to(10013, "vote sticker content not valid");
                                }
                                if (TextUtils.isEmpty(jSONObject4.optString("options"))) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("vote error format:");
                                    sb3.append(this.LIZ);
                                    return TuplesKt.to(10013, StringBuilderCache.release(sb3));
                                }
                                JSONObject jSONObject5 = this.LIZ;
                                if (jSONObject5 != null) {
                                    strOptString = jSONObject5.optString("question");
                                } else {
                                    strOptString = null;
                                }
                                if (TextUtils.isEmpty(strOptString)) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("vote error format:");
                                    sb4.append(this.LIZ);
                                    return TuplesKt.to(10013, StringBuilderCache.release(sb4));
                                }
                            }
                            return TuplesKt.to(11000, "");
                        }
                    });
                    arrayList3.add(new InterfaceC711290RoS() { // from class: X.0Rod
                        @Override // X.InterfaceC711290RoS
                        public final Pair<Integer, String> LIZ(VideoPublishEditModel model, HashMap<Integer, List<String>> textMapList) {
                            boolean z;
                            Intrinsics.checkNotNullParameter(model, "model");
                            Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                            if (model.isCommentReply()) {
                                if (model.commentVideoModel.isVideoReply()) {
                                    return TuplesKt.to(11000, "");
                                }
                                String commentMsg = model.commentVideoModel.getCommentMsg();
                                if (commentMsg != null && commentMsg.length() != 0) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z && model.commentVideoModel.getEmoji() == null) {
                                    return TuplesKt.to(10014, "comment content not valid");
                                }
                                String[] strArr = new String[1];
                                String commentMsg2 = model.commentVideoModel.getCommentMsg();
                                if (commentMsg2 == null) {
                                    commentMsg2 = "";
                                }
                                strArr[0] = commentMsg2;
                                if (!C711370Roa.LIZ(textMapList, 8, CollectionsKt__CollectionsKt.mutableListOf(strArr))) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("comment content not equal:");
                                    sb3.append(model.commentVideoModel.getCommentMsg());
                                    return TuplesKt.to(10014, StringBuilderCache.release(sb3));
                                }
                            }
                            return TuplesKt.to(11000, "");
                        }
                    });
                    arrayList3.add(new InterfaceC711290RoS() { // from class: X.0RoX
                        @Override // X.InterfaceC711290RoS
                        public final Pair<Integer, String> LIZ(VideoPublishEditModel model, HashMap<Integer, List<String>> textMapList) {
                            String string;
                            boolean z;
                            Intrinsics.checkNotNullParameter(model, "model");
                            Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                            if (model.hasSubtitle()) {
                                Function function = C719030S2g.a;
                                Function function2 = C719050S2i.a;
                                StringBuilder sb3 = new StringBuilder();
                                ArrayList arrayList4 = new ArrayList();
                                if (model.hasInfoStickers()) {
                                    for (StickerItemModel stickerItemModel : model.infoStickerModel.stickers) {
                                        Object objApply = function.apply(stickerItemModel);
                                        Intrinsics.checkNotNull(objApply);
                                        if (((Boolean) objApply).booleanValue()) {
                                            Intrinsics.checkNotNull(stickerItemModel);
                                            arrayList4.add(stickerItemModel);
                                        }
                                    }
                                }
                                if (arrayList4.isEmpty()) {
                                    string = sb3.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                } else {
                                    CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList4, new Comparator() { // from class: X.0LM1
                                        @Override // java.util.Comparator
                                        public final int compare(Object obj2, Object obj3) {
                                            StickerItemModel o1 = (StickerItemModel) obj2;
                                            StickerItemModel o2 = (StickerItemModel) obj3;
                                            Intrinsics.checkNotNullParameter(o1, "o1");
                                            Intrinsics.checkNotNullParameter(o2, "o2");
                                            return o1.startTime - o2.startTime;
                                        }
                                    });
                                    int size = arrayList4.size();
                                    for (int i2 = 0; i2 < size; i2++) {
                                        sb3.append((String) function2.apply(arrayList4.get(i2)));
                                    }
                                    string = sb3.toString();
                                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                }
                                if (string.length() == 0) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (z) {
                                    return TuplesKt.to(10015, "subtitle content not valid");
                                }
                                if (!C711370Roa.LIZ(textMapList, 5, CollectionsKt__CollectionsKt.mutableListOf(string))) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("subtitle content not equal:");
                                    sb4.append(string);
                                    return TuplesKt.to(10015, StringBuilderCache.release(sb4));
                                }
                            }
                            return TuplesKt.to(11000, "");
                        }
                    });
                    arrayList3.add(new InterfaceC711290RoS() { // from class: X.0RoR
                        @Override // X.InterfaceC711290RoS
                        public final Pair<Integer, String> LIZ(VideoPublishEditModel model, HashMap<Integer, List<String>> textMapList) {
                            AVMusic aVMusic;
                            boolean z;
                            Intrinsics.checkNotNullParameter(model, "model");
                            Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                            SocialData socialData = model.getSocialData();
                            if (socialData != null && socialData.getExtraSocialExpressType() == 5 && (aVMusic = model.music) != null) {
                                String name = aVMusic.getName();
                                if (name != null && name.length() != 0) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    return TuplesKt.to(10017, "share text music name not valid");
                                }
                                String str3 = model.music.authorName;
                                if (str3 != null && str3.length() != 0) {
                                    if (!C711370Roa.LIZ(textMapList, 18, CollectionsKt__CollectionsKt.mutableListOf(model.music.getName(), model.music.authorName))) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("share text content not equal:");
                                        sb3.append(model.music.getName());
                                        sb3.append(',');
                                        sb3.append(model.music.authorName);
                                        return TuplesKt.to(10017, StringBuilderCache.release(sb3));
                                    }
                                } else {
                                    return TuplesKt.to(10017, "share text music authorname not valid");
                                }
                            }
                            return TuplesKt.to(11000, "");
                        }
                    });
                    arrayList3.add(new InterfaceC711290RoS() { // from class: X.0RoZ
                        @Override // X.InterfaceC711290RoS
                        public final Pair<Integer, String> LIZ(VideoPublishEditModel model, HashMap<Integer, List<String>> textMapList) {
                            CanvasInteractContext interactContext;
                            boolean z;
                            CanvasExtra extra;
                            Intrinsics.checkNotNullParameter(model, "model");
                            Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                            CanvasVideoData canvasVideoData = model.canvasVideoData;
                            if (canvasVideoData != null && (extra = canvasVideoData.getExtra()) != null) {
                                interactContext = extra.getInteractContext();
                            } else {
                                interactContext = null;
                            }
                            if (model.getSocialData().getExtraSocialExpressType() == 9 && interactContext != null) {
                                String commentUserNickname = interactContext.getCommentUserNickname();
                                if (commentUserNickname != null && commentUserNickname.length() != 0) {
                                    z = false;
                                } else {
                                    z = true;
                                }
                                if (z) {
                                    return TuplesKt.to(10017, "share commentator nickname not valid");
                                }
                                String commentContent = interactContext.getCommentContent();
                                if (commentContent != null && commentContent.length() != 0) {
                                    String[] strArr = new String[2];
                                    String commentUserNickname2 = interactContext.getCommentUserNickname();
                                    if (commentUserNickname2 == null) {
                                        commentUserNickname2 = "";
                                    }
                                    strArr[0] = commentUserNickname2;
                                    String commentContent2 = interactContext.getCommentContent();
                                    if (commentContent2 == null) {
                                        commentContent2 = "";
                                    }
                                    strArr[1] = commentContent2;
                                    if (!C711370Roa.LIZ(textMapList, 20, CollectionsKt__CollectionsKt.mutableListOf(strArr))) {
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("share comment value not equal:");
                                        sb3.append(interactContext.getCommentUserNickname());
                                        sb3.append(',');
                                        sb3.append(interactContext.getCommentContent());
                                        return TuplesKt.to(10018, StringBuilderCache.release(sb3));
                                    }
                                } else {
                                    return TuplesKt.to(10017, "share comment content not valid");
                                }
                            }
                            return TuplesKt.to(11000, "");
                        }
                    });
                    arrayList3.add(new InterfaceC711290RoS() { // from class: X.0RsA
                        @Override // X.InterfaceC711290RoS
                        public final Pair<Integer, String> LIZ(VideoPublishEditModel model, HashMap<Integer, List<String>> textMapList) {
                            boolean z;
                            LiveNoticeStruct liveNoticeStruct;
                            InterfaceC946280ach extra;
                            String title;
                            String title2;
                            Intrinsics.checkNotNullParameter(model, "model");
                            Intrinsics.checkNotNullParameter(textMapList, "textMapList");
                            List<InteractStickerStruct> listLJIIIZ = C0TMS.LJIIIZ(model.getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_EDIT);
                            if (listLJIIIZ != null && (!listLJIIIZ.isEmpty())) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                ArrayList arrayList4 = new ArrayList();
                                for (InteractStickerStruct interactStickerStruct : listLJIIIZ) {
                                    if (interactStickerStruct.getType() == 11 && (liveNoticeStruct = interactStickerStruct.getLiveNoticeStruct()) != null && (extra = liveNoticeStruct.getExtra()) != null && (title = extra.getTitle()) != null && title.length() > 0) {
                                        InterfaceC946280ach extra2 = liveNoticeStruct.getExtra();
                                        if (extra2 == null || (title2 = extra2.getTitle()) == null) {
                                            title2 = "";
                                        }
                                        arrayList4.add(title2);
                                    }
                                }
                                if ((!arrayList4.isEmpty()) && !C711370Roa.LIZ(textMapList, 26, arrayList4)) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("live notice sticker value invalid");
                                    sb3.append(arrayList4);
                                    return TuplesKt.to(10007, StringBuilderCache.release(sb3));
                                }
                            }
                            return TuplesKt.to(11000, "");
                        }
                    });
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        Pair<Integer, String> pairLIZ3 = ((InterfaceC711290RoS) it2.next()).LIZ(this.LIZ, this.LIZJ);
                        if (pairLIZ3.getFirst().intValue() != 11000) {
                            Integer first2 = pairLIZ3.getFirst();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("source text:");
                            sb3.append(str2);
                            sb3.append(", extra msg:");
                            sb3.append(pairLIZ3.getSecond());
                            return new Pair<>(first2, StringBuilderCache.release(sb3));
                        }
                    }
                    return null;
                }

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                    Intrinsics.checkNotNullParameter(linkHashMapWrapper, "fieldMap");
                    this.LIZ = videoPublishEditModel;
                    this.LIZIZ = linkHashMapWrapper;
                    this.LIZJ = new HashMap<>();
                }
            });
            arrayList2.add(new InterfaceC712790Rqs(videoPublishEditModel, linkHashMapWrapper) { // from class: X.0Rqq
                public final VideoPublishEditModel LIZ;
                public final LinkedHashMap<String, String> LIZIZ;

                @Override // X.InterfaceC712790Rqs
                public final boolean needCheck() {
                    return this.LIZ.isAvatarStory();
                }

                @Override // X.InterfaceC712790Rqs
                public final Pair<Integer, String> LIZ() {
                    String str2 = this.LIZIZ.get("is_from_avatar");
                    String str3 = this.LIZIZ.get("origin_avatar_uri");
                    String str4 = this.LIZIZ.get("aweme_type");
                    if (!Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                        return new Pair<>(10001, str2);
                    }
                    if (!Intrinsics.areEqual(str3, this.LIZ.getEditContextModel().getOriginAvatarUri())) {
                        return new Pair<>(Integer.valueOf(BuildConfig.VERSION_CODE), str3);
                    }
                    if (!Intrinsics.areEqual(str4, "109")) {
                        return new Pair<>(10003, str4);
                    }
                    UploadFrameMonitorHelper.LJIIJ(this.LIZ, "av_extra_text_frame_qps");
                    return null;
                }

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                    Intrinsics.checkNotNullParameter(linkHashMapWrapper, "fieldMap");
                    this.LIZ = videoPublishEditModel;
                    this.LIZIZ = linkHashMapWrapper;
                }
            });
            arrayList2.add(new InterfaceC712790Rqs(videoPublishEditModel, linkHashMapWrapper) { // from class: X.0Rqp
                public final VideoPublishEditModel LIZ;
                public final LinkedHashMap<String, String> LIZIZ;

                @Override // X.InterfaceC712790Rqs
                public final boolean needCheck() {
                    VideoPublishEditModel videoPublishEditModel2 = this.LIZ;
                    if (!videoPublishEditModel2.isNewComerVideo && !videoPublishEditModel2.isBackgroundStory() && !videoPublishEditModel2.isSignatureStory() && !videoPublishEditModel2.isVideoForwardStory()) {
                        return false;
                    }
                    return true;
                }

                @Override // X.InterfaceC712790Rqs
                public final Pair<Integer, String> LIZ() {
                    String str2 = this.LIZIZ.get("related_review_content");
                    String str3 = this.LIZIZ.get("aweme_type");
                    if (!Intrinsics.areEqual(str3, "109")) {
                        return new Pair<>(10003, str3);
                    }
                    if (TextUtils.isEmpty(str2)) {
                        return new Pair<>(10004, str2);
                    }
                    UploadFrameMonitorHelper.LJIIJ(this.LIZ, "av_extra_text_frame_qps");
                    try {
                        new JSONArray(str2);
                        return null;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext3.che.tex.so.soc23", "ch", "java/lang/Exception", ProfileManager.VERSION);
                        return new Pair<>(10005, str2);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(videoPublishEditModel, "model");
                    Intrinsics.checkNotNullParameter(linkHashMapWrapper, "fieldMap");
                    this.LIZ = videoPublishEditModel;
                    this.LIZIZ = linkHashMapWrapper;
                }
            });
            Iterator it2 = arrayList2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                InterfaceC712790Rqs interfaceC712790Rqs2 = (InterfaceC712790Rqs) it2.next();
                if (interfaceC712790Rqs2.needCheck()) {
                    Pair<Integer, String> pairLIZ2 = interfaceC712790Rqs2.LIZ();
                    if (pairLIZ2 != null) {
                        iIntValue = pairLIZ2.getFirst().intValue();
                        String second2 = pairLIZ2.getSecond();
                        if (second2 != null) {
                            str = second2;
                        }
                    }
                }
            }
            iIntValue = 0;
        } else {
            iIntValue = 0;
        }
        LJIIL(videoPublishEditModel, iIntValue, str, false, true);
        LIZIZ();
    }

    public static void LJIIJ(VideoPublishEditModel videoPublishEditModel, String mobKey) {
        TrackExtKt$asTrackingContext$6 trackExtKt$asTrackingContext$6LJI;
        String strLJIL;
        Integer numValueOf;
        String shootEnterFrom;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        Intrinsics.checkNotNullParameter(mobKey, "mobKey");
        String enterFrom = null;
        if (videoPublishEditModel != null) {
            trackExtKt$asTrackingContext$6LJI = C0T61.LJI(videoPublishEditModel);
        } else {
            trackExtKt$asTrackingContext$6LJI = null;
        }
        CreativeMonitorExperiment.LJFF(mobKey, trackExtKt$asTrackingContext$6LJI, new ALambdaS135S1100000_9(videoPublishEditModel, mobKey, 56));
        try {
            JSONObject jSONObject = new JSONObject();
            if (videoPublishEditModel != null) {
                strLJIL = VideoPublishEditModelExtKt.LJIL(videoPublishEditModel);
            } else {
                strLJIL = null;
            }
            jSONObject.put("content_type", strLJIL);
            if (videoPublishEditModel != null) {
                numValueOf = Integer.valueOf(VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel));
            } else {
                numValueOf = null;
            }
            jSONObject.put("aweme_type", numValueOf);
            if (videoPublishEditModel != null && (editReportModel2 = videoPublishEditModel.getEditReportModel()) != null) {
                shootEnterFrom = editReportModel2.getShootEnterFrom();
            } else {
                shootEnterFrom = null;
            }
            jSONObject.put("shoot_way", shootEnterFrom);
            if (videoPublishEditModel != null && (editReportModel = videoPublishEditModel.getEditReportModel()) != null) {
                enterFrom = editReportModel.getEnterFrom();
            }
            jSONObject.put("enter_from", enterFrom);
            LIZ(jSONObject, videoPublishEditModel, mobKey);
            TerminalMonitor.monitorDuration(mobKey, new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.upl6", "mofrachqps", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.0TVL] */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.0TVK] */
    /* JADX WARN: Type inference failed for: r3v1, types: [X.0TVJ] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0TVI] */
    /* JADX WARN: Type inference failed for: r6v1, types: [X.0TVG] */
    /* JADX WARN: Type inference failed for: r9v10, types: [X.0TVF] */
    @JvmStatic
    public static final void LJI(final Object obj, final InterfaceC751100TRp interfaceC751100TRp) {
        String extractFramesDir;
        C0TVE c0tve;
        String extractFramesDir2;
        if (obj instanceof CreationData) {
            if (SettingsManager.getInstance().getBooleanValue("enable_infini_frame_check", true)) {
                LJIJJ();
                CreationData creationData = (CreationData) obj;
                final ?? r2 = new C0TVP(obj, interfaceC751100TRp) { // from class: X.0TVK
                    public final /* synthetic */ Object LIZ;

                    @Override // X.C0TVP
                    public final void LIZ(String str, boolean z) {
                        if (!z) {
                            CreationData creationData2 = (CreationData) this.LIZ;
                            if (str == null) {
                                str = "";
                            }
                            UploadFrameMonitorHelper.LJIILIIL(creationData2, 10, str, true, false);
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                if (CreationReviewerExtKt.LLFFF(creationData)) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(creationData.getSafeData().getExtractFramesModel());
                    List<InfiniPackData> packData = creationData.getEditorData().getPackData();
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(packData, 10));
                    Iterator<T> it = packData.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((InfiniPackData) it.next()).getSecurityData().getExtractFramesModel());
                    }
                    arrayList.addAll(arrayList2);
                    if (!arrayList.isEmpty()) {
                        Iterator it2 = arrayList.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                break;
                            }
                            if (it2.next() != null) {
                                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                                Iterator it3 = arrayList.iterator();
                                while (it3.hasNext()) {
                                    ExtractFramesModel extractFramesModel = (ExtractFramesModel) it3.next();
                                    if (extractFramesModel != null) {
                                        extractFramesDir2 = extractFramesModel.getExtractFramesDir();
                                    } else {
                                        extractFramesDir2 = null;
                                    }
                                    arrayList3.add(Boolean.valueOf(FileUtils.LIZJ(extractFramesDir2)));
                                }
                                if (!arrayList3.isEmpty()) {
                                    Iterator it4 = arrayList3.iterator();
                                    while (it4.hasNext()) {
                                        if (!(!((Boolean) it4.next()).booleanValue())) {
                                            ArrayList arrayList4 = new ArrayList();
                                            ArrayList arrayList5 = new ArrayList();
                                            Iterator it5 = arrayList.iterator();
                                            while (it5.hasNext()) {
                                                Object next = it5.next();
                                                ExtractFramesModel extractFramesModel2 = (ExtractFramesModel) next;
                                                if (extractFramesModel2 != null && !TextUtils.isEmpty(extractFramesModel2.getExtractFramesDir())) {
                                                    arrayList5.add(next);
                                                }
                                            }
                                            Iterator it6 = arrayList5.iterator();
                                            while (true) {
                                                boolean zHasNext = it6.hasNext();
                                                c0tve = C0TVE.LIZ;
                                                if (!zHasNext) {
                                                    break;
                                                }
                                                ExtractFramesModel extractFramesModel3 = (ExtractFramesModel) it6.next();
                                                Intrinsics.checkNotNull(extractFramesModel3);
                                                arrayList4.addAll(C0TVE.LIZ(extractFramesModel3.getExtractFramesDir()));
                                            }
                                            if (C676810QZw.LIZ(arrayList4)) {
                                                r2.LIZ("failed on infini custom sticker checker with custom sticker paths not valid:" + arrayList4, false);
                                            } else {
                                                final int size = arrayList4.size();
                                                if (size == 0) {
                                                    r2.LIZ("failed on infini custom sticker checker with frame count == 0", false);
                                                } else {
                                                    final Ref.IntRef intRef = new Ref.IntRef();
                                                    ArrayList arrayList6 = new ArrayList();
                                                    List<StickerItemModel> listP0 = CreationReviewerExtKt.p0(creationData);
                                                    ArrayList arrayList7 = new ArrayList();
                                                    Iterator it7 = ((ArrayList) listP0).iterator();
                                                    while (it7.hasNext()) {
                                                        Object next2 = it7.next();
                                                        if (((StickerItemModel) next2).type == 11) {
                                                            arrayList7.add(next2);
                                                        }
                                                    }
                                                    Iterator it8 = arrayList7.iterator();
                                                    while (it8.hasNext()) {
                                                        StickerItemModel stickerItemModel = (StickerItemModel) it8.next();
                                                        if (FileAdapterUtils.LJIIZILJ(stickerItemModel.path, false)) {
                                                            arrayList6.add(stickerItemModel.path);
                                                        } else {
                                                            intRef.element++;
                                                        }
                                                    }
                                                    if (arrayList6.size() == 0) {
                                                        if (Math.abs(size - intRef.element) > 3) {
                                                            r2.LIZ("charge count error:" + size + ',' + intRef.element, false);
                                                        }
                                                    } else {
                                                        final ?? r9 = new C0TVM() { // from class: X.0TVF
                                                            @Override // X.C0TVM
                                                            public final void LIZ(HashMap<String, Integer> durationMaps) {
                                                                Intrinsics.checkNotNullParameter(durationMaps, "durationMaps");
                                                                Collection<Integer> collectionValues = durationMaps.values();
                                                                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                                                                Ref.IntRef intRef2 = intRef;
                                                                int iIntValue = 0;
                                                                for (Integer num : collectionValues) {
                                                                    if (num != null && num.intValue() == 0) {
                                                                        intRef2.element++;
                                                                    }
                                                                    Intrinsics.checkNotNull(num);
                                                                    iIntValue += num.intValue();
                                                                }
                                                                Ref.IntRef intRef3 = intRef;
                                                                int i = intRef3.element + (iIntValue / C751070TRm.LIZ) + 1;
                                                                intRef3.element = i;
                                                                if (i == 0) {
                                                                    C0TVP c0tvp = r2;
                                                                    StringBuilder sb = StringBuilderCache.get();
                                                                    sb.append("custom sticker count:");
                                                                    sb.append(intRef.element);
                                                                    c0tvp.LIZ(StringBuilderCache.release(sb), false);
                                                                    return;
                                                                }
                                                                StringBuilder sb2 = StringBuilderCache.get();
                                                                sb2.append("customsticker frame count:");
                                                                sb2.append(size);
                                                                sb2.append(',');
                                                                sb2.append(intRef.element);
                                                                UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb2), false);
                                                                if (Math.abs(size - intRef.element) > 3) {
                                                                    C0TVP c0tvp2 = r2;
                                                                    StringBuilder sb3 = StringBuilderCache.get();
                                                                    sb3.append("count error:");
                                                                    sb3.append(size);
                                                                    sb3.append(',');
                                                                    sb3.append(intRef.element);
                                                                    c0tvp2.LIZ(StringBuilderCache.release(sb3), false);
                                                                    return;
                                                                }
                                                                r2.LIZ("", true);
                                                            }
                                                        };
                                                        final HashMap map = new HashMap();
                                                        final int size2 = arrayList6.size();
                                                        Iterator it9 = arrayList6.iterator();
                                                        while (it9.hasNext()) {
                                                            final String str = (String) it9.next();
                                                            if (!FileUtils.LIZJ(str)) {
                                                                map.put(str, 0);
                                                                if (map.size() == size2) {
                                                                    r9.LIZ(map);
                                                                }
                                                            } else {
                                                                final ?? r3 = new C0TVR() { // from class: X.0TVI
                                                                    @Override // X.C0TVR
                                                                    public final void LIZ(int i, String path) {
                                                                        Intrinsics.checkNotNullParameter(path, "path");
                                                                        map.put(str, Integer.valueOf(i));
                                                                        if (map.size() == size2) {
                                                                            r9.LIZ(map);
                                                                        }
                                                                    }
                                                                };
                                                                DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(ImageRequestBuilder.newBuilderWithSource(Uri.fromFile(new File(str))).build(), c0tve);
                                                                Intrinsics.checkNotNullExpressionValue(dataSourceFetchDecodedImage, "fetchDecodedImage(...)");
                                                                dataSourceFetchDecodedImage.subscribe(new DataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0yqe
                                                                    @Override // com.facebook.datasource.DataSubscriber
                                                                    public final void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                                                    }

                                                                    @Override // com.facebook.datasource.DataSubscriber
                                                                    public final void onFailure(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                                                    }

                                                                    @Override // com.facebook.datasource.DataSubscriber
                                                                    public final void onProgressUpdate(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                                                    }

                                                                    @Override // com.facebook.datasource.DataSubscriber
                                                                    public final void onNewResult(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                                                        CloseableReference<CloseableImage> result;
                                                                        CloseableImage closeableImage;
                                                                        int duration;
                                                                        if (dataSource != null && (result = dataSource.getResult()) != null && (closeableImage = result.get()) != null) {
                                                                            C0TVR c0tvr = r3;
                                                                            String str2 = str;
                                                                            if (closeableImage instanceof CloseableAnimatedImage) {
                                                                                CloseableAnimatedImage closeableAnimatedImage = (CloseableAnimatedImage) closeableImage;
                                                                                if (closeableAnimatedImage.getImageResult().getImage().getDuration() <= 0) {
                                                                                    duration = 1;
                                                                                } else {
                                                                                    duration = closeableAnimatedImage.getImageResult().getImage().getDuration();
                                                                                }
                                                                                c0tvr.LIZ(duration, str2);
                                                                            }
                                                                        }
                                                                    }
                                                                }, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool());
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        StringBuilder sb = new StringBuilder("failed on infini custom sticker checker with dir not exist:");
                        ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                        Iterator it10 = arrayList.iterator();
                        while (it10.hasNext()) {
                            ExtractFramesModel extractFramesModel4 = (ExtractFramesModel) it10.next();
                            if (extractFramesModel4 != null) {
                                extractFramesDir = extractFramesModel4.getExtractFramesDir();
                            } else {
                                extractFramesDir = null;
                            }
                            arrayList8.add(extractFramesDir);
                        }
                        sb.append(arrayList8);
                        r2.LIZ(sb.toString(), false);
                    }
                }
                Task.callInBackground(new ACallableS405S0100000_18(obj, 6)).continueWith(new AContinuationS667S0100000_18(obj, interfaceC751100TRp, 3), Task.UI_THREAD_EXECUTOR);
                return;
            }
            return;
        }
        if (!(obj instanceof VideoPublishEditModel)) {
            return;
        }
        LJIJJ();
        VideoPublishEditModel editModel = (VideoPublishEditModel) obj;
        final ?? r22 = new C0TVQ(obj, interfaceC751100TRp) { // from class: X.0TVL
            public final /* synthetic */ Object LIZ;

            @Override // X.C0TVQ
            public final void LIZ(String str2, boolean z) {
                if (!z) {
                    VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) this.LIZ;
                    if (str2 == null) {
                        str2 = "";
                    }
                    UploadFrameMonitorHelper.LJIIL(videoPublishEditModel, 10, str2, true, false);
                }
            }
        };
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        if (editModel.hasImageStickers()) {
            if (!FileUtils.LIZJ(editModel.extractFramesModel.getExtractFramesDir())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("dir not exist:");
                sb2.append(editModel.extractFramesModel.getExtractFramesDir());
                r22.LIZ(StringBuilderCache.release(sb2), false);
            } else {
                ArrayList arrayListLIZ = C0TVH.LIZ(editModel.extractFramesModel.getExtractFramesDir());
                if (C676810QZw.LIZ(arrayListLIZ)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("custom sticker paths not valid:");
                    sb3.append(arrayListLIZ);
                    r22.LIZ(StringBuilderCache.release(sb3), false);
                } else {
                    final int size3 = arrayListLIZ.size();
                    if (size3 == 0) {
                        r22.LIZ("frame count == 0", false);
                    } else {
                        final Ref.IntRef intRef2 = new Ref.IntRef();
                        ArrayList arrayList9 = new ArrayList();
                        List<StickerItemModel> stickers = editModel.infoStickerModel.stickers;
                        Intrinsics.checkNotNullExpressionValue(stickers, "stickers");
                        ArrayList arrayList10 = new ArrayList();
                        for (Object obj2 : stickers) {
                            if (((StickerItemModel) obj2).type == 11) {
                                arrayList10.add(obj2);
                            }
                        }
                        Iterator it11 = arrayList10.iterator();
                        while (it11.hasNext()) {
                            StickerItemModel stickerItemModel2 = (StickerItemModel) it11.next();
                            if (FileAdapterUtils.LJIIZILJ(stickerItemModel2.path, false)) {
                                arrayList9.add(stickerItemModel2.path);
                            } else {
                                intRef2.element++;
                            }
                        }
                        if (arrayList9.size() == 0) {
                            if (Math.abs(size3 - intRef2.element) > 3) {
                                r22.LIZ("charge count error:" + size3 + ',' + intRef2.element, false);
                            }
                        } else {
                            final ?? r6 = new C0TVN() { // from class: X.0TVG
                                @Override // X.C0TVN
                                public final void LIZ(HashMap<String, Integer> durationMaps) {
                                    Intrinsics.checkNotNullParameter(durationMaps, "durationMaps");
                                    Collection<Integer> collectionValues = durationMaps.values();
                                    Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                                    Ref.IntRef intRef3 = intRef2;
                                    int iIntValue = 0;
                                    for (Integer num : collectionValues) {
                                        if (num != null && num.intValue() == 0) {
                                            intRef3.element++;
                                        }
                                        Intrinsics.checkNotNull(num);
                                        iIntValue += num.intValue();
                                    }
                                    Ref.IntRef intRef4 = intRef2;
                                    int i = intRef4.element + (iIntValue / C751070TRm.LIZ) + 1;
                                    intRef4.element = i;
                                    if (i == 0) {
                                        C0TVQ c0tvq = r22;
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("custom sticker count:");
                                        sb4.append(intRef2.element);
                                        c0tvq.LIZ(StringBuilderCache.release(sb4), false);
                                        return;
                                    }
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("customsticker frame count:");
                                    sb5.append(size3);
                                    sb5.append(',');
                                    sb5.append(intRef2.element);
                                    UploadFrameMonitorHelper.LIZJ(StringBuilderCache.release(sb5), false);
                                    if (Math.abs(size3 - intRef2.element) > 3) {
                                        C0TVQ c0tvq2 = r22;
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append("count error:");
                                        sb6.append(size3);
                                        sb6.append(',');
                                        sb6.append(intRef2.element);
                                        c0tvq2.LIZ(StringBuilderCache.release(sb6), false);
                                        return;
                                    }
                                    r22.LIZ("", true);
                                }
                            };
                            final HashMap map2 = new HashMap();
                            final int size4 = arrayList9.size();
                            Iterator it12 = arrayList9.iterator();
                            while (it12.hasNext()) {
                                final String str2 = (String) it12.next();
                                if (!FileUtils.LIZJ(str2)) {
                                    map2.put(str2, 0);
                                    if (map2.size() == size4) {
                                        r6.LIZ(map2);
                                    }
                                } else {
                                    C0TVH c0tvh = C0TVH.LIZ;
                                    final ?? r32 = new C0TVS() { // from class: X.0TVJ
                                        @Override // X.C0TVS
                                        public final void LIZ(int i, String path) {
                                            Intrinsics.checkNotNullParameter(path, "path");
                                            map2.put(str2, Integer.valueOf(i));
                                            if (map2.size() == size4) {
                                                r6.LIZ(map2);
                                            }
                                        }
                                    };
                                    DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage2 = Fresco.getImagePipeline().fetchDecodedImage(ImageRequestBuilder.newBuilderWithSource(Uri.fromFile(new File(str2))).build(), c0tvh);
                                    Intrinsics.checkNotNullExpressionValue(dataSourceFetchDecodedImage2, "fetchDecodedImage(...)");
                                    dataSourceFetchDecodedImage2.subscribe(new DataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0yqf
                                        @Override // com.facebook.datasource.DataSubscriber
                                        public final void onCancellation(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                        }

                                        @Override // com.facebook.datasource.DataSubscriber
                                        public final void onFailure(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                        }

                                        @Override // com.facebook.datasource.DataSubscriber
                                        public final void onProgressUpdate(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                        }

                                        @Override // com.facebook.datasource.DataSubscriber
                                        public final void onNewResult(DataSource<CloseableReference<CloseableImage>> dataSource) {
                                            CloseableReference<CloseableImage> result;
                                            CloseableImage closeableImage;
                                            int duration;
                                            if (dataSource != null && (result = dataSource.getResult()) != null && (closeableImage = result.get()) != null) {
                                                C0TVS c0tvs = r32;
                                                String str3 = str2;
                                                if (closeableImage instanceof CloseableAnimatedImage) {
                                                    CloseableAnimatedImage closeableAnimatedImage = (CloseableAnimatedImage) closeableImage;
                                                    if (closeableAnimatedImage.getImageResult().getImage().getDuration() <= 0) {
                                                        duration = 1;
                                                    } else {
                                                        duration = closeableAnimatedImage.getImageResult().getImage().getDuration();
                                                    }
                                                    c0tvs.LIZ(duration, str3);
                                                }
                                            }
                                        }
                                    }, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool());
                                }
                            }
                        }
                    }
                }
            }
        }
        Task.callInBackground(new ACallableS405S0100000_18(obj, 7)).continueWith(new AContinuationS667S0100000_18(obj, interfaceC751100TRp, 4), Task.UI_THREAD_EXECUTOR);
    }

    public static void LIZ(Object obj, Object obj2, String str) {
        boolean zAreEqual;
        BizData bizData;
        BizDataSchemaCompat bizDataSchemaCompat;
        Map<String, Map<String, String>> composerMob;
        BizData bizData2;
        BizDataSchemaCompat bizDataSchemaCompat2;
        Map<String, Map<String, String>> composerMob2;
        Map<String, String> map = null;
        if (obj2 instanceof CreationData) {
            CreationData creationData = (CreationData) obj2;
            zAreEqual = Intrinsics.areEqual(creationData.getQuickStoryModel().is24Story(), Boolean.TRUE);
            Creation creation = creationData.getCreation();
            if (creation != null) {
                bizData2 = creation.getBizData();
            } else {
                bizData2 = null;
            }
            if ((bizData2 instanceof BizDataSchemaCompat) && (bizDataSchemaCompat2 = (BizDataSchemaCompat) bizData2) != null && (composerMob2 = bizDataSchemaCompat2.getComposerMob()) != null) {
                map = composerMob2.get(str);
            }
        } else if (obj2 instanceof VideoPublishEditModel) {
            VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) obj2;
            QuickStoryModel quickStoryModel = videoPublishEditModel.getQuickStoryModel();
            if (quickStoryModel != null) {
                zAreEqual = Intrinsics.areEqual(quickStoryModel.is24Story(), Boolean.TRUE);
            } else {
                zAreEqual = false;
            }
            Creation creation2 = videoPublishEditModel.getCreation();
            if (creation2 != null) {
                bizData = creation2.getBizData();
            } else {
                bizData = null;
            }
            if ((bizData instanceof BizDataSchemaCompat) && (bizDataSchemaCompat = (BizDataSchemaCompat) bizData) != null && (composerMob = bizDataSchemaCompat.getComposerMob()) != null) {
                map = composerMob.get(str);
            }
        } else {
            zAreEqual = false;
        }
        String str2 = "0";
        if (obj instanceof EventMapBuilder) {
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    ((EventMapBuilder) obj).appendParam(entry.getKey(), entry.getValue());
                }
            }
            EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
            if (zAreEqual) {
                str2 = ProfileManager.VERSION;
            }
            eventMapBuilder.appendParam("is_new_story", str2);
            return;
        }
        if (obj instanceof JSONObject) {
            if (map != null) {
                try {
                    for (Map.Entry<String, String> entry2 : map.entrySet()) {
                        ((JSONObject) obj).put(entry2.getKey(), entry2.getValue());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ext3.upl6", "appendSocialCameraParam", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return;
                }
            }
            JSONObject jSONObject = (JSONObject) obj;
            if (zAreEqual) {
                str2 = ProfileManager.VERSION;
            }
            jSONObject.put("is_new_story", str2);
        }
    }

    @JvmStatic
    public static final void LJII(VideoPublishEditModel videoPublishEditModel, int i, String str) {
        TrackExtKt$asTrackingContext$6 trackExtKt$asTrackingContext$6LJI;
        boolean z;
        String strLJIL;
        Integer numValueOf;
        String shootEnterFrom;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        if (str == null) {
            str = "";
        }
        String str2 = str + ", " + LIZLLL();
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        String enterFrom = null;
        if (videoPublishEditModel != null) {
            trackExtKt$asTrackingContext$6LJI = C0T61.LJI(videoPublishEditModel);
        } else {
            trackExtKt$asTrackingContext$6LJI = null;
        }
        CreativeMonitorExperiment.LJFF("av_extra_audio_frame", trackExtKt$asTrackingContext$6LJI, new ALambdaS15S1101000_9(str2, videoPublishEditModel, i, 6));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("extra_msg", str2);
            if (videoPublishEditModel != null) {
                strLJIL = VideoPublishEditModelExtKt.LJIL(videoPublishEditModel);
            } else {
                strLJIL = null;
            }
            jSONObject.put("content_type", strLJIL);
            if (videoPublishEditModel != null) {
                numValueOf = Integer.valueOf(VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel));
            } else {
                numValueOf = null;
            }
            jSONObject.put("aweme_type", numValueOf);
            if (videoPublishEditModel != null && (editReportModel2 = videoPublishEditModel.getEditReportModel()) != null) {
                shootEnterFrom = editReportModel2.getShootEnterFrom();
            } else {
                shootEnterFrom = null;
            }
            jSONObject.put("shoot_way", shootEnterFrom);
            if (videoPublishEditModel != null && (editReportModel = videoPublishEditModel.getEditReportModel()) != null) {
                enterFrom = editReportModel.getEnterFrom();
            }
            jSONObject.put("enter_from", enterFrom);
            jSONObject.put("status_code", i);
            LIZ(jSONObject, videoPublishEditModel, "av_extra_audio_frame");
            TerminalMonitor.monitorStatusRate("av_extra_audio_frame", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.upl6", "moaufra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audio frame montor msg:");
        sb.append(str2);
        sb.append(", error code:");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZJ(strRelease, z);
    }

    @JvmStatic
    public static final void LJIIIIZZ(CreationData creationData, int i, String str) {
        boolean z;
        String shootEnterFrom;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        if (str == null) {
            str = "";
        }
        String str2 = str + ", " + LIZLLL();
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        CreativeMonitorExperiment.LJFF("av_extra_audio_frame", C0T61.LIZJ(creationData), new ALambdaS15S1101000_9(str2, creationData, i, 7));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("extra_msg", str2);
            jSONObject.put("content_type", CreationReviewerExtKt.LJJIL(creationData));
            jSONObject.put("aweme_type", CreationReviewerExtKt.LJJIJIL(creationData));
            EditReportModel editReportModel = creationData.getEditReportModel();
            String enterFrom = null;
            if (editReportModel != null) {
                shootEnterFrom = editReportModel.getShootEnterFrom();
            } else {
                shootEnterFrom = null;
            }
            jSONObject.put("shoot_way", shootEnterFrom);
            EditReportModel editReportModel2 = creationData.getEditReportModel();
            if (editReportModel2 != null) {
                enterFrom = editReportModel2.getEnterFrom();
            }
            jSONObject.put("enter_from", enterFrom);
            jSONObject.put("status_code", i);
            LIZ(jSONObject, creationData, "av_extra_audio_frame");
            TerminalMonitor.monitorStatusRate("av_extra_audio_frame", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.upl6", "moaufra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audio frame montor msg:");
        sb.append(str2);
        sb.append(", error code:");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZJ(strRelease, z);
    }

    @JvmStatic
    public static final void LJIILLIIL(CreationData creationData, int i, String str) {
        TrackExtKt$asTrackingContext$2 trackExtKt$asTrackingContext$2LIZJ;
        boolean z;
        String strLJJIL;
        Integer numValueOf;
        String shootEnterFrom;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        if (str == null) {
            str = "";
        }
        String str2 = str + ", " + LIZLLL();
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        String enterFrom = null;
        if (creationData != null) {
            trackExtKt$asTrackingContext$2LIZJ = C0T61.LIZJ(creationData);
        } else {
            trackExtKt$asTrackingContext$2LIZJ = null;
        }
        CreativeMonitorExperiment.LJFF("av_extra_audio_frame", trackExtKt$asTrackingContext$2LIZJ, new ALambdaS15S1101000_9(str2, creationData, i, 8));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("extra_msg", str2);
            if (creationData != null) {
                strLJJIL = CreationReviewerExtKt.LJJIL(creationData);
            } else {
                strLJJIL = null;
            }
            jSONObject.put("content_type", strLJJIL);
            if (creationData != null) {
                numValueOf = Integer.valueOf(CreationReviewerExtKt.LJJIJIL(creationData));
            } else {
                numValueOf = null;
            }
            jSONObject.put("aweme_type", numValueOf);
            if (creationData != null && (editReportModel2 = creationData.getEditReportModel()) != null) {
                shootEnterFrom = editReportModel2.getShootEnterFrom();
            } else {
                shootEnterFrom = null;
            }
            jSONObject.put("shoot_way", shootEnterFrom);
            if (creationData != null && (editReportModel = creationData.getEditReportModel()) != null) {
                enterFrom = editReportModel.getEnterFrom();
            }
            jSONObject.put("enter_from", enterFrom);
            jSONObject.put("status_code", i);
            LIZ(jSONObject, creationData, "av_extra_audio_frame");
            TerminalMonitor.monitorStatusRate("av_extra_audio_frame", i, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.upl6", "moinf4aufra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("audio frame montor msg:");
        sb.append(str2);
        sb.append(", error code:");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZJ(strRelease, z);
    }

    @JvmStatic
    public static final void LJIJ(int i, String str, VideoPublishEditModel videoPublishEditModel, int i2) {
        TrackExtKt$asTrackingContext$6 trackExtKt$asTrackingContext$6LJI;
        boolean z;
        String strLJIL;
        Integer numValueOf;
        String shootEnterFrom;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        if (str == null) {
            str = "";
        }
        String str2 = str + ", " + LIZLLL();
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        String enterFrom = null;
        if (videoPublishEditModel != null) {
            trackExtKt$asTrackingContext$6LJI = C0T61.LJI(videoPublishEditModel);
        } else {
            trackExtKt$asTrackingContext$6LJI = null;
        }
        CreativeMonitorExperiment.LJFF("av_extra_video_frame", trackExtKt$asTrackingContext$6LJI, new ALambdaS3S1102000_9(i, str2, videoPublishEditModel, i2, 1));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("frame_type", i);
            jSONObject.put("extra_msg", str2);
            if (videoPublishEditModel != null) {
                strLJIL = VideoPublishEditModelExtKt.LJIL(videoPublishEditModel);
            } else {
                strLJIL = null;
            }
            jSONObject.put("content_type", strLJIL);
            if (videoPublishEditModel != null) {
                numValueOf = Integer.valueOf(VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel));
            } else {
                numValueOf = null;
            }
            jSONObject.put("aweme_type", numValueOf);
            if (videoPublishEditModel != null && (editReportModel2 = videoPublishEditModel.getEditReportModel()) != null) {
                shootEnterFrom = editReportModel2.getShootEnterFrom();
            } else {
                shootEnterFrom = null;
            }
            jSONObject.put("shoot_way", shootEnterFrom);
            if (videoPublishEditModel != null && (editReportModel = videoPublishEditModel.getEditReportModel()) != null) {
                enterFrom = editReportModel.getEnterFrom();
            }
            jSONObject.put("enter_from", enterFrom);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i2);
            sb.append("");
            jSONObject.put("status_code", StringBuilderCache.release(sb));
            LIZ(jSONObject, videoPublishEditModel, "av_extra_video_frame");
            TerminalMonitor.monitorStatusRate("av_extra_video_frame", i2, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.upl6", "movifra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (i2 != 0) {
            C1G59.LIZLLL(C1776250wDM.LIZIZ, "saveVideoFrames", str2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("video frame montor msg:");
        sb2.append(str2);
        sb2.append(", error code:");
        sb2.append(i2);
        String strRelease = StringBuilderCache.release(sb2);
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZJ(strRelease, z);
    }

    public static void LJIJI(final int i, String str, final long j, String str2, final long j2) {
        final String str3 = str2;
        final String str4 = str;
        CreativeMonitorExperiment.LJII("av_extra_video_frame_upload_duration", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper$monitorVideoFrameUploadCostTime$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                String str5 = str4;
                String str6 = "error";
                if (str5 == null) {
                    str5 = "error";
                }
                creativeMobEvent.appendParam("aweme_id", str5);
                String str7 = str3;
                if (str7 != null) {
                    str6 = str7;
                }
                creativeMobEvent.appendParam("zip_uri", str6);
                creativeMobEvent.appendParam("cost_time", j);
                creativeMobEvent.appendParam("zip_size", j2 / 1024);
                creativeMobEvent.appendParam("frame_count", i);
                return Unit.INSTANCE;
            }
        });
        try {
            JSONObject jSONObject = new JSONObject();
            if (str4 == null) {
                str4 = "error";
            }
            jSONObject.put("aweme_id", str4);
            if (str3 == null) {
                str3 = "error";
            }
            jSONObject.put("zip_uri", str3);
            jSONObject.put("cost_time", j);
            jSONObject.put("zip_size", j2 / 1024);
            jSONObject.put("frame_count", i);
            TerminalMonitor.monitorDuration("av_extra_video_frame_upload_duration", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.upl6", "movifraupcosti", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @JvmStatic
    public static final void LJIIZILJ(int i, String extractorType, String str, CreationData creationData, int i2) {
        boolean z;
        String shootEnterFrom;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(extractorType, "extractorType");
        if (str == null) {
            str = "";
        }
        String str2 = str + ", " + LIZLLL();
        Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
        CreativeMonitorExperiment.LJFF("av_extra_video_frame", C0T61.LIZJ(creationData), new ALambdaS1S2102000_9(i, extractorType, str2, creationData, i2, 0));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("frame_type", i);
            jSONObject.put("extractor_type", extractorType);
            jSONObject.put("extra_msg", str2);
            jSONObject.put("content_type", CreationReviewerExtKt.LJJIL(creationData));
            jSONObject.put("aweme_type", CreationReviewerExtKt.LJJIJIL(creationData));
            EditReportModel editReportModel = creationData.getEditReportModel();
            String enterFrom = null;
            if (editReportModel != null) {
                shootEnterFrom = editReportModel.getShootEnterFrom();
            } else {
                shootEnterFrom = null;
            }
            jSONObject.put("shoot_way", shootEnterFrom);
            EditReportModel editReportModel2 = creationData.getEditReportModel();
            if (editReportModel2 != null) {
                enterFrom = editReportModel2.getEnterFrom();
            }
            jSONObject.put("enter_from", enterFrom);
            jSONObject.put("status_code", String.valueOf(i2));
            LIZ(jSONObject, creationData, "av_extra_video_frame");
            TerminalMonitor.monitorStatusRate("av_extra_video_frame", i2, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.upl6", "moinf4vifra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (i2 != 0) {
            C1G59.LIZLLL(C1776250wDM.LIZIZ, "saveVideoFrames", str2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video frame montor msg:");
        sb.append(str2);
        sb.append(", error code:");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        if (i2 != 0) {
            z = true;
        } else {
            z = false;
        }
        LIZJ(strRelease, z);
    }

    public static void LJIIL(VideoPublishEditModel videoPublishEditModel, int i, String str, boolean z, boolean z2) {
        TrackExtKt$asTrackingContext$6 trackExtKt$asTrackingContext$6LJI;
        boolean z3;
        String strLJIL;
        Integer numValueOf;
        String shootEnterFrom;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        StringBuilder sb = new StringBuilder("video_type:");
        UploadMonitorInfo uploadMonitorInfo = LIZ;
        if (uploadMonitorInfo != null) {
            sb.append(uploadMonitorInfo.getVideoType());
            sb.append(",video_origin:");
            sb.append(uploadMonitorInfo.getVideoOrigin());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(str);
            if (z2) {
                String string = sb.toString();
                if (string == null) {
                    string = "";
                }
                String str2 = string + ", " + LIZLLL();
                Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
                String enterFrom = null;
                if (videoPublishEditModel != null) {
                    trackExtKt$asTrackingContext$6LJI = C0T61.LJI(videoPublishEditModel);
                } else {
                    trackExtKt$asTrackingContext$6LJI = null;
                }
                CreativeMonitorExperiment.LJFF("av_extra_text_frame", trackExtKt$asTrackingContext$6LJI, new ALambdaS15S1101000_9(str2, videoPublishEditModel, i, 9));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("extra_msg", str2);
                    if (videoPublishEditModel != null) {
                        strLJIL = VideoPublishEditModelExtKt.LJIL(videoPublishEditModel);
                    } else {
                        strLJIL = null;
                    }
                    jSONObject.put("content_type", strLJIL);
                    if (videoPublishEditModel != null) {
                        numValueOf = Integer.valueOf(VideoPublishEditModelExtKt.LJIIZILJ(videoPublishEditModel));
                    } else {
                        numValueOf = null;
                    }
                    jSONObject.put("aweme_type", numValueOf);
                    if (videoPublishEditModel != null && (editReportModel2 = videoPublishEditModel.getEditReportModel()) != null) {
                        shootEnterFrom = editReportModel2.getShootEnterFrom();
                    } else {
                        shootEnterFrom = null;
                    }
                    jSONObject.put("shoot_way", shootEnterFrom);
                    if (videoPublishEditModel != null && (editReportModel = videoPublishEditModel.getEditReportModel()) != null) {
                        enterFrom = editReportModel.getEnterFrom();
                    }
                    jSONObject.put("enter_from", enterFrom);
                    jSONObject.put("status_code", i);
                    LIZ(jSONObject, videoPublishEditModel, "av_extra_text_frame");
                    TerminalMonitor.monitorStatusRate("av_extra_text_frame", i, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.upl6", "motefra", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("text frame montor msg:");
                sb2.append(str2);
                sb2.append(", error code:");
                sb2.append(i);
                String strRelease = StringBuilderCache.release(sb2);
                if (i != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                LIZJ(strRelease, z3);
                return;
            }
            if (z) {
                LJIJ(uploadMonitorInfo.getVideoType(), sb.toString(), videoPublishEditModel, i);
            } else {
                LJII(videoPublishEditModel, i, sb.toString());
            }
        }
    }

    public static void LJIILIIL(CreationData creationData, int i, String str, boolean z, boolean z2) {
        boolean z3;
        String shootEnterFrom;
        String enterFrom;
        boolean z4;
        String shootEnterFrom2;
        String enterFrom2;
        StringBuilder sb = new StringBuilder("video_type:");
        UploadMonitorInfo uploadMonitorInfo = LIZ;
        if (uploadMonitorInfo != null) {
            sb.append(uploadMonitorInfo.getVideoType());
            sb.append(",video_origin:");
            sb.append(uploadMonitorInfo.getVideoOrigin());
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append(str);
            if (z2) {
                String string = sb.toString();
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                if (string == null) {
                    string = "";
                }
                String str2 = string + ", " + LIZLLL();
                Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
                CreativeMonitorExperiment.LJFF("av_extra_text_frame", C0T61.LIZJ(creationData), new ALambdaS15S1101000_9(str2, creationData, i, 10));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("extra_msg", str2);
                    jSONObject.put("content_type", CreationReviewerExtKt.LJJIL(creationData));
                    jSONObject.put("aweme_type", CreationReviewerExtKt.LJJIJIL(creationData));
                    EditReportModel editReportModel = creationData.getEditReportModel();
                    if (editReportModel != null) {
                        shootEnterFrom2 = editReportModel.getShootEnterFrom();
                    } else {
                        shootEnterFrom2 = null;
                    }
                    jSONObject.put("shoot_way", shootEnterFrom2);
                    EditReportModel editReportModel2 = creationData.getEditReportModel();
                    if (editReportModel2 != null) {
                        enterFrom2 = editReportModel2.getEnterFrom();
                    } else {
                        enterFrom2 = null;
                    }
                    jSONObject.put("enter_from", enterFrom2);
                    jSONObject.put("status_code", i);
                    LIZ(jSONObject, creationData, "av_extra_text_frame");
                    TerminalMonitor.monitorStatusRate("av_extra_text_frame", i, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.upl6", "motefra", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("text frame montor msg:");
                sb2.append(str2);
                sb2.append(", error code:");
                sb2.append(i);
                String strRelease = StringBuilderCache.release(sb2);
                if (i != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                LIZJ(strRelease, z4);
                return;
            }
            if (z) {
                int videoType = uploadMonitorInfo.getVideoType();
                String string2 = sb.toString();
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                if (string2 == null) {
                    string2 = "";
                }
                String str3 = string2 + ", " + LIZLLL();
                Intrinsics.checkNotNullExpressionValue(str3, "toString(...)");
                CreativeMonitorExperiment.LJFF("av_extra_video_frame", C0T61.LIZJ(creationData), new ALambdaS3S1102000_9(videoType, str3, creationData, i, 2));
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("frame_type", videoType);
                    jSONObject2.put("extra_msg", str3);
                    jSONObject2.put("content_type", CreationReviewerExtKt.LJJIL(creationData));
                    jSONObject2.put("aweme_type", CreationReviewerExtKt.LJJIJIL(creationData));
                    EditReportModel editReportModel3 = creationData.getEditReportModel();
                    if (editReportModel3 != null) {
                        shootEnterFrom = editReportModel3.getShootEnterFrom();
                    } else {
                        shootEnterFrom = null;
                    }
                    jSONObject2.put("shoot_way", shootEnterFrom);
                    EditReportModel editReportModel4 = creationData.getEditReportModel();
                    if (editReportModel4 != null) {
                        enterFrom = editReportModel4.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    jSONObject2.put("enter_from", enterFrom);
                    jSONObject2.put("status_code", String.valueOf(i));
                    LIZ(jSONObject2, creationData, "av_extra_video_frame");
                    TerminalMonitor.monitorStatusRate("av_extra_video_frame", i, jSONObject2);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.ext3.upl6", "movifrainf4", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("video frame montor msg:");
                sb3.append(str3);
                sb3.append(", error code:");
                sb3.append(i);
                String strRelease2 = StringBuilderCache.release(sb3);
                if (i != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                LIZJ(strRelease2, z3);
                return;
            }
            LJIIIIZZ(creationData, i, sb.toString());
        }
    }

    public static void LJIIIZ(final String str, final String str2, final long j, final long j2, final boolean z, final boolean z2, final int i, final long j3) {
        int i2;
        CreativeMonitorExperiment.LJII("av_extra_audio_frame_upload_duration", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.extract.UploadFrameMonitorHelper$monitorAudioFrameUploadCostTime$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                String str3 = str;
                String str4 = "error";
                if (str3 == null) {
                    str3 = "error";
                }
                creativeMobEvent.appendParam("aweme_id", str3);
                String str5 = str2;
                if (str5 != null) {
                    str4 = str5;
                }
                creativeMobEvent.appendParam("zip_uri", str4);
                creativeMobEvent.appendParam("cost_time", j);
                creativeMobEvent.appendParam("zip_size", j2 / 1024);
                creativeMobEvent.appendParam("success", z ? 1 : 0);
                creativeMobEvent.appendParam("pendingTask", z2 ? 1 : 0);
                creativeMobEvent.appendParam("failedTaskCount", i);
                creativeMobEvent.appendParam("create_time", j3);
                return Unit.INSTANCE;
            }
        });
        try {
            JSONObject jSONObject = new JSONObject();
            String str3 = "error";
            if (str == null) {
                str = "error";
            }
            jSONObject.put("aweme_id", str);
            if (str2 != null) {
                str3 = str2;
            }
            jSONObject.put("zip_uri", str3);
            jSONObject.put("cost_time", j);
            jSONObject.put("zip_size", j2 / 1024);
            int i3 = 1;
            if (z) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("success", i2);
            if (!z2) {
                i3 = 0;
            }
            jSONObject.put("pendingTask", i3);
            jSONObject.put("failedTaskCount", i);
            jSONObject.put("create_time", j3);
            TerminalMonitor.monitorDuration("av_extra_audio_frame_upload_duration", new JSONObject().put("duration", 0), jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.ext3.upl6", "moaufraupcosti", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
