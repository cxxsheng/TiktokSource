package com.ss.android.ugc.aweme.feed.danmaku.pendant;

import X.C527430Kfa;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.io.FilesKt__FileTreeWalkKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes5.dex */
public abstract class AbstractResourceSaver {
    public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{".DS_Store", "__MACOSX"});
    public final AbstractResourceSaver LIZ;
    public final C527430Kfa LIZIZ;

    public abstract String LIZIZ(RemoteResource remoteResource);

    public abstract boolean LIZLLL(RemoteResource remoteResource);

    public abstract Object LJFF(RemoteResource remoteResource, File file, Continuation<? super Unit> continuation);

    public final String LIZ(RemoteResource resource) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(resource, "resource");
        if (LIZLLL(resource)) {
            return LIZIZ(resource);
        }
        AbstractResourceSaver abstractResourceSaver = this.LIZ;
        if (abstractResourceSaver == null || (strLIZ = abstractResourceSaver.LIZ(resource)) == null) {
            return "tmp";
        }
        return strLIZ;
    }

    public static void LIZJ(File targetDir) throws IOException {
        Intrinsics.checkNotNullParameter(targetDir, "targetDir");
        Iterator it = SequencesKt___SequencesKt.filter(FilesKt__FileTreeWalkKt.walkTopDown(targetDir), AFLambdaS365S0000000_12.get$arr$(269)).iterator();
        while (it.hasNext()) {
            FilesKt__UtilsKt.deleteRecursively((File) it.next());
        }
        File file = new File(targetDir, ".resource_ready");
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.pen1.abs57", "marascom10", "java/io/IOException", ProfileManager.VERSION);
        }
    }

    public AbstractResourceSaver(AbstractResourceSaver abstractResourceSaver, C527430Kfa mapper) {
        Intrinsics.checkNotNullParameter(mapper, "mapper");
        this.LIZ = abstractResourceSaver;
        this.LIZIZ = mapper;
    }

    public final Object LJ(RemoteResource remoteResource, File file, Continuation<? super Unit> continuation) {
        if (LIZLLL(remoteResource)) {
            Object objLJFF = LJFF(remoteResource, file, continuation);
            if (objLJFF == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLJFF;
            }
            return Unit.INSTANCE;
        }
        AbstractResourceSaver abstractResourceSaver = this.LIZ;
        if (abstractResourceSaver != null) {
            Object objLJ = abstractResourceSaver.LJ(remoteResource, file, continuation);
            if (objLJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return objLJ;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
