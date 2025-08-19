package com.ss.android.ugc.aweme.sticker.text;

import X.C0TMS;
import X.C2268221DjV;
import X.C740490SuS;
import X.C744300T1l;
import Y.AComparatorS801S0100000_18;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Function;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.InteractTrackPage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.ugc.aweme.creative.ShareToStoryModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS431S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public final class TextStickerDAHelper2 {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZJ(StickerItemModel stickerItemModel) {
        ArrayList arrayList = new ArrayList();
        if (stickerItemModel == null) {
            return arrayList;
        }
        try {
            arrayList.add(C744300T1l.LJIIIIZZ(((TextStickerData) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(stickerItemModel.extra, TextStickerData.class)).getTextWrapList()));
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.tex4", "gtestidte", "java/lang/Exception", ProfileManager.VERSION);
            ToolsLogUtil.e(C740490SuS.LIZIZ, e);
            return arrayList;
        }
    }

    @JvmStatic
    public static final void LIZ(CreationData args, JSONArray stickerTextArray) {
        String title1;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(stickerTextArray, "stickerTextArray");
        ShareToStoryModel shareToStoryModel = args.getShareToStoryModel();
        String title12 = null;
        if (shareToStoryModel != null) {
            title1 = shareToStoryModel.getTitle1();
        } else {
            title1 = null;
        }
        if (!TextUtils.isEmpty(title1)) {
            JSONArray jSONArray = new JSONArray();
            ShareToStoryModel shareToStoryModel2 = args.getShareToStoryModel();
            if (shareToStoryModel2 != null) {
                title12 = shareToStoryModel2.getTitle1();
            }
            jSONArray.put(title12);
            stickerTextArray.put(new JSONObject().put("type", 4).put("data", jSONArray));
        }
    }

    @JvmStatic
    public static final void LIZIZ(CreationData args, JSONArray stickerTextArray) throws JSONException {
        String hashtagName;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(stickerTextArray, "stickerTextArray");
        JSONObject jSONObject = new JSONObject();
        try {
            List<InteractStickerStruct> listLJIIIZ = C0TMS.LJIIIZ(args.getMainBusinessContext(), InteractTrackPage.TRACK_PAGE_EDIT);
            if (listLJIIIZ != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJIIIZ) {
                    if (((InteractStickerStruct) obj).getHashtagInfo() != null) {
                        arrayList.add(obj);
                    }
                }
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS801S0100000_18(AFLambdaS431S0000000_18.get$arr$(6), 1));
                if (listSortedWith != null && !listSortedWith.isEmpty()) {
                    jSONObject.put("type", 11);
                    JSONArray jSONArray = new JSONArray();
                    Iterator it = listSortedWith.iterator();
                    while (it.hasNext()) {
                        HashtagStruct hashtagInfo = ((InteractStickerStruct) it.next()).getHashtagInfo();
                        if (hashtagInfo != null) {
                            hashtagName = hashtagInfo.getHashtagName();
                        } else {
                            hashtagName = null;
                        }
                        if (!TextUtils.isEmpty(hashtagName)) {
                            jSONArray.put(hashtagName);
                        }
                    }
                    jSONObject.put("data", jSONArray);
                    stickerTextArray.put(jSONObject);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.tex.tex4", "ahastagstite", "org/json/JSONException", ProfileManager.VERSION);
            ToolsLogUtil.e(C740490SuS.LIZIZ, e);
        }
    }

    public static String LIZLLL(CreationData creationData, Function function, Function function2) {
        List<StickerItemModel> listEmptyList;
        StringBuilder sb = new StringBuilder();
        ArrayList arrayList = new ArrayList();
        Iterator<InfiniPackData> it = creationData.getEditorData().getPackData().iterator();
        while (it.hasNext()) {
            InfoStickerModel infoStickerModel = it.next().getStickerData().getInfoStickerModel();
            if (infoStickerModel == null || (listEmptyList = infoStickerModel.stickers) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            for (StickerItemModel stickerItemModel : listEmptyList) {
                Object objApply = function.apply(stickerItemModel);
                Intrinsics.checkNotNull(objApply);
                if (((Boolean) objApply).booleanValue()) {
                    Intrinsics.checkNotNull(stickerItemModel);
                    arrayList.add(stickerItemModel);
                }
            }
        }
        if (arrayList.isEmpty()) {
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        Collections.sort(arrayList, new AComparatorS801S0100000_18(AFLambdaS431S0000000_18.get$arr$(7), 1));
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            sb.append((String) function2.apply(arrayList.get(i)));
        }
        String string2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }
}
