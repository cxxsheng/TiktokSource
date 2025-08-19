package com.ss.android.ugc.aweme.ml.impl.user_activity;

import X.C03W1;
import X.C13C9;
import X.C19948512ue;
import X.C199926134f;
import X.InterfaceC19936012sd;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartUserActivityServiceImpl$historyFeatureBuildHelper$1 implements InterfaceC19936012sd {
    public final ConcurrentLinkedDeque<Pair<String, Long>> a = new ConcurrentLinkedDeque<>();
    public final ConcurrentLinkedDeque<ConcurrentLinkedDeque<Pair<String, Long>>> b = new ConcurrentLinkedDeque<>();
    public final int c = 50;
    public boolean d;
    public final /* synthetic */ SmartUserActivityServiceImpl e;

    public final class SaveContent {

        @SerializedName("list")
        public ConcurrentLinkedDeque<ConcurrentLinkedDeque<Pair<String, Long>>> list;

        public final ConcurrentLinkedDeque<ConcurrentLinkedDeque<Pair<String, Long>>> getList() {
            return this.list;
        }

        public final void setList(ConcurrentLinkedDeque<ConcurrentLinkedDeque<Pair<String, Long>>> concurrentLinkedDeque) {
            this.list = concurrentLinkedDeque;
        }

        public SaveContent() {
        }
    }

    public final void LIZIZ() {
        ConcurrentLinkedDeque<ConcurrentLinkedDeque<Pair<String, Long>>> list;
        if (!this.d) {
            MLCommonService.Companion.getClass();
            C03W1.LIZ.addCommonEventListener("app_background", this);
            if (this.e.q > 0) {
                try {
                    String strLJFF = C199926134f.LJFF("smart_user_activity_service");
                    if (!Intrinsics.areEqual(strLJFF, "")) {
                        SaveContent saveContent = (SaveContent) C13C9.LIZ(strLJFF, SaveContent.class);
                        if (saveContent != null && (list = saveContent.getList()) != null) {
                            Iterator<ConcurrentLinkedDeque<Pair<String, Long>>> it = list.iterator();
                            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                            while (it.hasNext()) {
                                this.b.add(it.next());
                            }
                        }
                        Objects.toString(this.b);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.im.user_activity.SmartUserActivityServiceImpl$historyFeatureBuildHelper$1", "loadFeature", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
            this.d = true;
        }
    }

    public SmartUserActivityServiceImpl$historyFeatureBuildHelper$1(SmartUserActivityServiceImpl smartUserActivityServiceImpl) {
        this.e = smartUserActivityServiceImpl;
    }

    public final void LIZ(String curScene) {
        Intrinsics.checkNotNullParameter(curScene, "curScene");
        this.a.addFirst(new Pair<>(curScene, Long.valueOf(System.currentTimeMillis())));
        if (this.a.size() > this.c) {
            this.a.removeLast();
        }
    }

    @Override // X.InterfaceC19936012sd
    public void onSmartCommonEvent(String event, C19948512ue c19948512ue) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (Intrinsics.areEqual(event, "app_background") && AppMonitor.INSTANCE.isAppBackground() && this.e.q > 0) {
            ConcurrentLinkedDeque<Pair<String, Long>> sessionUserActivityPathInfo = this.a;
            Intrinsics.checkNotNullParameter(sessionUserActivityPathInfo, "sessionUserActivityPathInfo");
            if (!sessionUserActivityPathInfo.isEmpty()) {
                SaveContent saveContent = new SaveContent();
                this.b.addFirst(sessionUserActivityPathInfo);
                if (this.b.size() > this.e.q) {
                    this.b.removeLast();
                }
                saveContent.setList(this.b);
                C199926134f.LJIILIIL("smart_user_activity_service", C13C9.LIZIZ(saveContent));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveFeature.sessionUserActivityPathInfo:");
                sb.append(sessionUserActivityPathInfo);
                sb.append(",historyUserActivityInfo:");
                sb.append(this.b);
                StringBuilderCache.release(sb);
            }
            this.a.clear();
            SmartUserActivityServiceImpl smartUserActivityServiceImpl = this.e;
            smartUserActivityServiceImpl.f11324t = "";
            smartUserActivityServiceImpl.f11323m = false;
        }
    }
}
