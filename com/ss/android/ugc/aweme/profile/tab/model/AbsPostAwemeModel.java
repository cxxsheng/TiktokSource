package com.ss.android.ugc.aweme.profile.tab.model;

import X.AbstractC1023460cdB;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.ProfileUnLoginPostGuide;
import com.ss.android.ugc.aweme.profile.model.User;
import io.reactivex.Observable;
import java.util.Collection;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class AbsPostAwemeModel extends AbstractC1023460cdB<Aweme, FeedItemList> {
    public boolean a;
    public boolean b;
    public LastRequestResult c = LastRequestResult.NONE;

    public void LJIIJJI(Aweme aweme, String str) {
    }

    public void LJIILL(Aweme aweme, String str) {
    }

    public void LJIIZILJ(String str, Collection collection) {
    }

    public boolean LJIJJ(Aweme aweme, Aweme aweme2, String str) {
        return false;
    }

    public Observable<FeedItemList> LJIL(String str) {
        return null;
    }

    public int LJJ() {
        return 0;
    }

    public int LJJI() {
        return 0;
    }

    public ProfileUnLoginPostGuide LJJII() {
        return null;
    }

    public String LJJIIJ() {
        return "";
    }

    public void LJJIIZ() {
    }

    public boolean LJJIIZI(Aweme aweme, boolean z) {
        return false;
    }

    public boolean LJJIJIIJIL() {
        return false;
    }

    public boolean LJJIJIL() {
        return false;
    }

    public boolean LJJIJL() {
        return false;
    }

    public void LJJIZ(FeedItemList feedItemList) {
        Intrinsics.checkNotNullParameter(feedItemList, "feedItemList");
    }

    public void LJJJ() {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes6.dex */
    public static final class LastRequestResult {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LastRequestResult[] $VALUES;
        public static final LastRequestResult FAILED;
        public static final LastRequestResult NONE;
        public static final LastRequestResult SUCCESS;
        public final int result;

        public static EnumEntries<LastRequestResult> getEntries() {
            return $ENTRIES;
        }

        public final int getResult() {
            return this.result;
        }

        public static LastRequestResult[] values() {
            return (LastRequestResult[]) $VALUES.clone();
        }

        static {
            LastRequestResult lastRequestResult = new LastRequestResult("NONE", 0, 0);
            NONE = lastRequestResult;
            LastRequestResult lastRequestResult2 = new LastRequestResult("SUCCESS", 1, 1);
            SUCCESS = lastRequestResult2;
            LastRequestResult lastRequestResult3 = new LastRequestResult("FAILED", 2, 2);
            FAILED = lastRequestResult3;
            LastRequestResult[] lastRequestResultArr = {lastRequestResult, lastRequestResult2, lastRequestResult3};
            $VALUES = lastRequestResultArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lastRequestResultArr);
        }

        public static LastRequestResult valueOf(String str) {
            return (LastRequestResult) Enum.valueOf(LastRequestResult.class, str);
        }

        public LastRequestResult(String str, int i, int i2) {
            this.result = i2;
        }
    }

    public void LJIILIIL() {
        FeedItemList data = getData();
        if (data != null) {
            data.setMaxCursor(0L);
            data.setHasMore(0);
            data.setItems(null);
        }
    }

    public final void LJJJIL(int i, String uid, List list) {
        String authorUid;
        Aweme aweme;
        User author;
        Intrinsics.checkNotNullParameter(uid, "uid");
        if (list == null) {
            return;
        }
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            Aweme aweme2 = (Aweme) list.get(i2);
            if (aweme2 != null) {
                authorUid = aweme2.getAuthorUid();
            } else {
                authorUid = null;
            }
            if (TextUtils.equals(authorUid, uid) && (aweme = (Aweme) list.get(i2)) != null && (author = aweme.getAuthor()) != null) {
                author.newFriendType = i;
            }
        }
    }
}
