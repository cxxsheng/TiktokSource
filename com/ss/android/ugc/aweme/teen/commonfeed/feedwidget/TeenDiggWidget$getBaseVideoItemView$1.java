package com.ss.android.ugc.aweme.teen.commonfeed.feedwidget;

import X.AbstractC1309630k4k;
import X.C09BC;
import X.C0VSS;
import X.C1298460jmj;
import X.C1305620jyH;
import X.C1308570k32;
import X.C1309640k4l;
import X.C1311300k7R;
import X.C1311310k7S;
import X.C1318760kJT;
import X.C1972707hK;
import X.C874400YBv;
import X.C882420Ycn;
import X.InterfaceC1309030k3m;
import Y.ACListenerS40S0200000_28;
import Y.AConsumerS115S0100000_28;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.actionapi.TeenAwemeActionApi;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.DiggChangeEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.DiggAnimationView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS204S1100000_28;
import kotlin.jvm.internal.ALambdaS78S0201000_28;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class TeenDiggWidget$getBaseVideoItemView$1 extends AbstractC1309630k4k implements Observer<C09BC> {
    public DiggAnimationView j;
    public DmtTextView k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public long f12917m;
    public boolean n;
    public final /* synthetic */ View o;
    public final /* synthetic */ TeenDiggWidget p;

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
        EventBusWrapper.unregister(this);
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.dl1(this);
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
        c1318760kJT.al1("digg_aweme", this, false);
    }

    @Override // X.AbstractC1309630k4k
    public final void LJII(C1309640k4l c1309640k4l) {
        long diggCount;
        int userDigg;
        AwemeStatistics statistics;
        super.LJII(c1309640k4l);
        Aweme aweme = this.d;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            diggCount = statistics.getDiggCount();
        } else {
            diggCount = 0;
        }
        this.f12917m = diggCount;
        Aweme aweme2 = this.d;
        boolean z = false;
        if (aweme2 != null) {
            userDigg = aweme2.getUserDigg();
        } else {
            userDigg = 0;
        }
        this.l = userDigg;
        Aweme aweme3 = this.d;
        if (aweme3 != null && aweme3.getUserDigg() == 1) {
            z = true;
        }
        LJIJ(z);
    }

    public final String LJIILIIL(long j) {
        if (!C1308570k32.LIZIZ(this.d) && j > 0) {
            return C874400YBv.LIZ(j);
        }
        return this.o.getContext().getString(R.string.__res_0x7f118880);
    }

    public final void LJIILL(int i) {
        int i2;
        int i3 = 1;
        if (i == 1) {
            i2 = R.string.__res_0x7f112497;
        } else {
            i2 = R.string.__res_0x7f11b4dc;
        }
        DmtToast.makeNeutralToast(this.o.getContext(), i2).show();
        LJIJ(!this.n);
        Aweme aweme = this.d;
        if (aweme != null) {
            if (i == 1) {
                i3 = 0;
            }
            aweme.setUserDigg(i3);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null && Intrinsics.areEqual(c09bc.LIZ, "digg_aweme")) {
            if (C1308570k32.LIZIZ(this.d)) {
                DmtToast.makeNeutralToast(this.p.a, C1308570k32.LIZ(this.d)).show();
            } else {
                if (this.n) {
                    return;
                }
                if (!C1305620jyH.LIZIZ.hasLogin()) {
                    LJIIZILJ("click_double_like");
                } else {
                    LJIILLIIL("click_double_like");
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    @Override // X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) {
        if (view instanceof ViewGroup) {
            this.j = (DiggAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lk4);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2ks_res_0x7f0ab9be);
            EventBusWrapper.register(this);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS40S0200000_28(this, this.p, 26));
        }
    }

    public final void LJIILJJIL(int i) {
        int i2;
        String aid;
        int i3;
        if (this.d == null) {
            return;
        }
        C1311310k7S c1311310k7SLIZJ = C1311300k7R.LIZJ();
        if (i == 1) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        c1311310k7SLIZJ.LIZLLL = i2;
        c1311310k7SLIZJ.LJFF = 1;
        Aweme aweme = this.d;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        c1311310k7SLIZJ.LJI = aid;
        if (TextUtils.equals(this.f, "like")) {
            i3 = 3;
        } else {
            i3 = 0;
        }
        TeenAwemeActionApi.RetrofitApi retrofitApi = TeenAwemeActionApi.LIZ;
        Aweme aweme2 = this.d;
        Intrinsics.checkNotNull(aweme2);
        TeenAwemeActionApi.LIZ.diggAweme(aweme2.getAid(), i, i3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS78S0201000_28(this, i, c1311310k7SLIZJ, 5), 104), new AConsumerS115S0100000_28((Function1) new ALambdaS78S0201000_28(this, i, c1311310k7SLIZJ, 6), 104));
    }

    public final void LJIIZILJ(String str) {
        String requestId;
        String aid;
        String string = this.p.a.getString(R.string.__res_0x7f115099);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        C1305620jyH c1305620jyH = C1305620jyH.LIZIZ;
        Context context = this.p.a;
        String str2 = this.f;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        C0VSS c0vss = new C0VSS();
        c0vss.LIZ.putString("login_title", string);
        Aweme aweme = this.d;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            str3 = aid;
        }
        c0vss.LIZ.putString("group_id", str3);
        Aweme aweme2 = this.d;
        String requestId2 = null;
        if (aweme2 != null) {
            requestId = aweme2.getRequestId();
        } else {
            requestId = null;
        }
        c0vss.LIZ.putString("impr_id", requestId);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme3 = this.d;
        if (aweme3 != null) {
            requestId2 = aweme3.getRequestId();
        }
        c0vss.LIZ.putString("log_pb", c882420Ycn.LJFF(requestId2));
        c1305620jyH.showLogin(context, str2, "click_like", c0vss.LIZ, new ALambdaS204S1100000_28(this, str, 12));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChangeDiggEvent(DiggChangeEvent event) {
        String aid;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme2 = this.d;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(aid, event.getAweme().getAid())) {
            if (!Intrinsics.areEqual(event.getAweme(), this.d) && (aweme = this.d) != null) {
                ModelExtKt.LJIILIIL(aweme, event.getType());
            }
            Aweme aweme3 = this.d;
            boolean z = false;
            if (aweme3 != null && aweme3.getUserDigg() == 1) {
                z = true;
            }
            LJIJ(z);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0050 A[Catch: Exception -> 0x0079, TryCatch #0 {Exception -> 0x0079, blocks: (B:29:0x004c, B:31:0x0050, B:35:0x005d, B:37:0x0061, B:39:0x0066, B:41:0x006a, B:42:0x006d, B:44:0x0071), top: B:52:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a A[Catch: Exception -> 0x0079, TryCatch #0 {Exception -> 0x0079, blocks: (B:29:0x004c, B:31:0x0050, B:35:0x005d, B:37:0x0061, B:39:0x0066, B:41:0x006a, B:42:0x006d, B:44:0x0071), top: B:52:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0071 A[Catch: Exception -> 0x0079, TryCatch #0 {Exception -> 0x0079, blocks: (B:29:0x004c, B:31:0x0050, B:35:0x005d, B:37:0x0061, B:39:0x0066, B:41:0x006a, B:42:0x006d, B:44:0x0071), top: B:52:0x004c }] */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(boolean r10) {
        /*
            r9 = this;
            r9.n = r10
            com.ss.android.ugc.aweme.teen.commonfeed.ui.widget.DiggAnimationView r0 = r9.j
            if (r0 == 0) goto L9
            r0.setSelected(r10)
        L9:
            r4 = 1
            r6 = 0
            r1 = 1
            r2 = 0
            if (r10 == 0) goto L32
            int r0 = r9.l
            if (r0 != r1) goto L2e
            long r7 = r9.f12917m
            int r0 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r0 >= 0) goto L25
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.d
            if (r0 == 0) goto L48
            boolean r0 = r0.isDelete()
            if (r0 != r1) goto L48
        L25:
            long r4 = r9.f12917m
        L27:
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 >= 0) goto L4c
            r4 = 0
            goto L4c
        L2e:
            long r0 = r9.f12917m
            long r4 = r4 + r0
            goto L27
        L32:
            int r0 = r9.l
            if (r0 != r1) goto L40
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.d
            if (r0 == 0) goto L43
            boolean r0 = r0.isDelete()
            if (r0 != r1) goto L43
        L40:
            long r4 = r9.f12917m
            goto L27
        L43:
            long r0 = r9.f12917m
            long r4 = r0 - r4
            goto L27
        L48:
            r9.f12917m = r4
            r4 = 0
        L4c:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.d     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L66
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> L79
            boolean r0 = r0.isDelete()     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L66
            int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r0 != 0) goto L66
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r9.k     // Catch: java.lang.Exception -> L79
            if (r1 == 0) goto L96
            r0 = 4
            r1.setVisibility(r0)     // Catch: java.lang.Exception -> L79
            return
        L66:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r9.k     // Catch: java.lang.Exception -> L79
            if (r0 == 0) goto L6d
            r0.setVisibility(r6)     // Catch: java.lang.Exception -> L79
        L6d:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r9.k     // Catch: java.lang.Exception -> L79
            if (r1 == 0) goto L96
            java.lang.String r0 = r9.LJIILIIL(r4)     // Catch: java.lang.Exception -> L79
            r1.setText(r0)     // Catch: java.lang.Exception -> L79
            return
        L79:
            r6 = move-exception
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r4 = "1"
            java.lang.String r1 = "c.s.a.u.aw.te.com12.fee16.TeenDiggWidget$getBaseVideoItemView$1"
            java.lang.String r0 = "udigv"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r5, r4)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r9.k
            if (r1 == 0) goto L90
            java.lang.String r0 = r9.LJIILIIL(r2)
            r1.setText(r0)
        L90:
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.logException(r6)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r6)
        L96:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.teen.commonfeed.feedwidget.TeenDiggWidget$getBaseVideoItemView$1.LJIJ(boolean):void");
    }

    public final void LJIILLIIL(String str) {
        Long lValueOf;
        HashMap<String, String> extraMob;
        String aid;
        String authorUid;
        String authorUid2;
        String requestId;
        String requestId2;
        Object obj;
        String hotId;
        String title;
        Integer numValueOf;
        HashMap<String, String> mobParams;
        User author;
        TeenHotSpot teenHotSpot;
        TeenHotSpot teenHotSpot2;
        Aweme aweme;
        DiggAnimationView diggAnimationView = this.j;
        if (diggAnimationView != null) {
            diggAnimationView.LIZJ();
        }
        LJIILJJIL(1);
        Aweme aweme2 = this.d;
        if (aweme2 != null) {
            aweme2.setUserDigg(1);
        }
        LJIJ(true);
        InterfaceC1309030k3m interfaceC1309030k3m = this.h;
        String str2 = null;
        if (interfaceC1309030k3m != null) {
            lValueOf = Long.valueOf(interfaceC1309030k3m.getCurPosition());
        } else {
            lValueOf = null;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (Intrinsics.areEqual(this.f, "homepage_hot") && (aweme = this.d) != null) {
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            String str3 = aweme.teenBoostId;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            String str5 = aweme.teenForceInsertId;
            if (str5 != null) {
                str4 = str5;
            }
            eventMapBuilderNewBuilder.appendParam("boost_task_id", str3);
            eventMapBuilderNewBuilder.appendParam("insert_task_id", str4);
        }
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        MobParams mobParams2 = this.g;
        if (mobParams2 != null) {
            extraMob = mobParams2.getExtraMob();
        } else {
            extraMob = null;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) extraMob);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.f);
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        Aweme aweme3 = this.d;
        if (aweme3 != null) {
            aid = aweme3.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme4 = this.d;
        if (aweme4 != null) {
            authorUid = aweme4.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme5 = this.d;
        if (aweme5 != null) {
            authorUid2 = aweme5.getAuthorUid();
        } else {
            authorUid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", authorUid2);
        Aweme aweme6 = this.d;
        if (aweme6 != null) {
            requestId = aweme6.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", requestId);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme7 = this.d;
        if (aweme7 != null) {
            requestId2 = aweme7.getRequestId();
        } else {
            requestId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LJFF(requestId2));
        int minorSubscribeStatus = 0;
        if (this.p.i) {
            obj = ProfileManager.VERSION;
        } else {
            obj = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_landscape", obj);
        Aweme aweme8 = this.d;
        if (aweme8 != null && (teenHotSpot2 = aweme8.teenHotSpot) != null) {
            hotId = teenHotSpot2.getHotId();
        } else {
            hotId = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic_id", hotId);
        Aweme aweme9 = this.d;
        if (aweme9 != null && (teenHotSpot = aweme9.teenHotSpot) != null) {
            title = teenHotSpot.getTitle();
        } else {
            title = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic_name", title);
        Aweme aweme10 = this.d;
        if (aweme10 != null && (author = aweme10.getAuthor()) != null) {
            minorSubscribeStatus = author.getMinorSubscribeStatus();
        }
        eventMapBuilderNewBuilder.appendParam("if_follow", String.valueOf(minorSubscribeStatus));
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", ProfileManager.VERSION);
        eventMapBuilderNewBuilder.appendParam("pinch_zoom", TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) this.p.j.getValue()) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("duration", lValueOf);
        Aweme aweme11 = this.d;
        if (aweme11 != null) {
            numValueOf = Integer.valueOf(aweme11.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        Aweme aweme12 = this.d;
        if (aweme12 != null && (mobParams = aweme12.getMobParams()) != null) {
            str2 = mobParams.get("inner_rank");
        }
        eventMapBuilderNewBuilder.appendParam("inner_rank", str2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("like", mapBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TeenDiggWidget$getBaseVideoItemView$1(View view, TeenDiggWidget teenDiggWidget) {
        super(view);
        this.o = view;
        this.p = teenDiggWidget;
    }
}
