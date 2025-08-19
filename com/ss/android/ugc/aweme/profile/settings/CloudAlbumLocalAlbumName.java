package com.ss.android.ugc.aweme.profile.settings;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;

@SettingsKey("creation_cloud_album_local_album_name")
/* loaded from: classes.dex */
public final class CloudAlbumLocalAlbumName {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((CloudAlbumLocalAlbumName$VALUE$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.profile.settings.CloudAlbumLocalAlbumName$VALUE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            Object objCreateFailure;
            try {
                objCreateFailure = SettingsManager.getInstance().getStringValue("creation_cloud_album_local_album_name", "本地相册");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pr.set1.CloudAlbumLocalAlbumName$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str == null) {
                Lazy lazy = CloudAlbumLocalAlbumName.LIZ;
                return "本地相册";
            }
            return str;
        }
    });
}
