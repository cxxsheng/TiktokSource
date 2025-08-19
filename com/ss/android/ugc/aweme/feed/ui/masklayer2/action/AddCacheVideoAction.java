package com.ss.android.ugc.aweme.feed.ui.masklayer2.action;

import android.content.Context;
import android.view.View;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.feed.cache.offlinemode.download_center.DownLoadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS307S0300000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class AddCacheVideoAction extends OptionAction {
    public final ActionsManager h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddCacheVideoAction(ActionsManager actionsManager) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.h = actionsManager;
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Context context = this.h.f;
        if (context == null) {
            return;
        }
        DownLoadUtils downLoadUtils = DownLoadUtils.LIZ;
        Aweme aweme = this.b;
        downLoadUtils.getClass();
        if (DownLoadUtils.LIZLLL(aweme)) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "视频已加入缓存", null, null, 0, true, null, false, 220, null);
            return;
        }
        Aweme aweme2 = this.b;
        if (aweme2 != null) {
            DownLoadUtils downLoadUtils2 = DownLoadUtils.LIZ;
            Context context2 = v.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            downLoadUtils2.LIZIZ(context2, CollectionsKt__CollectionsJVMKt.listOf(aweme2), new ALambdaS307S0300000_33(this, aweme2, context, 5));
        }
    }
}
