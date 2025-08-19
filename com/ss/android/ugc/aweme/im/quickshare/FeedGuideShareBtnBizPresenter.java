package com.ss.android.ugc.aweme.im.quickshare;

import X.AbstractC1856390yIc;
import X.C1025120cfr;
import X.C1653150t0o;
import X.C1849400y7L;
import X.C1849430y7O;
import X.C1856380yIb;
import X.C1D98;
import X.C1D9C;
import X.C1D9D;
import X.C1D9E;
import X.C1D9H;
import X.C1D9I;
import X.C1D9L;
import X.C1GPY;
import X.C21643019gH;
import X.C2248961CtX;
import X.C2268508nw;
import X.C556270Ll0;
import X.C818150VwQ;
import X.C840820Wrt;
import X.C968710bCs;
import X.InterfaceC1659530tB6;
import X.InterfaceC2215908fS;
import Y.AContinuationS692S0100000_48;
import Y.AObserverS272S0100000_44;
import Y.AObserverS274S0100000_48;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.pitaya.api.mutilinstance.HostSetupWatcher;
import com.bytedance.pitaya.api.mutilinstance.LiteHostSetupWatcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnShowResult;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant.BtnUnitType;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.feedguide.FeedImQuickShareBtnShowState;
import com.ss.android.ugc.aweme.im.feedguide.FeedImShareGuidePresenterV2;
import com.ss.android.ugc.aweme.im.quickshare.biz.FeedGuideShareCallback;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMFeedShareGuideBarExperiment;
import com.ss.android.ugc.aweme.im.service.model.LongPressRealShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS270S0300000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class FeedGuideShareBtnBizPresenter extends C818150VwQ implements IFeedBottomBtnPresenter, InterfaceC2215908fS, C1D9I {
    public final IFeedBottomBtnAbility a;
    public final List<C1D9D> b;
    public View c;
    public boolean d;
    public boolean e;
    public AbstractC1856390yIc f;
    public C1D98 g;
    public C1D9C h;
    public final C1D9H i;
    public String j;
    public Map<String, String> k;

    @Override // X.InterfaceC2215908fS, X.C1D9I
    public final VideoItemParams getVideoItemParams() {
        VideoItemParams videoItemParams = this.videoItemParams;
        Intrinsics.checkNotNullExpressionValue(videoItemParams, "videoItemParams");
        return videoItemParams;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final Map<String, String> provideShowTrackParams() {
        return T(null);
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustUnbind() {
        super.mustUnbind();
        EventBusWrapper.unregister(this);
        U(AFLambdaS407S0000000_48.get$arr$(61));
    }

    public final void reset() {
        this.e = false;
        View view = this.c;
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.i);
        }
        View view2 = this.c;
        if (view2 != null) {
            view2.setVisibility(8);
        }
        AbstractC1856390yIc abstractC1856390yIc = this.f;
        if (abstractC1856390yIc != null) {
            abstractC1856390yIc.LJFF();
        }
        this.k = null;
        U(AFLambdaS407S0000000_48.get$arr$(64));
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        String aid;
        super.unBindSafe();
        if (this.j.length() > 0) {
            String str = this.j;
            Aweme aweme = this.videoItemParams.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            C2248961CtX.LIZJ(C1849430y7O.LIZ(str, aid), FeedImQuickShareBtnShowState.UNBIND, -1, null);
        }
        reset();
    }

    @Override // X.InterfaceC2215908fS
    public final void hide() {
        int currentPosition;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        IFeedDataContext iFeedDataContextFeedDataContext;
        View view = this.c;
        if (view != null) {
            C556270Ll0.LIZ(view, new ALambdaS879S0100000_48(this, 202));
            if (this.j.length() > 0) {
                String strLIZ = C1849430y7O.LIZ(this.j, this.videoItemParams.getAweme().getAid());
                FeedImQuickShareBtnShowState feedImQuickShareBtnShowState = FeedImQuickShareBtnShowState.DISMISS;
                VideoItemParams videoItemParams = this.videoItemParams;
                if (videoItemParams != null && (interfaceC1659530tB6 = videoItemParams.mFeedContext) != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
                    currentPosition = iFeedDataContextFeedDataContext.getCurrentPosition();
                } else {
                    currentPosition = -1;
                }
                C2248961CtX.LIZJ(strLIZ, feedImQuickShareBtnShowState, currentPosition, null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter
    public final void N(String btnName) {
        Intrinsics.checkNotNullParameter(btnName, "btnName");
    }

    @Override // X.InterfaceC2215908fS
    public final void LLLZI(C1653150t0o event) {
        Intrinsics.checkNotNullParameter(event, "event");
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).F5.postValue(event);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void U(Function1<? super C1D9D, Unit> function1) {
        Iterator<T> it = this.b.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    @Override // X.InterfaceC2215908fS
    public final void LLLLLZ(Map<String, String> map) {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_method", "click"));
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        this.a.LIZJ(false, BtnUnitType.CUSTOM, T(mapMutableMapOf));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onShareCompleteEvent(LongPressRealShareCompleteEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.getContactList() == null) {
            CollectionsKt__CollectionsKt.arrayListOf(event.getContact());
        }
        String aid2 = event.getAid();
        this.e = true;
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, aid2)) {
            hide();
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.b.observe(fragment, new AObserverS274S0100000_48(this, 22));
        feedItemFragmentVM.m5.observe(fragment, new AObserverS272S0100000_44(this, 30));
        feedItemFragmentVM.n6.observe(fragment, new AObserverS272S0100000_44(this, 31));
        U(new ALambdaS270S0300000_48(this, fragment, feedItemFragmentVM, 9));
        C1D9C c1d9c = this.h;
        if (c1d9c != null) {
            C1GPY.LIZIZ.taskLiveDate().observe(fragment, new AObserverS274S0100000_48(c1d9c, 34));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        super.onBindSafe(qModel);
        if (!this.d) {
            this.d = true;
            this.c = getQuery().find(R.id.l_3_res_0x7f0a5306).viewNullable();
            this.g = new C1D98(this);
            C1D9C c1d9c = null;
            if (this.c != null) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = null;
                }
                c1d9c = (C1D9C) callScope.getCallResult().value;
            }
            this.h = c1d9c;
        }
        C1D9C c1d9c2 = this.h;
        if (c1d9c2 != null) {
            c1d9c2.LIZJ = this.videoItemParams.getAweme().getAid();
            C1GPY c1gpy = C1GPY.LIZIZ;
            if (c1gpy.hasTaskInfo()) {
                if (c1gpy.isShowedInBottom(c1d9c2.LIZJ)) {
                    c1d9c2.LIZLLL();
                } else {
                    c1d9c2.LIZIZ();
                }
            }
        }
        U(new ALambdaS932S0100000_48(this, 182));
        reset();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onShareCompleteEvent(ShareCompleteEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.contactList == null) {
            CollectionsKt__CollectionsKt.arrayListOf(event.contact);
        }
        String str = event.aid;
        this.e = true;
        Aweme aweme = this.videoItemParams.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, str)) {
            hide();
        }
    }

    public final Map<String, String> T(Map<String, String> map) {
        String aid;
        Object obj;
        String str;
        Pair[] pairArr = new Pair[4];
        String eventType = this.videoItemParams.getEventType();
        String str2 = "";
        if (eventType == null) {
            eventType = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", eventType);
        pairArr[1] = TuplesKt.to("author_id", this.videoItemParams.getAweme().getAuthorUid());
        String aid2 = this.videoItemParams.getAweme().getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        pairArr[2] = TuplesKt.to("group_id", aid2);
        pairArr[3] = TuplesKt.to("show_type", "quick_share");
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        if (map != null) {
            mapMutableMapOf.putAll(map);
        }
        C1D9C c1d9c = this.h;
        String str3 = ProfileManager.VERSION;
        if (c1d9c != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!c1d9c.LIZIZ) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_gold_coins_show", obj);
            if (IMFeedShareGuideBarExperiment.LIZJ()) {
                str = "share_to_top1";
            } else if (!IMFeedShareGuideBarExperiment.LIZLLL()) {
                str = "";
            } else {
                str = "share_to_top3";
            }
            if (!TextUtils.isEmpty(str)) {
                linkedHashMap.put("button_style", str);
            }
            mapMutableMapOf.putAll(linkedHashMap);
        }
        AbstractC1856390yIc abstractC1856390yIc = this.f;
        if (abstractC1856390yIc != null) {
            mapMutableMapOf.putAll(abstractC1856390yIc.LIZIZ());
        }
        C1D98 c1d98 = this.g;
        if (c1d98 != null) {
            Pair[] pairArr2 = new Pair[1];
            String aid3 = null;
            if (c1d98.LJ) {
                str3 = "2";
            } else {
                String str4 = c1d98.LIZJ;
                Aweme aweme = c1d98.LIZ().getAweme();
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (!Intrinsics.areEqual(str4, aid)) {
                    str3 = "0";
                }
            }
            pairArr2[0] = TuplesKt.to("is_pitaya_pull", str3);
            Map<? extends String, ? extends String> mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(pairArr2);
            String str5 = c1d98.LIZJ;
            Aweme aweme2 = c1d98.LIZ().getAweme();
            if (aweme2 != null) {
                aid3 = aweme2.getAid();
            }
            if (Intrinsics.areEqual(str5, aid3) && IMExtensionsKt.isNonNullOrEmpty(c1d98.LIZLLL)) {
                String str6 = c1d98.LIZLLL;
                if (str6 != null) {
                    str2 = str6;
                }
                mapMutableMapOf2.put("pitaya_trace_id", str2);
            }
            mapMutableMapOf.putAll(mapMutableMapOf2);
        }
        Map<String, String> map2 = this.k;
        if (map2 != null) {
            mapMutableMapOf.putAll(map2);
        }
        return mapMutableMapOf;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01e1 A[PHI: r2
      0x01e1: PHI (r2v4 java.lang.String) = (r2v13 java.lang.String), (r2v11 java.lang.String) binds: [B:71:0x01dd, B:30:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01e4  */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.Map] */
    @Override // X.InterfaceC2215908fS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void g(com.ss.android.ugc.aweme.im.feedguide.FastShareTarget r32) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.quickshare.FeedGuideShareBtnBizPresenter.g(com.ss.android.ugc.aweme.im.feedguide.FastShareTarget):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1D9H] */
    public FeedGuideShareBtnBizPresenter(IFeedBottomBtnAbility ability, List<? extends C1D9D> logicComponents) {
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(logicComponents, "logicComponents");
        this.a = ability;
        this.b = logicComponents;
        this.i = new Runnable() { // from class: X.1D9H
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.hide();
            }
        };
        this.j = "";
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0185  */
    @Override // X.C1D9I
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILJJIL(java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.quickshare.FeedGuideShareBtnBizPresenter.LJIILJJIL(java.lang.String, boolean):boolean");
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) throws JSONException {
        C1D98 c1d98;
        String aid;
        PTYTaskData pTYTaskData;
        Double dValueOf;
        String aid2;
        Aweme aweme;
        Aweme aweme2;
        IFeedDataContext iFeedDataContextFeedDataContext;
        int currentPosition;
        super.mustBind(qModel, qUIManager);
        Aweme aweme3 = null;
        aid = null;
        String aid3 = null;
        if (qModel instanceof VideoItemParams) {
            InterfaceC1659530tB6 interfaceC1659530tB6 = ((VideoItemParams) qModel).mFeedContext;
            if (interfaceC1659530tB6 != null) {
                iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext();
            } else {
                iFeedDataContextFeedDataContext = null;
            }
            if (iFeedDataContextFeedDataContext != null) {
                currentPosition = iFeedDataContextFeedDataContext.getCurrentPosition();
            } else {
                currentPosition = -1;
            }
            C2248961CtX.LIZIZ(currentPosition);
        }
        EventBusWrapper.register(this);
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        U(new ALambdaS520S0200000_48(this, booleanRef, 49));
        if (booleanRef.element && (c1d98 = this.g) != null) {
            VideoItemParams videoItemParamsLIZ = c1d98.LIZ();
            if (videoItemParamsLIZ != null && (aweme2 = videoItemParamsLIZ.getAweme()) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            if (C968710bCs.LIZIZ() && aid != null) {
                boolean zAreEqual = Intrinsics.areEqual(c1d98.LIZIZ, aid);
                c1d98.LIZIZ = aid;
                if (zAreEqual) {
                    IMLog iMLog = IMLog.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("last aid is ");
                    VideoItemParams videoItemParamsLIZ2 = c1d98.LIZ();
                    if (videoItemParamsLIZ2 != null && (aweme = videoItemParamsLIZ2.getAweme()) != null) {
                        aid3 = aweme.getAid();
                    }
                    sb.append(aid3);
                    sb.append(", do not run pitaya task");
                    C21643019gH.LIZIZ(iMLog, StringBuilderCache.release(sb));
                    return;
                }
            }
            c1d98.LIZJ = "";
            c1d98.LIZLLL = "";
            Aweme aweme4 = c1d98.LIZ().getAweme();
            Aweme aweme5 = c1d98.LIZ().getAweme();
            if (aweme5 != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    String eventType = c1d98.LIZ().getEventType();
                    if (eventType == null) {
                        eventType = "";
                    }
                    jSONObject.put("feed_scene", eventType);
                    Aweme aweme6 = c1d98.LIZ().getAweme();
                    if (aweme6 != null && aweme6.lowActiveRecommendShareScoreRate >= 1.0E-8d) {
                        Aweme aweme7 = c1d98.LIZ().getAweme();
                        if (aweme7 != null) {
                            dValueOf = Double.valueOf(aweme7.lowActiveRecommendShareScoreRate);
                        } else {
                            dValueOf = null;
                        }
                        jSONObject.put("share_rate", dValueOf);
                    }
                    jSONObject.put("freq_hours", C1D98.LJFF);
                    jSONObject.put("show_count", C1D98.LJI);
                    jSONObject.put("guide_btn_type", aweme5.getGuideBtnType());
                    C1849400y7L c1849400y7L = FeedImShareGuidePresenterV2.Companion;
                    VideoItemParams videoItemParamsLIZ3 = c1d98.LIZ();
                    c1849400y7L.getClass();
                    jSONObject.put("share_btn_recall_type", C1849400y7L.LIZ(videoItemParamsLIZ3));
                    jSONObject.put("share_rec_extra", aweme5.shareRecExtra);
                    pTYTaskData = new PTYTaskData(jSONObject);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.qui12.biz.fee208", "gptytad", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else {
                pTYTaskData = null;
            }
            IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(C840820Wrt.LIZIZ()));
            IMLog iMLog2 = IMLog.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pre run task, aweme id is ");
            if (aweme4 != null) {
                aid2 = aweme4.getAid();
            } else {
                aid2 = null;
            }
            sb2.append(aid2);
            C21643019gH.LIZIZ(iMLog2, StringBuilderCache.release(sb2));
            if (!LiteHostSetupWatcher.INSTANCE.isLiteHostSetup() && !HostSetupWatcher.INSTANCE.isHostSetup()) {
                c1d98.LIZJ = "";
                c1d98.LIZLLL = "";
                c1d98.LJ = true;
                IMLog.LIZJ("preRunTask error, core is not ready");
                return;
            }
            c1d98.LJ = false;
            PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(false, null, -1.0f);
            VideoItemParams videoItemParamsLIZ4 = c1d98.LIZ();
            if (videoItemParamsLIZ4 != null) {
                aweme3 = videoItemParamsLIZ4.getAweme();
            }
            core.runTask("feed_share_to_im", pTYTaskData, pTYTaskConfig, new FeedGuideShareCallback(c1d98, aweme3));
        }
    }

    @Override // X.C1D9I
    public final void LJLJL(final List data, final boolean z, final String caller, final String source, Map map, final Function0 function0) {
        AbstractC1856390yIc c2268508nw;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(caller, "caller");
        Intrinsics.checkNotNullParameter(source, "source");
        if (data.isEmpty()) {
            return;
        }
        View view = this.c;
        if (view != null && this.f == null) {
            C1D9L c1d9l = C1D9E.LIZ;
            Intrinsics.checkNotNull(view);
            c1d9l.getClass();
            if (IMFeedShareGuideBarExperiment.LIZJ()) {
                c2268508nw = new C1856380yIb(view, this);
            } else {
                c2268508nw = new C2268508nw(view, this);
            }
            c2268508nw.initView();
            this.f = c2268508nw;
        }
        this.k = map;
        this.a.showBtn(new Function1<BtnShowResult, Unit>() { // from class: com.ss.android.ugc.aweme.im.quickshare.FeedGuideShareBtnBizPresenter$show$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(BtnShowResult btnShowResult) {
                int currentPosition;
                InterfaceC1659530tB6 interfaceC1659530tB6;
                IFeedDataContext iFeedDataContextFeedDataContext;
                int dp;
                BtnShowResult it = btnShowResult;
                Intrinsics.checkNotNullParameter(it, "it");
                IMModuleTag iMModuleTag = IMModuleTag.QUICK_SHARE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FeedGuideShareBtnBizPresenter , ");
                sb.append(caller);
                sb.append(',');
                sb.append(it.message());
                sb.append(' ');
                sb.append(source);
                sb.append(' ');
                sb.append(this.videoItemParams.getAweme().getAid());
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                if (it == BtnShowResult.SUCCESS) {
                    FeedGuideShareBtnBizPresenter feedGuideShareBtnBizPresenter = this;
                    feedGuideShareBtnBizPresenter.j = caller;
                    AbstractC1856390yIc abstractC1856390yIc = feedGuideShareBtnBizPresenter.f;
                    if (abstractC1856390yIc != null) {
                        List<FastShareTarget> list = data;
                        VideoItemParams videoItemParams = feedGuideShareBtnBizPresenter.videoItemParams;
                        Intrinsics.checkNotNullExpressionValue(videoItemParams, "access$getVideoItemParams$p$s836227696(...)");
                        abstractC1856390yIc.LIZJ(videoItemParams, list);
                    }
                    View view2 = this.c;
                    if (view2 != null) {
                        view2.setVisibility(0);
                    }
                    View view3 = this.c;
                    if (view3 != null && z) {
                        Intrinsics.checkNotNull(view3);
                        AbstractC1856390yIc abstractC1856390yIc2 = this.f;
                        if (abstractC1856390yIc2 != null) {
                            dp = abstractC1856390yIc2.LJI;
                        } else {
                            dp = ECDensityUtil.INSTANCE.getDp(36);
                        }
                        C556270Ll0.LIZIZ(dp + ECDensityUtil.INSTANCE.getDp(12), view3);
                    }
                    C1D9C c1d9c = this.h;
                    if (c1d9c != null) {
                        if (c1d9c.LIZ) {
                            c1d9c.LIZLLL();
                        }
                        Task.delay(200L).continueWith(new AContinuationS692S0100000_48(c1d9c, 9), Task.UI_THREAD_EXECUTOR);
                    }
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    String strLIZ = C1849430y7O.LIZ(caller, this.videoItemParams.getAweme().getAid());
                    FeedImQuickShareBtnShowState feedImQuickShareBtnShowState = FeedImQuickShareBtnShowState.SHOWN;
                    VideoItemParams videoItemParams2 = this.videoItemParams;
                    if (videoItemParams2 != null && (interfaceC1659530tB6 = videoItemParams2.mFeedContext) != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
                        currentPosition = iFeedDataContextFeedDataContext.getCurrentPosition();
                    } else {
                        currentPosition = -1;
                    }
                    C2248961CtX.LIZJ(strLIZ, feedImQuickShareBtnShowState, currentPosition, null);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
