package com.ss.android.ugc.aweme.search.episode;

import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.model.EpisodeData;
import java.util.List;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;

/* loaded from: classes20.dex */
public interface IEpisodeProvider {
    RecyclerView.LayoutManager LIZ(Context context);

    RecyclerView.ItemDecoration LIZIZ(Context context);

    RecyclerView.Adapter<?> LIZJ(Context context, List<EpisodeData> list, Function2<? super Integer, ? super EpisodeData, Unit> function2);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class EpisodeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EpisodeType[] $VALUES;
        public static final EpisodeType Movie;
        public static final EpisodeType Other;
        public static final EpisodeType Tv;

        public static EnumEntries<EpisodeType> getEntries() {
            return $ENTRIES;
        }

        public static EpisodeType[] values() {
            return (EpisodeType[]) $VALUES.clone();
        }

        static {
            EpisodeType episodeType = new EpisodeType("Tv", 0);
            Tv = episodeType;
            EpisodeType episodeType2 = new EpisodeType("Movie", 1);
            Movie = episodeType2;
            EpisodeType episodeType3 = new EpisodeType("Other", 2);
            Other = episodeType3;
            EpisodeType[] episodeTypeArr = {episodeType, episodeType2, episodeType3};
            $VALUES = episodeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(episodeTypeArr);
        }

        public static EpisodeType valueOf(String str) {
            return (EpisodeType) Enum.valueOf(EpisodeType.class, str);
        }

        public EpisodeType(String str, int i) {
        }
    }
}
