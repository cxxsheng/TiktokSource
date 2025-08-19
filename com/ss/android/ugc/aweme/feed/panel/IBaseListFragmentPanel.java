package com.ss.android.ugc.aweme.feed.panel;

import X.C19894212lt;
import X.InterfaceC1659530tB6;
import X.InterfaceC19889612l9;
import X.InterfaceC19891312lQ;
import X.InterfaceC19895112m2;
import X.InterfaceC20053613Rr;
import X.InterfaceC20128713ic;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface IBaseListFragmentPanel extends InterfaceC19889612l9, InterfaceC20128713ic, InterfaceC19895112m2, InterfaceC20053613Rr, InterfaceC19891312lQ {

    /* renamed from: com.ss.android.ugc.aweme.feed.panel.IBaseListFragmentPanel$-CC, reason: invalid class name */
    /* loaded from: classes45.dex */
    public final /* synthetic */ class CC {
        public static boolean $default$disableExpandSeekbarArea(IBaseListFragmentPanel iBaseListFragmentPanel) {
            return false;
        }

        public static void $default$doOnRenderFirstFrame(long j, Aweme aweme, IBaseListFragmentPanel iBaseListFragmentPanel) {
        }

        public static InterfaceC1659530tB6 $default$getFeedContext(IBaseListFragmentPanel iBaseListFragmentPanel) {
            return null;
        }

        public static void $default$hideInitBgImg(IBaseListFragmentPanel iBaseListFragmentPanel) {
        }

        public static void $default$makeCurrentPlayScene(IBaseListFragmentPanel iBaseListFragmentPanel) {
        }

        public static void $default$preparePlay(IBaseListFragmentPanel iBaseListFragmentPanel, String str) {
        }
    }

    boolean disableExpandSeekbarArea();

    void doOnRenderFirstFrame(Aweme aweme, long j);

    C19894212lt getCommonEnvData(Aweme aweme);

    String getEnterMethodValue();

    InterfaceC1659530tB6 getFeedContext();

    IPlayerManager getPlayerManager();

    String getScene();

    Aweme getSelectedAweme();

    VerticalViewPager getViewPager();

    void hideInitBgImg();

    void makeCurrentPlayScene();

    void onDownloadDone(String str, boolean z);

    /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str);

    /* bridge */ /* synthetic */ void onMdlInternalEvent(int i, JSONObject jSONObject);

    Map<String, String> onReportVideoPlayEvent();

    Map<String, String> onReportVideoPlayFinishEvent();

    Map<String, String> onReportVideoPlayTimeEvent();

    /* bridge */ /* synthetic */ void onStrategyEvent(String str, int i, int i2, String str2);

    void preparePlay(String str);

    void preparePreload(String str);
}
