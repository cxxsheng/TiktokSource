package com.ss.android.ugc.aweme.miniapp_impl.dependImpl;

import android.content.Context;
import com.ss.android.ugc.aweme.miniapp_api.depend.IConstantDepend;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import java.io.File;

/* loaded from: classes48.dex */
public final class e implements IConstantDepend {
    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IConstantDepend
    public final String getAVIntentExtraFilePath() {
        return "file_path";
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.depend.IConstantDepend
    public final File getMiniGameUserDir(Context context, String str) {
        return MiniGameServiceProxy.inst().getService().getMiniGameUserDir(context, str);
    }
}
