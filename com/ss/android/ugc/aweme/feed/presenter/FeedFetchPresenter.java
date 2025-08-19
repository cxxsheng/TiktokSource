package com.ss.android.ugc.aweme.feed.presenter;

import X.AbstractC1020580cYX;
import X.AbstractC1022640cbr;
import X.AbstractC1023460cdB;
import X.C0UXB;
import X.C0UXC;
import X.C0Z31;
import X.C1232270i3y;
import X.C1267790izG;
import X.C1267820izJ;
import X.C1275880jCJ;
import X.C1289380jY5;
import X.C20060513Ui;
import X.C20222813xn;
import X.C21012084x;
import X.C2178201A6l;
import X.C2255181D8n;
import X.C779420Ub3;
import X.InterfaceC1023630cdS;
import X.InterfaceC1232220i3t;
import X.InterfaceC20222913xo;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.common.jato.Jato;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ab.GcSuppressAB;
import com.ss.android.ugc.aweme.classpreload.TriggerEvent;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeFeedTaskGuideService;
import com.ss.android.ugc.aweme.downgradeimpl.GoldInteractionDowngradeImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedAppLogParams;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.netdetector.fetchfeed.NoNetDetectHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.ug.report.FrameTabReporter;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FpsMonitorFactory;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.subjects.PublishSubject;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class FeedFetchPresenter extends BaseListPresenter<AbstractC1022640cbr<? extends AbstractC1023460cdB<Aweme, FeedItemList>>> {
    public boolean a;
    public C0Z31 b;
    public InterfaceC20222913xo c;
    public InterfaceC1232220i3t d;
    public boolean e;
    public boolean f;
    public String g;
    public final C20060513Ui h;

    public FeedFetchPresenter() {
        this.g = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v28, types: [X.0G80] */
    /* JADX WARN: Type inference failed for: r0v30, types: [X.0G80] */
    /* JADX WARN: Type inference failed for: r0v56, types: [X.0G80] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0G80] */
    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onSuccess() {
        T t2;
        boolean z;
        T t3 = this.mModel;
        if (t3 != 0 && ((AbstractC1022640cbr) t3).LJJJJ() != null && ((AbstractC1022640cbr) this.mModel).LJJJJ().getExtra() != null) {
            C2255181D8n.LIZIZ.LJI(((AbstractC1022640cbr) this.mModel).LJJJJ().getExtra().LIZJ());
        }
        if (((Boolean) GcSuppressAB.LIZIZ.getValue()).booleanValue()) {
            Jato.requestBlockGc(5000L);
        }
        C1289380jY5.LJI("feed", "hot", null);
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        FrameTabReporter.LJIIJ(0, "homepage_hot", "success", null);
        getModel().getData();
        NoNetDetectHelper.LIZ.set(true);
        T t4 = this.mModel;
        if (t4 != 0 && ((AbstractC1022640cbr) t4).LJJJJ() != null) {
            GoldInteractionDowngradeImpl.LIZ().updateCanGoldInteraction(((AbstractC1022640cbr) this.mModel).LJJJJ().getItems());
        }
        C20060513Ui c20060513Ui = this.h;
        if (c20060513Ui != null) {
            String requestMethod = this.g;
            FeedAppLogParams feedAppLogParams = new FeedAppLogParams((FeedItemList) getModel().getData(), ((AbstractC1022640cbr) getModel()).LJJJJ(), ((AbstractC1023460cdB) getModel()).getItems(), ((AbstractC1022640cbr) getModel()).LJJJIL(), ((AbstractC1022640cbr) getModel()).LJJJ());
            Intrinsics.checkNotNullParameter(requestMethod, "requestMethod");
            c20060513Ui.LIZ(1, requestMethod, feedAppLogParams, null);
        }
        String str = this.g;
        if (this.a) {
            this.a = false;
            T t5 = this.mModel;
            if (t5 != 0) {
                ((AbstractC1022640cbr) t5).LJJJJL(false);
            }
        }
        C20222813xn c20222813xn = new C20222813xn();
        c20222813xn.LIZIZ = str;
        EventBusWrapper.post(c20222813xn);
        if (!C1267790izG.LIZIZ) {
            C1267790izG.LIZIZ = true;
            FpsMonitorFactory.LIZ("system_launch_focus_feed").stop();
            if (!C1267790izG.LIZJ) {
                FpsMonitorFactory.LIZ("system_launch_feed_play").start();
            }
            C1275880jCJ.LJ("feed_bind");
            PublishSubject<TriggerEvent> publishSubject = C1267820izJ.LIZ;
            C1267820izJ.LIZ(TriggerEvent.ON_FIRST_FEED_BIND);
        }
        C0Z31 c0z31 = this.b;
        if (c0z31 != null) {
            if (this.e && !this.f) {
                z = false;
            } else {
                z = true;
            }
            c0z31.Sn(z);
        }
        this.e = false;
        this.f = false;
        InterfaceC20222913xo interfaceC20222913xo = this.c;
        if (interfaceC20222913xo != null && (t2 = this.mModel) != 0) {
            interfaceC20222913xo.LJJII(((AbstractC1022640cbr) t2).LJJJJIZL());
        } else {
            interfaceC20222913xo.LJJII(0);
        }
        if (this.d != null) {
            C1232270i3y c1232270i3y = new C1232270i3y();
            T t6 = this.mModel;
            if (t6 != 0 && ((AbstractC1023460cdB) t6).getListQueryType() == 8) {
                c1232270i3y.LIZ = true;
            }
            this.d.LJLJJLL(c1232270i3y);
        }
        super.onSuccess();
        if (getModel() != 0 && getModel().getData() != null) {
            C0UXB c0uxb = C0UXC.LIZ;
            String requestId = ((FeedItemList) getModel().getData()).getRequestId();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (requestId != null) {
                c0uxb.LIZ.put(requestId, Long.valueOf(jElapsedRealtime));
            } else {
                c0uxb.getClass();
            }
        }
        if (getModel() != 0 && ((AbstractC1022640cbr) getModel()).LJJJJ() != null) {
            ((AbstractC1022640cbr) getModel()).LJJJJ().getHotSearchGuideWord();
        }
        EventBusWrapper.post(new Object() { // from class: X.0UER
        });
        EventBusWrapper.post(new Object() { // from class: X.03Oc
            public final String LIZ = "FeedResponseBackHandler";

            public final int hashCode() {
                return Objects.hash(this.LIZ);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("FeedGuideEvent:%s", this.LIZ);
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C877103Oc)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C877103Oc) obj).LIZ}, new Object[]{this.LIZ});
            }
        });
        if (DowngradeFeedTaskGuideService.LIZ().isUseNewFeedCardFrame()) {
            DowngradeFeedTaskGuideService.LIZ().notifyFeedTaskCardInsert(1);
        } else {
            EventBusWrapper.post(new C779420Ub3("AwemeRefreshSuccess"));
        }
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.InterfaceC1023640cdT
    public final boolean onItemInsertedNew(C21012084x c21012084x) {
        InterfaceC1023630cdS interfaceC1023630cdS = this.mItemDeletedView;
        if (interfaceC1023630cdS != null) {
            return interfaceC1023630cdS.onItemInsertedNew(c21012084x);
        }
        return false;
    }

    public FeedFetchPresenter(int i) {
        this.g = "";
        this.h = new C20060513Ui();
        this.e = false;
    }

    @Override // X.C2244551CmQ
    public boolean sendRequest(Object... objArr) {
        C1289380jY5.LJIIJJI(0, ((Integer) objArr[0]).intValue(), "feed", "hot");
        return LJJJLIIL(objArr);
    }

    public final boolean LJJJLL(AbstractC1020580cYX abstractC1020580cYX) {
        if (this.mModel != 0 && !isLoading()) {
            Map<String, Boolean> map = FrameTabReporter.LIZ;
            FrameTabReporter.LJIIJ(Integer.valueOf(abstractC1020580cYX.LIZ), "homepage_hot", "start", null);
        }
        return super.sendRequest(abstractC1020580cYX);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LJJJLIIL(final java.lang.Object... r5) {
        /*
            r4 = this;
            r3 = 4
            boolean r0 = LJJJJZI(r3, r5)
            if (r0 == 0) goto L22
            com.ss.android.ugc.aweme.app.event.EventJsonBuilder r2 = com.ss.android.ugc.aweme.app.event.EventJsonBuilder.newBuilder()
            java.lang.Exception r0 = new java.lang.Exception
            r0.<init>()
            java.lang.String r1 = android.util.Log.getStackTraceString(r0)
            java.lang.String r0 = "stackTrace"
            r2.addValuePair(r0, r1)
            org.json.JSONObject r1 = r2.build()
            java.lang.String r0 = "feed_auto_refresh"
            com.ss.android.ugc.aweme.base.TerminalMonitor.monitorCommonLog(r0, r1)
        L22:
            com.ss.android.ugc.aweme.lego.Lego r0 = com.ss.android.ugc.aweme.lego.Lego.INSTANCE
            com.ss.android.ugc.aweme.lego.Lego$TaskTransaction r1 = r0.taskTransaction()
            com.ss.android.ugc.aweme.feed.presenter.FeedFetchPresenter$1 r0 = new com.ss.android.ugc.aweme.feed.presenter.FeedFetchPresenter$1
            r0.<init>()
            r1.addTask(r0)
            r1.commit()
            X.13Ui r0 = r4.h
            if (r0 == 0) goto L5e
            r0 = 0
            r0 = r5[r0]
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r2 = r0.intValue()
            r1 = 1
            if (r2 == r1) goto L74
            r0 = 2
            if (r2 == r0) goto L71
            if (r2 == r3) goto L6e
            r0 = 8
            if (r2 == r0) goto L74
            java.lang.String r0 = ""
        L4e:
            r4.g = r0
            r0 = r5[r1]
            java.lang.Integer r0 = (java.lang.Integer) r0
            r0.intValue()
            X.13Ui r1 = r4.h
            java.lang.String r0 = r4.g
            r1.LIZIZ(r0)
        L5e:
            X.0Z31 r1 = r4.b
            if (r1 == 0) goto L67
            boolean r0 = r4.f
            r1.Sn(r0)
        L67:
            boolean r0 = super.sendRequest(r5)
            r4.e = r0
            return r0
        L6e:
            java.lang.String r0 = "load_more"
            goto L4e
        L71:
            java.lang.String r0 = "load_latest"
            goto L4e
        L74:
            java.lang.String r0 = "refresh"
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.FeedFetchPresenter.LJJJLIIL(java.lang.Object[]):boolean");
    }

    public final void deleteItemByUid(String str) {
        T t2;
        if (!TextUtils.isEmpty(str) && (t2 = this.mModel) != 0 && ((AbstractC1023460cdB) t2).getItems() != null) {
            for (int size = ((AbstractC1023460cdB) this.mModel).getItems().size() - 1; size >= 0; size--) {
                Aweme aweme = (Aweme) ((AbstractC1023460cdB) this.mModel).getItems().get(size);
                if (aweme != null && TextUtils.equals(str, aweme.getAuthorUid())) {
                    ((AbstractC1023460cdB) this.mModel).getItems().remove(size);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public void onFailed(Exception exc) {
        T t2;
        boolean z;
        Map<String, Boolean> map = FrameTabReporter.LIZ;
        FrameTabReporter.LJIIJ(0, "homepage_hot", "failed", null);
        C1289380jY5.LIZIZ(C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), "feed", "hot", null);
        if (exc != null) {
            CrashlyticsWrapper.logException(new RuntimeException("feed fetch fail", exc));
        } else {
            CrashlyticsWrapper.log(6, "FeedFetchPresenter", "feed fetch fail,don't know why!");
        }
        C20060513Ui c20060513Ui = this.h;
        if (c20060513Ui != null) {
            c20060513Ui.LIZ(0, this.g, null, exc);
        }
        String str = this.g;
        if (this.a) {
            this.a = false;
            T t3 = this.mModel;
            if (t3 != 0) {
                ((AbstractC1022640cbr) t3).LJJJJL(false);
            }
        }
        C20222813xn c20222813xn = new C20222813xn();
        c20222813xn.LIZIZ = str;
        EventBusWrapper.post(c20222813xn);
        C0Z31 c0z31 = this.b;
        if (c0z31 != null) {
            if (this.e && !this.f) {
                z = false;
            } else {
                z = true;
            }
            c0z31.Sn(z);
        }
        this.e = false;
        this.f = false;
        InterfaceC20222913xo interfaceC20222913xo = this.c;
        if (interfaceC20222913xo != null && (t2 = this.mModel) != 0) {
            interfaceC20222913xo.LJJII(((AbstractC1022640cbr) t2).LJJJJIZL());
        } else {
            interfaceC20222913xo.LJJII(0);
        }
        if (this.d == null) {
            throw new NullPointerException("setExtraData");
        }
        super.onFailed(exc);
        Lego lego = Lego.INSTANCE;
        lego.firstRenderWithTimeout();
        lego.bootFinish();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJJJJZI(int r5, java.lang.Object[] r6) {
        /*
            r0 = 4
            r4 = 0
            if (r0 != r5) goto L20
            if (r6 == 0) goto L20
            int r1 = r6.length
            r0 = 2
            r3 = 1
            if (r1 < r0) goto L21
            r0 = r6[r4]
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r1 = r0.intValue()
            r0 = r6[r3]
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            if (r3 != r1) goto L21
            if (r0 != 0) goto L21
        L1f:
            r4 = 1
        L20:
            return r4
        L21:
            int r0 = r6.length
            if (r0 != r3) goto L20
            r2 = r6[r4]
            boolean r0 = r2 instanceof X.AbstractC1020580cYX
            if (r0 == 0) goto L20
            X.0cYX r2 = (X.AbstractC1020580cYX) r2
            int r1 = r2.LIZ
            int r0 = r2.LIZIZ
            if (r3 != r1) goto L20
            if (r0 != 0) goto L20
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.FeedFetchPresenter.LJJJJZI(int, java.lang.Object[]):boolean");
    }
}
