package com.ss.android.ugc.aweme.comment.keyboard.refactor.evaluate;

import X.C1058220dXF;
import X.C1071000drr;
import android.text.Editable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.EvaluationContent;
import com.ss.android.ugc.aweme.comment.model.EvaluationImageModel;
import com.ss.android.ugc.aweme.comment.model.EvaluationStickerModel;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.model.ImageSource;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes18.dex */
public final class EvaluationKeyboardHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZJ(EvaluationContent evaluationContent) {
        try {
            return (Map) GsonUtil.fromJson(GsonUtil.toJson(evaluationContent), Map.class);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.eva.eva3", "eva4ma", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            return null;
        }
    }

    public static InputContent LIZIZ(EvaluationContent evaluationContent) {
        Emoji stickerModel;
        ImageSource imageSource;
        List<String> urlList;
        List<String> urlList2;
        Editable.Factory factory = Editable.Factory.getInstance();
        String content = evaluationContent.getContent();
        if (content == null) {
            content = "";
        }
        Editable editableNewEditable = factory.newEditable(content);
        List<TextExtraStruct> textExtra = evaluationContent.getTextExtra();
        if (textExtra != null && editableNewEditable != null) {
            for (TextExtraStruct textExtraStruct : textExtra) {
                if (textExtraStruct.getType() == 0) {
                    MentionEditText.MentionSpan mentionSpan = new MentionEditText.MentionSpan(new C1071000drr(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFACE15"), editableNewEditable.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd()).toString(), textExtraStruct.getUserId(), textExtraStruct.getType(), textExtraStruct.getAtUserType(), textExtraStruct.getSecUid(), textExtraStruct.getUserFollowStatus(), textExtraStruct));
                    boolean zIsStarAtlasTag = textExtraStruct.isStarAtlasTag();
                    TextExtraStruct textExtraStruct2 = mentionSpan.d;
                    if (textExtraStruct2 != null) {
                        textExtraStruct2.setStarAtlasTag(zIsStarAtlasTag);
                    }
                    if (!TextUtils.isEmpty(textExtraStruct.getAwemeId())) {
                        String awemeId = textExtraStruct.getAwemeId();
                        mentionSpan.e = awemeId;
                        TextExtraStruct textExtraStruct3 = mentionSpan.d;
                        if (textExtraStruct3 != null) {
                            textExtraStruct3.setAwemeId(awemeId);
                        }
                    }
                    int subtype = textExtraStruct.getSubtype();
                    mentionSpan.f = subtype;
                    TextExtraStruct textExtraStruct4 = mentionSpan.d;
                    if (textExtraStruct4 != null) {
                        textExtraStruct4.setSubType(subtype);
                    }
                    editableNewEditable.setSpan(mentionSpan, textExtraStruct.getStart(), textExtraStruct.getEnd(), 33);
                }
            }
        }
        InputContent inputContent = new InputContent();
        inputContent.LJIIJ = new C1058220dXF(evaluationContent.getScore(), evaluationContent.getQuestion(), evaluationContent.getCustomExtensionSelect());
        inputContent.setText(editableNewEditable);
        EvaluationStickerModel sticker = evaluationContent.getSticker();
        List<ImageModel> mutableList = null;
        if (sticker != null) {
            stickerModel = sticker.getStickerModel();
        } else {
            stickerModel = null;
        }
        inputContent.LIZLLL(stickerModel);
        List<EvaluationImageModel> imageList = evaluationContent.getImageList();
        if (imageList != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageList, 10));
            for (EvaluationImageModel evaluationImageModel : imageList) {
                ImageModel imageModel = new ImageModel();
                imageModel.setUrlList(new ArrayList());
                String imageUrl = evaluationImageModel.getImageUrl();
                if (imageUrl != null && imageUrl.length() != 0 && (urlList2 = imageModel.getUrlList()) != null) {
                    urlList2.add(imageUrl);
                }
                String imageUrl2 = evaluationImageModel.getImageUrl();
                if (imageUrl2 != null && imageUrl2.length() != 0) {
                    imageSource = ImageSource.NET;
                } else {
                    imageSource = ImageSource.DEFAULT;
                }
                imageModel.setSources(imageSource);
                String coverImagePath = evaluationImageModel.getCoverImagePath();
                if (coverImagePath != null && coverImagePath.length() > 0 && (urlList = imageModel.getUrlList()) != null) {
                    urlList.add(coverImagePath);
                }
                arrayList.add(imageModel);
            }
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        }
        inputContent.LJFF(mutableList);
        return inputContent;
    }

    public static int LIZ(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                return 0;
            }
            return 1;
        }
        if (!z2) {
            return 0;
        }
        return 2;
    }

    public static int LJFF(int i, Object obj) {
        Integer intOrNull;
        if (obj instanceof Integer) {
            return ((Number) obj).intValue();
        }
        if (!(obj instanceof String) || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull((String) obj)) == null) {
            return i;
        }
        return intOrNull.intValue();
    }

    public static void LIZLLL(int i, Map map) {
        Event event = new Event("CommentEvaluationCardJSBEvent", System.currentTimeMillis(), null);
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("eventType", Integer.valueOf(i));
        if (map == null) {
            map = MapsKt__MapsKt.emptyMap();
        }
        pairArr[1] = TuplesKt.to("eventInfo", map);
        event.setMapParams(MapsKt__MapsKt.mapOf(pairArr));
        EventCenter.enqueueEvent(event);
    }

    public static void LJ(int i, String state, Map map, Function2 function2) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (function2 != null) {
            Pair[] pairArr = new Pair[2];
            pairArr[0] = TuplesKt.to("eventType", Integer.valueOf(i));
            if (map == null) {
                map = MapsKt__MapsKt.emptyMap();
            }
            pairArr[1] = TuplesKt.to("eventInfo", map);
            function2.invoke(state, MapsKt__MapsKt.mapOf(pairArr));
        }
    }
}
