package com.ss.android.ugc.aweme.comment;

import X.AbstractC1069060doj;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.param.CommentLongPanelCustomParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentActionParams extends AbstractC1069060doj {
    public final FragmentActivity LJFF;
    public CommentRoot<?> LJI;
    public Fragment LJII;
    public Comment LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public boolean LJIIJJI;
    public VideoCommentPageParam LJIIL;
    public boolean LJIILIIL;
    public final List<? extends QUIModule> LJIILJJIL;
    public int LJIILL;
    public Map<String, String> LJIILLIIL;
    public boolean LJIIZILJ;
    public ShareDialogShowFrom LJIJ;
    public CommentLongPanelCustomParam LJIJI;
    public Boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class ShareDialogShowFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ShareDialogShowFrom[] $VALUES;
        public static final ShareDialogShowFrom COMMENT_ASIDE_SHARE;
        public static final ShareDialogShowFrom LONG_PRESS;

        public static EnumEntries<ShareDialogShowFrom> getEntries() {
            return $ENTRIES;
        }

        public static ShareDialogShowFrom[] values() {
            return (ShareDialogShowFrom[]) $VALUES.clone();
        }

        static {
            ShareDialogShowFrom shareDialogShowFrom = new ShareDialogShowFrom("LONG_PRESS", 0);
            LONG_PRESS = shareDialogShowFrom;
            ShareDialogShowFrom shareDialogShowFrom2 = new ShareDialogShowFrom("COMMENT_ASIDE_SHARE", 1);
            COMMENT_ASIDE_SHARE = shareDialogShowFrom2;
            ShareDialogShowFrom[] shareDialogShowFromArr = {shareDialogShowFrom, shareDialogShowFrom2};
            $VALUES = shareDialogShowFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(shareDialogShowFromArr);
        }

        public static ShareDialogShowFrom valueOf(String str) {
            return (ShareDialogShowFrom) Enum.valueOf(ShareDialogShowFrom.class, str);
        }

        public ShareDialogShowFrom(String str, int i) {
        }
    }

    public CommentActionParams(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LJFF = activity;
        this.LJIILJJIL = CollectionsKt__CollectionsKt.emptyList();
    }
}
