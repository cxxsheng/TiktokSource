package kotlin.io.path;

import java.nio.file.FileVisitOption;
import java.nio.file.LinkOption;
import java.util.Set;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;

/* loaded from: classes47.dex */
public final class LinkFollowing {
    public static final LinkFollowing INSTANCE = new LinkFollowing();
    public static final LinkOption[] nofollowLinkOption = {LinkOption.NOFOLLOW_LINKS};
    public static final LinkOption[] followLinkOption = new LinkOption[0];
    public static final Set<FileVisitOption> nofollowVisitOption = SetsKt__SetsKt.emptySet();
    public static final Set<FileVisitOption> followVisitOption = SetsKt__SetsJVMKt.setOf(FileVisitOption.FOLLOW_LINKS);

    public final LinkOption[] toLinkOptions(boolean z) {
        if (z) {
            return followLinkOption;
        }
        return nofollowLinkOption;
    }

    public final Set<FileVisitOption> toVisitOptions(boolean z) {
        if (z) {
            return followVisitOption;
        }
        return nofollowVisitOption;
    }
}
