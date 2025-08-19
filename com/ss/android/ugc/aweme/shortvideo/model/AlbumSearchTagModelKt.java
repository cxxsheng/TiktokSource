package com.ss.android.ugc.aweme.shortvideo.model;

import com.ss.ugc.aweme.creation.album.SearchTagConfig;
import java.util.List;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes9.dex */
public final class AlbumSearchTagModelKt {
    public static final boolean LIZ(AlbumSearchTagModel albumSearchTagModel) {
        Integer tagType;
        Integer tagType2;
        Integer tagType3;
        List<String> tagKeyWords;
        String tagText;
        if (albumSearchTagModel == null) {
            return false;
        }
        Integer tagType4 = albumSearchTagModel.getTagType();
        if ((tagType4 == null || tagType4.intValue() != 1) && (((tagType = albumSearchTagModel.getTagType()) == null || tagType.intValue() != 2) && ((tagType2 = albumSearchTagModel.getTagType()) == null || tagType2.intValue() != 3))) {
            return false;
        }
        Integer tagType5 = albumSearchTagModel.getTagType();
        if ((tagType5 != null && tagType5.intValue() == 1 && ((tagText = albumSearchTagModel.getTagText()) == null || StringsKt__StringsKt.isBlank(tagText))) || ((tagType3 = albumSearchTagModel.getTagType()) != null && tagType3.intValue() == 2 && ((tagKeyWords = albumSearchTagModel.getTagKeyWords()) == null || tagKeyWords.isEmpty()))) {
            return false;
        }
        return true;
    }

    public static final AlbumSearchTagModel LIZIZ(SearchTagConfig searchTagConfig) {
        if (searchTagConfig == null) {
            return null;
        }
        return new AlbumSearchTagModel(Integer.valueOf(searchTagConfig.getTagType().getValue()), searchTagConfig.getTagText(), searchTagConfig.getTagKeyWords(), searchTagConfig.getTagJson(), searchTagConfig.getSearchBarScanLimit(), searchTagConfig.getSearchBarHint(), searchTagConfig.getAlbumPageShowTag(), searchTagConfig.getSearchPageShowTag(), searchTagConfig.getSearchPageShowTagTitle(), Integer.valueOf(searchTagConfig.getScene()), searchTagConfig.getResultPageHideTag(), searchTagConfig.getMaxTagCategory(), searchTagConfig.getEntiretyCategoryName(), searchTagConfig.getFetchVidFeatures(), searchTagConfig.getItemId());
    }
}
