package com.ss.android.ugc.aweme.services.external.poi.content;

import android.app.Activity;
import android.content.Context;
import bolts.Task;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public interface ILocalLifeService {
    void clearCommentDirtyDraft();

    void createNewDraft(Context context, List<String> list, String str, Function1<? super Boolean, Unit> function1);

    Pair<List<XBridgeBeanPoiGetPresetData>, BaseShortVideoContext> draftConvertPoiGetPresetDataModel(AwemeDraft awemeDraft, String str, boolean z);

    ArrayList<Task<String>> getCompressAndGetBase64Tasks(ArrayList<String> arrayList, int i, int i2);

    void openPoiImageEditingActivity(Activity activity, PoiImageEditConfig poiImageEditConfig);

    void reportCommentPicShow(String str, Map<String, String> map);

    void startPoiRecordActivity(Activity activity, PoiCreation poiCreation);

    void updateImageInDraft(String str, String str2, String str3, Function1<? super Boolean, Unit> function1);

    boolean updateVideoContextImageIndex(BaseShortVideoContext baseShortVideoContext, int i, int i2);

    public static final class DefaultImpls {
        public static /* synthetic */ ArrayList getCompressAndGetBase64Tasks$default(ILocalLifeService iLocalLifeService, ArrayList arrayList, int i, int i2, int i3, Object obj) {
            if (obj == null) {
                if ((i3 & 2) != 0) {
                    i = 128;
                }
                if ((i3 & 4) != 0) {
                    i2 = 128;
                }
                return iLocalLifeService.getCompressAndGetBase64Tasks(arrayList, i, i2);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCompressAndGetBase64Tasks");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void createNewDraft$default(ILocalLifeService iLocalLifeService, Context context, List list, String str, Function1 function1, int i, Object obj) {
            if (obj == null) {
                if ((i & 8) != 0) {
                    function1 = null;
                }
                iLocalLifeService.createNewDraft(context, list, str, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createNewDraft");
        }
    }
}
