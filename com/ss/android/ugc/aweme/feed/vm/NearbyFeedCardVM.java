package com.ss.android.ugc.aweme.feed.vm;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes17.dex */
public final class NearbyFeedCardVM extends QViewModel {
    public final QLiveData<Boolean> a = new QLiveData<>();
    public final QLiveData<Boolean> b = new QLiveData<>();
    public final QLiveData<Integer> c = new QLiveData<>();
    public final MutableLiveData<Boolean> d = new MutableLiveData<>();
    public final QLiveData<Boolean> e = new QLiveData<>();
    public final QLiveData<Boolean> f = new QLiveData<>();
    public final QLiveData<Boolean> g = new QLiveData<>();
    public final MutableLiveData<ResumePauseReason> h = new MutableLiveData<>();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ResumePauseReason {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ResumePauseReason[] $VALUES;
        public static final ResumePauseReason PAUSE_BY_OTHERS;
        public static final ResumePauseReason PAUSE_BY_UNSELECT;
        public static final ResumePauseReason RESUME_BY_OTHERS;
        public static final ResumePauseReason RESUME_BY_SELECT;

        public static EnumEntries<ResumePauseReason> getEntries() {
            return $ENTRIES;
        }

        public static ResumePauseReason[] values() {
            return (ResumePauseReason[]) $VALUES.clone();
        }

        static {
            ResumePauseReason resumePauseReason = new ResumePauseReason("RESUME_BY_SELECT", 0);
            RESUME_BY_SELECT = resumePauseReason;
            ResumePauseReason resumePauseReason2 = new ResumePauseReason("PAUSE_BY_UNSELECT", 1);
            PAUSE_BY_UNSELECT = resumePauseReason2;
            ResumePauseReason resumePauseReason3 = new ResumePauseReason("RESUME_BY_OTHERS", 2);
            RESUME_BY_OTHERS = resumePauseReason3;
            ResumePauseReason resumePauseReason4 = new ResumePauseReason("PAUSE_BY_OTHERS", 3);
            PAUSE_BY_OTHERS = resumePauseReason4;
            ResumePauseReason[] resumePauseReasonArr = {resumePauseReason, resumePauseReason2, resumePauseReason3, resumePauseReason4};
            $VALUES = resumePauseReasonArr;
            $ENTRIES = EnumEntriesKt.enumEntries(resumePauseReasonArr);
        }

        public static ResumePauseReason valueOf(String str) {
            return (ResumePauseReason) Enum.valueOf(ResumePauseReason.class, str);
        }

        public ResumePauseReason(String str, int i) {
        }
    }
}
