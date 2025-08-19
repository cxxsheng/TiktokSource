package com.ss.android.ugc.aweme.miniapp_impl.anchor;

import X.C21642219g9;
import X.C21642419gB;
import android.os.Bundle;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.core.IBdpAppInstance;
import com.ss.android.ugc.aweme.feed.core.event.DetailPageState;
import com.ss.android.ugc.aweme.feed.core.event.EntryName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.miniapp_impl.anchor.b;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class a implements b {
    public final /* synthetic */ MiniAppFeedAnchorImpl LIZ;
    public final /* synthetic */ Aweme LIZIZ;
    public final /* synthetic */ String LIZJ;

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppConfigDataReady(JSONObject jSONObject) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    @Deprecated(message = "Deprecated in Java", replaceWith = @ReplaceWith(expression = "false", imports = {}))
    public final boolean onAppFallback(String str) {
        return false;
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onLaunchProgress(int i) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onMetaReady(JSONObject jSONObject) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    @Deprecated(message = "Deprecated in Java", replaceWith = @ReplaceWith(expression = "null", imports = {}))
    public final BdpStartUpParam onPluginInstalled(BdpStartUpParam bdpStartUpParam) {
        return null;
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onScreenStateChange(int i) {
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppCreate(IBdpAppInstance instance) {
        Intrinsics.checkNotNullParameter(instance, "instance");
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onAppExit(int i) {
        MiniAppFeedAnchorImpl miniAppFeedAnchorImpl = this.LIZ;
        String aid = this.LIZIZ.getAid();
        String str = this.LIZJ;
        miniAppFeedAnchorImpl.getClass();
        EntryName entryName = EntryName.Anchor;
        String strValueOf = String.valueOf(4);
        DetailPageState detailPageState = DetailPageState.CLOSE_EVENT;
        if (aid == null) {
            aid = "";
        }
        C21642219g9.LIZIZ.LIZ(new C21642419gB(entryName, str, strValueOf, detailPageState, aid));
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.anchor.b, com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    @Deprecated(message = "Deprecated in Java", replaceWith = @ReplaceWith(expression = "Unit", imports = {}))
    public void onCustomEvent(String str, Bundle bundle) {
        b.a.onCustomEvent(this, str, bundle);
    }

    @Override // com.bytedance.bdp.bdpbase.core.BdpAppStatusListener
    public final void onLaunchFinish(int i, String msg, Bundle bundle) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    public a(MiniAppFeedAnchorImpl miniAppFeedAnchorImpl, Aweme aweme, String str) {
        this.LIZ = miniAppFeedAnchorImpl;
        this.LIZIZ = aweme;
        this.LIZJ = str;
    }
}
