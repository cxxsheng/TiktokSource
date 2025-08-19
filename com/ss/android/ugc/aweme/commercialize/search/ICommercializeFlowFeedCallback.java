package com.ss.android.ugc.aweme.commercialize.search;

import X.InterfaceC877540YNx;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public interface ICommercializeFlowFeedCallback {

    public static final class DefaultImpls {
        public static JSONObject getSearchParams(ICommercializeFlowFeedCallback iCommercializeFlowFeedCallback) {
            return null;
        }
    }

    void LIZ(Aweme aweme);

    void LIZIZ();

    boolean LIZJ();

    InterfaceC877540YNx LIZLLL();

    void LJ(View view);

    void LJFF();

    void LJI();

    int LJJIJIIJI();

    void LLLLII();

    long getCurrentPosition();

    String getEventType();

    String getSearchId();

    JSONObject getSearchParams();

    void pauseVideo();
}
