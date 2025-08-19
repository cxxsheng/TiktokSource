package com.ss.android.ugc.aweme.hotspot.share.hotsearch;

import X.C786970UnE;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV2;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class HotSearchPageCommandParams extends ShareCommandParams {
    public static final HotSearchPageCommandParams INSTANCE = new HotSearchPageCommandParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("share_id");
        if (string == null) {
            string = "";
        }
        String string2 = sharePackage.getExtras().getString("share_scene");
        if (string2 == null) {
            string2 = "";
        }
        return new CommandMessageV2(string, new HashMap(), string2);
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final HashMap<String, String> LJIIIZ(SharePackage sharePackage) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        try {
            String string = sharePackage.getExtras().getString("command_placeholder");
            if (string == null) {
                string = "";
            }
            objCreateFailure = C786970UnE.LIZLLL(new JSONObject(string));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.hot.sha.hot1.hot37", "gcar6dep7i", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        HashMap<String, String> map = (HashMap) objCreateFailure;
        if (map == null) {
            return new HashMap<>();
        }
        return map;
    }
}
