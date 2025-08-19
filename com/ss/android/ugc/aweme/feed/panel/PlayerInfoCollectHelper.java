package com.ss.android.ugc.aweme.feed.panel;

import X.C1272670j78;
import X.C1273190j7y;
import X.C1273510j8U;
import X.C1273750j8s;
import X.C393401Yb;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import com.bytedance.libcore.perfdatamanager.PerfDataManager;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.FeedPlayBufferingParam;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;

/* loaded from: classes21.dex */
public class PlayerInfoCollectHelper implements Observer<FeedPlayBufferingParam> {
    public final QArchLiveData<FeedPlayBufferingParam> buffering;
    public String lastId;
    public long lastStart;
    public String playingSourceId = "";

    public void stop() {
        this.buffering.removeObserver(this);
    }

    public void setPlayingSourceId(String str) {
        this.playingSourceId = str;
    }

    public PlayerInfoCollectHelper(QArchLiveData<FeedPlayBufferingParam> qArchLiveData) {
        this.buffering = qArchLiveData;
    }

    public void start(Fragment fragment) {
        if (!C393401Yb.LIZ()) {
            return;
        }
        this.buffering.observe(fragment, this);
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(FeedPlayBufferingParam feedPlayBufferingParam) {
        if (feedPlayBufferingParam.LIZJ()) {
            this.lastStart = System.currentTimeMillis();
            this.lastId = feedPlayBufferingParam.getId();
            return;
        }
        if (TextUtils.equals(feedPlayBufferingParam.getId(), this.lastId) && !TextUtils.equals(feedPlayBufferingParam.getId(), this.playingSourceId)) {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - this.lastStart);
            C1273190j7y c1273190j7y = C1272670j78.LIZ;
            C1273510j8U c1273510j8U = null;
            if (C1272670j78.LIZJ && C1272670j78.LJFF != null && iCurrentTimeMillis <= 20000) {
                C1273750j8s c1273750j8s = new C1273750j8s(this.lastStart);
                c1273750j8s.LIZLLL = iCurrentTimeMillis;
                if (C1272670j78.LIZJ) {
                    c1273510j8U = C1272670j78.LJFF;
                }
                c1273510j8U.getClass();
                PerfDataManager.LIZIZ(c1273750j8s.LIZ, c1273750j8s.LJ, c1273750j8s.LIZ());
            }
        }
    }
}
