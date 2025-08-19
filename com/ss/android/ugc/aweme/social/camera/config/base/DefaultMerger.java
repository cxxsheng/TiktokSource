package com.ss.android.ugc.aweme.social.camera.config.base;

import com.ss.ugc.aweme.creation.album.AlbumComposer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class DefaultMerger extends BaseMerger {
    @Override // com.ss.android.ugc.aweme.social.camera.config.base.BaseMerger, X.C0LD1
    public final AlbumComposer LJ(AlbumComposer albumComposer) {
        Intrinsics.checkNotNullParameter(albumComposer, "<this>");
        albumComposer.setColumnCount(3);
        return albumComposer;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0056  */
    @Override // com.ss.android.ugc.aweme.social.camera.config.base.BaseMerger, X.C0LD1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.ugc.aweme.EditorComposer LIZIZ(com.ss.ugc.aweme.EditorComposer r7) {
        /*
            r6 = this;
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            com.ss.ugc.aweme.music.Music r5 = r7.getMusic()
            if (r5 == 0) goto L56
            java.lang.Class<com.ss.android.ugc.aweme.services.composer.edit.MusicCompat> r2 = com.ss.android.ugc.aweme.services.composer.edit.MusicCompat.class
            kotlin.jvm.internal.ALambdaS308S0000000_12 r1 = new kotlin.jvm.internal.ALambdaS308S0000000_12
            r0 = 3
            r1.<init>(r0)
            X.C0LD2.LIZ(r5, r2, r1)
            r0 = r5
            com.ss.android.ugc.aweme.services.composer.edit.MusicCompat r0 = (com.ss.android.ugc.aweme.services.composer.edit.MusicCompat) r0     // Catch: java.lang.Throwable -> L1d
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L1d
            goto L30
        L1d:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.so.cam1.con1.ba.DefaultMerger"
            java.lang.String r2 = "merp"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L30:
            java.lang.Throwable r2 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r2 == 0) goto L4d
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "merge social camera but prams not compat: "
            r1.append(r0)
            java.lang.String r0 = r2.getMessage()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.services.apm.api.EnsureManager.ensureNotReachHere(r0)
        L4d:
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.services.composer.edit.MusicCompat
            if (r0 != 0) goto L52
            r5 = 0
        L52:
            com.ss.android.ugc.aweme.services.composer.edit.MusicCompat r5 = (com.ss.android.ugc.aweme.services.composer.edit.MusicCompat) r5
            if (r5 != 0) goto L62
        L56:
            r0 = 760(0x2f8, float:1.065E-42)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r0 = kotlin.jvm.internal.AFLambdaS365S0000000_12.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS365S0000000_12 r0 = (kotlin.jvm.internal.AFLambdaS365S0000000_12) r0
            com.ss.android.ugc.aweme.services.composer.edit.MusicCompat r5 = com.ss.android.ugc.aweme.services.composer.edit.EditComposerDslFunctionsKt.music(r0)
        L62:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.social.camera.exp.SocialCameraEditorMusicAutoSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r5.setAuto(r0)
            r5.setStrategy()
            r7.setMusic(r5)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.social.camera.config.base.DefaultMerger.LIZIZ(com.ss.ugc.aweme.EditorComposer):com.ss.ugc.aweme.EditorComposer");
    }
}
