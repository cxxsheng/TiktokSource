package okio;

import kotlin.jvm.internal.Intrinsics;
import okio.FileSystem;

/* loaded from: classes47.dex */
public final class SystemFileSystem {
    public static /* synthetic */ void getSYSTEM$annotations(FileSystem.Companion companion) {
    }

    public static final /* synthetic */ FileSystem getSYSTEM(FileSystem.Companion companion) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        return FileSystem.SYSTEM;
    }
}
