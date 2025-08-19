package com.ss.android.ugc.aweme.tools.infini.forward.gesture.biz;

import X.AbstractC762950Tpa;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.RectF;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.share_story.layout.DynamicLayout;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.data.NormalTrackTimeStamp;
import com.ss.android.ugc.aweme.tools.infini.forward.gesture.IBaseGestureProcessorProvider;
import com.ss.ugc.aweme.VideoShareInfoStruct;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class CommentShareGestureProcessorProvider implements IBaseGestureProcessorProvider {
    public static CommentShareGestureProcessorProvider LIZJ() {
        return new CommentShareGestureProcessorProvider();
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.forward.gesture.IBaseGestureProcessorProvider
    public final boolean LIZIZ(String layoutTag) {
        Intrinsics.checkNotNullParameter(layoutTag, "layoutTag");
        return Intrinsics.areEqual(layoutTag, "commentSharePostscriptEnhanced");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.forward.gesture.IBaseGestureProcessorProvider
    public final AbstractC762950Tpa LIZ(final Context context, final CreationData creationData, final Pair<Integer, Integer> previewSize) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(previewSize, "previewSize");
        return new AbstractC762950Tpa(context, creationData, previewSize) { // from class: X.0Tpy
            public RectF LIZLLL;
            public RectF LJ;
            public RectF LJFF;

            @Override // X.AbstractC762950Tpa
            public final boolean LIZIZ(float f, float f2) {
                return false;
            }

            @Override // X.AbstractC762950Tpa
            public final PointF LJFF() {
                return null;
            }

            @Override // X.AbstractC762950Tpa
            public final void LJII(DynamicLayout layout, String str, Function0<Unit> onDone) {
                Intrinsics.checkNotNullParameter(layout, "layout");
                Intrinsics.checkNotNullParameter(onDone, "onDone");
            }

            @Override // X.AbstractC762950Tpa
            public final RectF LIZJ() {
                return this.LJ;
            }

            @Override // X.AbstractC762950Tpa
            public final List<InteractStickerStruct> LIZLLL() throws JSONException {
                float height;
                NormalTrackTimeStamp normalTrackTimeStamp;
                String str;
                String str2;
                String str3;
                String str4;
                Object objCreateFailure;
                String str5;
                VideoShareInfoStruct videoShareInfoStruct;
                VideoShareInfoStruct videoShareInfoStruct2;
                VideoShareInfoStruct videoShareInfoStruct3;
                VideoShareInfoStruct videoShareInfoStruct4;
                VideoShareInfoStruct videoShareInfoStruct5;
                VideoShareInfoStruct videoShareInfoStruct6;
                NormalTrackTimeStamp normalTrackTimeStamp2;
                String str6;
                String str7;
                String str8;
                String str9;
                Object objCreateFailure2;
                String str10;
                String str11;
                VideoShareInfoStruct videoShareInfoStruct7;
                VideoShareInfoStruct videoShareInfoStruct8;
                VideoShareInfoStruct videoShareInfoStruct9;
                VideoShareInfoStruct videoShareInfoStruct10;
                VideoShareInfoStruct videoShareInfoStruct11;
                VideoShareInfoStruct videoShareInfoStruct12;
                RectF rectF = this.LIZLLL;
                if (rectF == null) {
                    return super.LIZLLL();
                }
                RectF rectF2 = this.LJ;
                if (rectF2 == null) {
                    return super.LIZLLL();
                }
                float fHeight = (rectF2.height() - rectF.height()) / rectF2.height();
                InteractStickerStruct interactStickerStructLJ = LJ();
                String str12 = null;
                if (interactStickerStructLJ == null) {
                    return null;
                }
                InteractStickerStruct interactStickerStruct = new InteractStickerStruct();
                List<NormalTrackTimeStamp> listLIZJ = C739590St0.LIZJ(interactStickerStructLJ);
                String str13 = "";
                if (listLIZJ != null && (normalTrackTimeStamp2 = (NormalTrackTimeStamp) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ)) != null) {
                    interactStickerStruct.setType(interactStickerStructLJ.getType());
                    height = (normalTrackTimeStamp2.getHeight() * fHeight) / 2.0f;
                    NormalTrackTimeStamp normalTrackTimeStamp3 = new NormalTrackTimeStamp();
                    normalTrackTimeStamp3.setRotation(normalTrackTimeStamp2.getRotation());
                    normalTrackTimeStamp3.setScale(normalTrackTimeStamp2.getScale());
                    normalTrackTimeStamp3.setX(normalTrackTimeStamp2.getX());
                    normalTrackTimeStamp3.setY(normalTrackTimeStamp2.getY() - ((normalTrackTimeStamp2.getHeight() / 2.0f) - ((normalTrackTimeStamp2.getHeight() * fHeight) / 2.0f)));
                    normalTrackTimeStamp3.setStartTime(normalTrackTimeStamp2.getStartTime());
                    normalTrackTimeStamp3.setEndTime(normalTrackTimeStamp2.getEndTime());
                    normalTrackTimeStamp3.setWidth(normalTrackTimeStamp2.getWidth());
                    normalTrackTimeStamp3.setHeight(normalTrackTimeStamp2.getHeight() * fHeight);
                    normalTrackTimeStamp3.setGlobalX(normalTrackTimeStamp2.getGlobalX());
                    normalTrackTimeStamp3.setGlobalY(normalTrackTimeStamp2.getGlobalY() - ((normalTrackTimeStamp2.getHeight() / 2.0f) - ((normalTrackTimeStamp2.getHeight() * fHeight) / 2.0f)));
                    normalTrackTimeStamp3.setGlobalW(normalTrackTimeStamp2.getGlobalW());
                    normalTrackTimeStamp3.setGlobalH(normalTrackTimeStamp2.getGlobalH() * fHeight);
                    normalTrackTimeStamp3.setGlobalWidth(normalTrackTimeStamp2.getGlobalWidth());
                    normalTrackTimeStamp3.setGlobalHeight(normalTrackTimeStamp2.getGlobalHeight());
                    LinkedList linkedList = new LinkedList();
                    linkedList.add(normalTrackTimeStamp3);
                    C739590St0.LIZLLL(interactStickerStruct, linkedList);
                    VideoShareInfoStruct videoShareInfoStruct13 = new VideoShareInfoStruct();
                    ShareToStoryModel shareToStoryModel = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel != null && (videoShareInfoStruct12 = shareToStoryModel.getVideoShareInfoStruct()) != null) {
                        str6 = videoShareInfoStruct12.authorName;
                    } else {
                        str6 = null;
                    }
                    videoShareInfoStruct13.authorName = str6;
                    ShareToStoryModel shareToStoryModel2 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel2 != null && (videoShareInfoStruct11 = shareToStoryModel2.getVideoShareInfoStruct()) != null) {
                        str7 = videoShareInfoStruct11.awemeId;
                    } else {
                        str7 = null;
                    }
                    videoShareInfoStruct13.awemeId = str7;
                    ShareToStoryModel shareToStoryModel3 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel3 != null && (videoShareInfoStruct10 = shareToStoryModel3.getVideoShareInfoStruct()) != null) {
                        str8 = videoShareInfoStruct10.commentId;
                    } else {
                        str8 = null;
                    }
                    videoShareInfoStruct13.commentId = str8;
                    ShareToStoryModel shareToStoryModel4 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel4 != null && (videoShareInfoStruct9 = shareToStoryModel4.getVideoShareInfoStruct()) != null) {
                        str9 = videoShareInfoStruct9.extra;
                    } else {
                        str9 = null;
                    }
                    try {
                        if (str9 == null) {
                            str9 = "";
                        }
                        objCreateFailure2 = new JSONObject(str9);
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.for1.ges.biz.com183", "gint8sti1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                        objCreateFailure2 = null;
                    }
                    JSONObject jSONObject = (JSONObject) objCreateFailure2;
                    if (jSONObject != null) {
                        jSONObject.put("jumpTitle", "查看评论");
                    }
                    videoShareInfoStruct13.extra = String.valueOf(jSONObject);
                    ShareToStoryModel shareToStoryModel5 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel5 != null && (videoShareInfoStruct8 = shareToStoryModel5.getVideoShareInfoStruct()) != null) {
                        str10 = videoShareInfoStruct8.shareFromKey;
                    } else {
                        str10 = null;
                    }
                    videoShareInfoStruct13.shareFromKey = str10;
                    ShareToStoryModel shareToStoryModel6 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel6 != null && (videoShareInfoStruct7 = shareToStoryModel6.getVideoShareInfoStruct()) != null) {
                        str11 = videoShareInfoStruct7.shareFromType;
                    } else {
                        str11 = null;
                    }
                    videoShareInfoStruct13.shareFromType = str11;
                    interactStickerStruct.postShareInfo = videoShareInfoStruct13;
                } else {
                    height = 0.0f;
                }
                List<NormalTrackTimeStamp> listLIZJ2 = C739590St0.LIZJ(interactStickerStructLJ);
                if (listLIZJ2 != null && (normalTrackTimeStamp = (NormalTrackTimeStamp) CollectionsKt___CollectionsKt.firstOrNull((List) listLIZJ2)) != null) {
                    normalTrackTimeStamp.setY(normalTrackTimeStamp.getY() + height);
                    normalTrackTimeStamp.setGlobalY(normalTrackTimeStamp.getGlobalY() + height);
                    float f = 1 - fHeight;
                    normalTrackTimeStamp.setHeight(normalTrackTimeStamp.getHeight() * f);
                    normalTrackTimeStamp.setGlobalH(normalTrackTimeStamp.getGlobalH() * f);
                    LinkedList linkedList2 = new LinkedList();
                    linkedList2.add(normalTrackTimeStamp);
                    C739590St0.LIZLLL(interactStickerStructLJ, linkedList2);
                    VideoShareInfoStruct videoShareInfoStruct14 = new VideoShareInfoStruct();
                    ShareToStoryModel shareToStoryModel7 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel7 != null && (videoShareInfoStruct6 = shareToStoryModel7.getVideoShareInfoStruct()) != null) {
                        str = videoShareInfoStruct6.authorName;
                    } else {
                        str = null;
                    }
                    videoShareInfoStruct14.authorName = str;
                    ShareToStoryModel shareToStoryModel8 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel8 != null && (videoShareInfoStruct5 = shareToStoryModel8.getVideoShareInfoStruct()) != null) {
                        str2 = videoShareInfoStruct5.awemeId;
                    } else {
                        str2 = null;
                    }
                    videoShareInfoStruct14.awemeId = str2;
                    ShareToStoryModel shareToStoryModel9 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel9 != null && (videoShareInfoStruct4 = shareToStoryModel9.getVideoShareInfoStruct()) != null) {
                        str3 = videoShareInfoStruct4.commentId;
                    } else {
                        str3 = null;
                    }
                    videoShareInfoStruct14.commentId = str3;
                    ShareToStoryModel shareToStoryModel10 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel10 != null && (videoShareInfoStruct3 = shareToStoryModel10.getVideoShareInfoStruct()) != null) {
                        str4 = videoShareInfoStruct3.extra;
                    } else {
                        str4 = null;
                    }
                    try {
                        if (str4 != null) {
                            str13 = str4;
                        }
                        JSONObject jSONObject2 = new JSONObject(str13);
                        Uri uri = Uri.parse(jSONObject2.optString("jumpUrl"));
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        jSONObject2.put("jumpUrl", SchemaUtilsKt.removeQueryParameterSafely(uri, "cid").toString());
                        objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.inf.for1.ges.biz.com183", "gint8sti1", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    String str14 = (String) objCreateFailure;
                    if (str14 != null) {
                        str4 = str14;
                    }
                    videoShareInfoStruct14.extra = str4;
                    ShareToStoryModel shareToStoryModel11 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel11 != null && (videoShareInfoStruct2 = shareToStoryModel11.getVideoShareInfoStruct()) != null) {
                        str5 = videoShareInfoStruct2.shareFromKey;
                    } else {
                        str5 = null;
                    }
                    videoShareInfoStruct14.shareFromKey = str5;
                    ShareToStoryModel shareToStoryModel12 = this.LIZIZ.getShareToStoryModel();
                    if (shareToStoryModel12 != null && (videoShareInfoStruct = shareToStoryModel12.getVideoShareInfoStruct()) != null) {
                        str12 = videoShareInfoStruct.shareFromType;
                    }
                    videoShareInfoStruct14.shareFromType = str12;
                    interactStickerStructLJ.postShareInfo = videoShareInfoStruct14;
                }
                return CollectionsKt__CollectionsKt.arrayListOf(interactStickerStructLJ, interactStickerStruct);
            }

            @Override // X.AbstractC762950Tpa
            public final boolean LJI(float f, float f2) {
                RectF rectFLIZ = LIZ();
                if (rectFLIZ == null) {
                    return false;
                }
                float f3 = rectFLIZ.left;
                if (f > rectFLIZ.right || f3 > f) {
                    return false;
                }
                float f4 = rectFLIZ.top;
                if (f2 > rectFLIZ.bottom || f4 > f2) {
                    return false;
                }
                return true;
            }

            @Override // X.AbstractC762950Tpa
            public final void LJIIIIZZ(JSONObject json, Function0<Unit> onDone) {
                RectF rectF;
                Intrinsics.checkNotNullParameter(json, "json");
                Intrinsics.checkNotNullParameter(onDone, "onDone");
                JSONObject jSONObjectOptJSONObject = json.optJSONObject("areaList");
                if (jSONObjectOptJSONObject != null) {
                    JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("commentContentContainer");
                    if (jSONObjectOptJSONObject2 != null) {
                        new RectF((float) jSONObjectOptJSONObject2.optDouble("left", 0.0d), (float) jSONObjectOptJSONObject2.optDouble("top", 0.0d), (float) jSONObjectOptJSONObject2.optDouble("right", 0.0d), (float) jSONObjectOptJSONObject2.optDouble("bottom", 0.0d));
                    }
                    JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("shareContentContainer");
                    RectF rectF2 = null;
                    if (jSONObjectOptJSONObject3 != null) {
                        rectF = new RectF((float) jSONObjectOptJSONObject3.optDouble("left", 0.0d), (float) jSONObjectOptJSONObject3.optDouble("top", 0.0d), (float) jSONObjectOptJSONObject3.optDouble("right", 0.0d), (float) jSONObjectOptJSONObject3.optDouble("bottom", 0.0d));
                    } else {
                        rectF = null;
                    }
                    this.LIZLLL = rectF;
                    JSONObject jSONObjectOptJSONObject4 = jSONObjectOptJSONObject.optJSONObject("outerContainer");
                    if (jSONObjectOptJSONObject4 != null) {
                        rectF2 = new RectF((float) jSONObjectOptJSONObject4.optDouble("left", 0.0d), (float) jSONObjectOptJSONObject4.optDouble("top", 0.0d), (float) jSONObjectOptJSONObject4.optDouble("right", 0.0d), (float) jSONObjectOptJSONObject4.optDouble("bottom", 0.0d));
                    }
                    this.LJ = rectF2;
                }
                if (this.LJFF == null) {
                    this.LJFF = new RectF();
                    onDone.invoke();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, creationData, previewSize);
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(creationData, "creationData");
                Intrinsics.checkNotNullParameter(previewSize, "previewSize");
            }
        };
    }
}
