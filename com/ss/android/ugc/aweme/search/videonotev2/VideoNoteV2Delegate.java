package com.ss.android.ugc.aweme.search.videonotev2;

import X.InterfaceC862900XmP;
import X.InterfaceC863310Xn4;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.SearchExtraStruct;
import com.ss.android.ugc.aweme.feed.model.search.VideoNoteItem;
import com.ss.android.ugc.aweme.feed.model.search.VideoNotesV2;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class VideoNoteV2Delegate implements InterfaceC862900XmP {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(561));

    @Override // X.InterfaceC862900XmP
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.InterfaceC862900XmP
    public final boolean LIZJ() {
        return false;
    }

    @Override // X.InterfaceC862900XmP
    public final InterfaceC863310Xn4 LIZ() {
        return (InterfaceC863310Xn4) this.LIZ.getValue();
    }

    @Override // X.InterfaceC862900XmP
    public final List<ChapterInfo> LIZLLL(Aweme aweme) {
        VideoNotesV2 videoNotesV2;
        List<VideoNoteItem> notes;
        int iLongValue;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SearchExtraStruct searchExtraStruct = aweme.getSearchExtraStruct();
        if (searchExtraStruct != null && (videoNotesV2 = searchExtraStruct.getVideoNotesV2()) != null && (notes = videoNotesV2.getNotes()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(notes, 10));
            for (VideoNoteItem videoNoteItem : notes) {
                ChapterInfo chapterInfo = new ChapterInfo();
                chapterInfo.desc = videoNoteItem.getDesc();
                chapterInfo.searchDesc = videoNoteItem.getDescForSearch();
                Long timestamp = videoNoteItem.getTimestamp();
                int iLongValue2 = 0;
                if (timestamp != null) {
                    iLongValue = (int) timestamp.longValue();
                } else {
                    iLongValue = 0;
                }
                chapterInfo.timestamp = iLongValue;
                Long endTime = videoNoteItem.getEndTime();
                if (endTime != null) {
                    iLongValue2 = (int) endTime.longValue();
                }
                chapterInfo.endTime = iLongValue2;
                arrayList.add(chapterInfo);
            }
            return arrayList;
        }
        return null;
    }
}
