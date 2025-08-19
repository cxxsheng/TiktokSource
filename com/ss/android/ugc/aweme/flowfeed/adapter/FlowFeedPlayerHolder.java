package com.ss.android.ugc.aweme.flowfeed.adapter;

import android.content.Context;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.WeakHashMap;

/* loaded from: classes15.dex */
public class FlowFeedPlayerHolder {
    public static FlowFeedPlayerHolder instance = new FlowFeedPlayerHolder();
    public final WeakHashMap<Context, IPlayerManager> LIZ = new WeakHashMap<>();
    public final WeakHashMap<Context, OnUIPlayListener> LIZIZ = new WeakHashMap<>();

    public IPlayerManager getFlowFeedPlayer(Context context) {
        IPlayerManager iPlayerManager = this.LIZ.get(context);
        OnUIPlayListener onUIPlayListener = this.LIZIZ.get(context);
        if (iPlayerManager != null && onUIPlayListener != null && iPlayerManager.getOnUIPlayListener() != onUIPlayListener) {
            iPlayerManager.setOnUIPlayListener(onUIPlayListener);
        }
        return iPlayerManager;
    }
}
