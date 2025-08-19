package com.ss.android.ugc.aweme.feed.plato.business.experience.enforcelog.coldstart;

import X.C03RH;
import X.C03RJ;
import X.C19948612uf;
import X.C595102Dq;
import X.C958503i8;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.ab.LiveItemInitOpt;
import com.ss.android.ugc.aweme.feed.plato.business.experience.enforcelog.coldstart.VideoDeliveryColdStartComponent;
import com.ss.android.ugc.aweme.feed.plato.business.experience.enforcelog.experiment.ColdStartExperiment;
import com.ss.android.ugc.aweme.feed.plato.business.experience.enforcelog.experiment.Config;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class VideoDeliveryColdStartComponent extends AbsFeedComponent {
    public final TransmitHandler j;
    public final ConcurrentLinkedDeque<Aweme> k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final C03RH f9980m;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "VideoDeliveryColdStartComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        CopyOnWriteArrayList<WeakReference<C03RJ>> copyOnWriteArrayList = C958503i8.LIZ;
        C958503i8.LIZJ(this.f9980m);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.03RH] */
    public VideoDeliveryColdStartComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VideoDeliveryColdStartComponent_<init>_handler");
        this.j = transmitHandler;
        this.k = new ConcurrentLinkedDeque<>();
        this.f9980m = new C03RJ() { // from class: X.03RH
            @Override // X.C03RJ
            public void onEvent(final String event) {
                List<String> events;
                Intrinsics.checkNotNullParameter(event, "event");
                Config config = (Config) ColdStartExperiment.LIZIZ.getValue();
                final VideoDeliveryColdStartComponent videoDeliveryColdStartComponent = this.LIZ;
                if (config.getEnable() && (events = config.getEvents()) != null && events.contains(event)) {
                    videoDeliveryColdStartComponent.j.post(new Runnable(event) { // from class: X.03RI
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:73:0x013b A[EDGE_INSN: B:73:0x013b->B:64:0x013b BREAK  A[LOOP:0: B:24:0x0076->B:74:?], SYNTHETIC] */
                        /* JADX WARN: Removed duplicated region for block: B:74:? A[LOOP:0: B:24:0x0076->B:74:?, LOOP_END, SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() throws org.json.JSONException {
                            /*
                                Method dump skipped, instructions count: 336
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C03RI.run():void");
                        }
                    });
                }
            }
        };
    }

    public static boolean LJL(Aweme aweme) throws JSONException {
        Object objLJJZ = LJJZ(aweme, "r_43");
        if (objLJJZ == null) {
            return false;
        }
        try {
            if (Double.parseDouble(objLJJZ.toString()) != 1.0d) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pla1.bu.exp2.enf.col6.vid123", "hatag", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        Aweme item = this.a.feedDataContext().getItem(i);
        if (item == null) {
            return;
        }
        if ((!item.isLive() || !((Boolean) LiveItemInitOpt.LIZ.getValue()).booleanValue()) && LJL(item)) {
            this.k.addFirst(item);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        CopyOnWriteArrayList<WeakReference<C03RJ>> copyOnWriteArrayList = C958503i8.LIZ;
        C958503i8.LIZ(this.f9980m);
    }

    public static Object LJJZ(Aweme aweme, String str) throws JSONException {
        String aid = aweme.getAid();
        if (aid == null) {
            return null;
        }
        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("feed_aweme");
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("awemeId", aid);
        jSONObject.putOpt("type", "cloud");
        jSONObject.putOpt("awemeObj", aweme);
        if (c19948612ufLJIIL == null) {
            return null;
        }
        return c19948612ufLJIIL.LJFF(str, jSONObject);
    }
}
