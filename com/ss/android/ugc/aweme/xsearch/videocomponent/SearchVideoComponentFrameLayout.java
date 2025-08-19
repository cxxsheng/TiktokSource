package com.ss.android.ugc.aweme.xsearch.videocomponent;

import X.AbstractC863730Xnk;
import X.C09CR;
import X.C0XNL;
import X.C0Y4G;
import X.C0YD0;
import X.C0YSS;
import X.C0YYD;
import X.C0ZHL;
import X.C1181130gjU;
import X.C1220080hkJ;
import X.C20224513y4;
import X.C2291071EfG;
import X.C861140XjZ;
import X.C861490Xk8;
import X.C861570XkG;
import X.C863580XnV;
import X.C863600XnX;
import X.C864720XpL;
import X.C865820Xr7;
import X.C865830Xr8;
import X.C866200Xrj;
import X.C866750Xsc;
import X.C872130Y3c;
import X.C872200Y3j;
import X.C872240Y3n;
import X.C876030YIc;
import X.C897930Z4i;
import X.InterfaceC862100Xl7;
import X.InterfaceC863380XnB;
import X.InterfaceC872210Y3k;
import X.InterfaceC872300Y3t;
import Y.AObjectS157S0100000_19;
import Y.AObjectS159S0100000_21;
import Y.AObjectS77S0200000_21;
import Y.AObserverS251S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.CardLifeCycle;
import com.ss.android.ugc.aweme.base.module.player.SearchVideoPlayer;
import com.ss.android.ugc.aweme.base.module.player.newplayer.SPlayerModule;
import com.ss.android.ugc.aweme.base.module.player.newplayer.mask.SMaskTopLeftModule;
import com.ss.android.ugc.aweme.base.module.player.newplayer.module.SBottomBarModule;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.settings.SearchLynxVideoBtmEnableSettings;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.android.ugc.playerkit.videoview.KeepSurfaceTextureView;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS494S0200000_21;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public final class SearchVideoComponentFrameLayout extends FrameLayout {
    public final QUIManager a;
    public C872130Y3c b;
    public String c;
    public C0Y4G d;
    public int e;
    public C0YSS f;
    public C865830Xr8 g;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> h;
    public String i;
    public ItemMobParam j;
    public HashMap<String, Object> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Boolean f13739m;
    public SearchCardParams n;
    public Function1<? super SearchCardParams, Unit> o;

    public final void setBtmInfo(SearchBtmInfo btmInfo) {
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
    }

    public final void setCacheKey(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
    }

    public final void setLynxBaseUI(LynxBaseUI lynxBaseUI) {
    }

    public final void setMuted(boolean z) {
    }

    public final void setPlaybackRate(float f) {
    }

    public final void setProgressBar(boolean z) {
    }

    public final void setRepeat(boolean z) {
    }

    public final void setWatchedMonitor(boolean z) {
    }

    public final Function2<String, Map<String, ? extends Object>, Unit> getEventChangeListener() {
        return this.h;
    }

    public final ItemMobParam getItemMobParam() {
        return this.j;
    }

    public final HashMap<String, Object> getMLogExtra() {
        return this.k;
    }

    public final SearchCardParams getParams() {
        return this.n;
    }

    public final String getPoster() {
        return this.i;
    }

    public final JSONObject getCustomInfo() {
        return C2291071EfG.LIZIZ("search-video", new ALambdaS905S0100000_21(this, 263));
    }

    public final String getLogMsgIdentifier() {
        Aweme aweme;
        SearchCardParams searchCardParams = this.n;
        if (searchCardParams != null) {
            aweme = searchCardParams.f8617m;
        } else {
            aweme = null;
        }
        String strLIZ = C0YYD.LIZ(aweme);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(hashCode());
        sb.append(" sessionId:");
        sb.append(this.e);
        sb.append(' ');
        sb.append(strLIZ);
        return StringBuilderCache.release(sb);
    }

    public final Boolean getShowRecall() {
        Boolean boolValueOf;
        C866200Xrj c866200Xrj = (C866200Xrj) C09CR.LIZ(this.a, C866200Xrj.class);
        Integer numValueOf = null;
        if (c866200Xrj != null) {
            boolValueOf = Boolean.valueOf(c866200Xrj.b);
        } else {
            boolValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[showRecall] return:");
        sb.append(boolValueOf);
        sb.append(" sPlayerVM:");
        if (c866200Xrj != null) {
            numValueOf = Integer.valueOf(c866200Xrj.hashCode());
        }
        sb.append(numValueOf);
        C1181130gjU.LIZJ("SearchVideoComponentFl", StringBuilderCache.release(sb));
        return boolValueOf;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        QArchLiveData<CardLifeCycle.CARD_LIFE_STATE> qArchLiveData;
        super.onDetachedFromWindow();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onDetachedFromWindow] ");
        sb.append(getLogMsgIdentifier());
        C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb));
        CardLifeCycle cardLifeCycle = (CardLifeCycle) C09CR.LIZ(this.a, CardLifeCycle.class);
        if (cardLifeCycle != null && (qArchLiveData = cardLifeCycle.a) != null) {
            qArchLiveData.setValue(CardLifeCycle.CARD_LIFE_STATE.CARD_DETACH);
        }
    }

    public final void LJFF() {
        InterfaceC862100Xl7 interfaceC862100Xl7;
        InterfaceC872300Y3t interfaceC872300Y3tLJIJI;
        InterfaceC862100Xl7 interfaceC862100Xl72;
        Fragment fragment;
        SearchCardParams searchCardParams = this.n;
        FragmentActivity activity = null;
        if (searchCardParams != null && (interfaceC862100Xl72 = searchCardParams.a) != null && (fragment = interfaceC862100Xl72.fragment()) != null) {
            activity = fragment.getActivity();
        }
        if (activity == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[sharePlayerToVideoDetail] Failed! activity==null ");
            sb.append(getLogMsgIdentifier());
            C1181130gjU.LJ("SearchVideoComponentFl", StringBuilderCache.release(sb));
            return;
        }
        SearchCardParams searchCardParams2 = this.n;
        if (searchCardParams2 != null && (interfaceC862100Xl7 = searchCardParams2.a) != null && (interfaceC872300Y3tLJIJI = interfaceC862100Xl7.LJIJI()) != null) {
            KeepSurfaceTextureView keepSurfaceTextureView = (KeepSurfaceTextureView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.rootView(), R.id._0ff_res_0x7f0aac3f);
            if (keepSurfaceTextureView == null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[sharePlayerToVideoDetail] Failed! videoView==null ");
                sb2.append(getLogMsgIdentifier());
                C1181130gjU.LJ("SearchVideoComponentFl", StringBuilderCache.release(sb2));
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[sharePlayerToVideoDetail] OK context:");
            sb3.append(activity.getClass().getSimpleName());
            sb3.append('@');
            sb3.append(activity.hashCode());
            sb3.append(' ');
            sb3.append(getLogMsgIdentifier());
            C1181130gjU.LIZJ("SearchVideoComponentFl", StringBuilderCache.release(sb3));
            C872240Y3n.LIZ(activity).al1(this.a, activity, interfaceC872300Y3tLJIJI, keepSurfaceTextureView);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("[sharePlayerToVideoDetail] Failed! statusProvider==null ");
        sb4.append(getLogMsgIdentifier());
        C1181130gjU.LJ("SearchVideoComponentFl", StringBuilderCache.release(sb4));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a9  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onAttachedToWindow() {
        /*
            r6 = this;
            super.onAttachedToWindow()
            com.ss.android.ugc.aweme.base.SearchCardParams r2 = r6.n
            java.lang.String r0 = "onAttachedToWindow"
            r6.setupView(r0)
            java.lang.Boolean r1 = r6.f13739m
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r5 = 0
            if (r0 == 0) goto Laf
            r6.f13739m = r5
            if (r2 == 0) goto Lab
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "bind params:"
            r1.append(r0)
            int r0 = r2.hashCode()
            r1.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r1 = r6.a
            java.lang.Class<com.ss.android.ugc.aweme.base.module.player.newplayer.SPlayerModule> r0 = com.ss.android.ugc.aweme.base.module.player.newplayer.SPlayerModule.class
            r1.bind(r0, r2)
        L34:
            r3 = r5
        L35:
            X.0YSS r0 = X.C1220080hkJ.LIZ(r6)
            r6.f = r0
            if (r0 == 0) goto La9
            X.0Y3t r0 = r0.LIZIZ
            if (r0 == 0) goto La9
            androidx.fragment.app.Fragment r2 = r0.getContainerFragment()
        L45:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[onAttachedToWindow] "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " autoPlayBean:"
            r1.append(r0)
            X.0YSS r0 = r6.f
            if (r0 == 0) goto La7
            int r0 = r0.hashCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
        L62:
            r1.append(r0)
            java.lang.String r0 = " fg:"
            r1.append(r0)
            if (r2 == 0) goto L74
            int r0 = r2.hashCode()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L74:
            r1.append(r5)
            r0 = 32
            r1.append(r0)
            java.lang.String r0 = r6.getLogMsgIdentifier()
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            r1.<init>(r3)
            java.lang.String r0 = "SearchVideoComponentFl"
            X.C1181130gjU.LIZIZ(r0, r2, r1)
            com.ss.android.ugc.aweme.kiwi.ui.QUIManager r1 = r6.a
            java.lang.Class<com.ss.android.ugc.aweme.base.card.CardLifeCycle> r0 = com.ss.android.ugc.aweme.base.card.CardLifeCycle.class
            com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel r0 = X.C09CR.LIZ(r1, r0)
            com.ss.android.ugc.aweme.base.card.CardLifeCycle r0 = (com.ss.android.ugc.aweme.base.card.CardLifeCycle) r0
            if (r0 == 0) goto La6
            com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData<com.ss.android.ugc.aweme.base.card.CardLifeCycle$CARD_LIFE_STATE> r1 = r0.a
            if (r1 == 0) goto La6
            com.ss.android.ugc.aweme.base.card.CardLifeCycle$CARD_LIFE_STATE r0 = com.ss.android.ugc.aweme.base.card.CardLifeCycle.CARD_LIFE_STATE.CARD_ATTACH
            r1.setValue(r0)
        La6:
            return
        La7:
            r0 = r5
            goto L62
        La9:
            r2 = r5
            goto L45
        Lab:
            java.lang.String r4 = "paramsBeforeSetup is null!!!"
            r3 = r4
            goto L35
        Laf:
            java.lang.String r4 = "no bind"
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.videocomponent.SearchVideoComponentFrameLayout.onAttachedToWindow():void");
    }

    public final void setEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.h = function2;
    }

    public final void setItemMobParam(ItemMobParam itemMobParam) {
        this.j = itemMobParam;
    }

    public final void setMLogExtra(HashMap<String, Object> map) {
        this.k = map;
    }

    public final void setParams(SearchCardParams searchCardParams) {
        this.n = searchCardParams;
    }

    public final void setPoster(String str) {
        this.i = str;
    }

    public static final void setSessionId$rebindAweme(SearchVideoComponentFrameLayout searchVideoComponentFrameLayout) {
        C0Y4G c0y4g = searchVideoComponentFrameLayout.d;
        if (c0y4g != null) {
            searchVideoComponentFrameLayout.setAwemeIndex(c0y4g);
        }
    }

    public static final InterfaceC872210Y3k LJ(ViewParent viewParent) {
        if (viewParent == null) {
            return null;
        }
        if (viewParent instanceof InterfaceC872210Y3k) {
            return (InterfaceC872210Y3k) viewParent;
        }
        ViewParent parent = viewParent.getParent();
        if (parent == null) {
            return null;
        }
        return LJ(parent);
    }

    public final void setAutoPlay(boolean z) {
        C861490Xk8 c861490Xk8;
        C872130Y3c c872130Y3c = this.b;
        if (c872130Y3c != null && (c861490Xk8 = (C861490Xk8) c872130Y3c.LJFF.getValue()) != null) {
            c861490Xk8.a = z;
        }
    }

    public final void setGuide(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setGuide] no-op  ");
        sb.append(getLogMsgIdentifier());
        C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb));
    }

    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        if (this.b != null && !Intrinsics.areEqual(objectFit, "fill")) {
            Intrinsics.areEqual(objectFit, "");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchVideoComponentFrameLayout(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new QUIManager();
        this.c = "";
        this.e = -1;
        ItemMobParam.LJLIL.getClass();
        this.j = new ItemMobParam();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.videocomponent.SearchVideoComponentFrameLayout", "com_ss_android_ugc_aweme_xsearch_videocomponent_SearchVideoComponentFrameLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setSessionId(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setSessionId] String sessionId:");
        sb.append(sessionId);
        sb.append(' ');
        sb.append(getLogMsgIdentifier());
        C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb));
    }

    private final void setPendingRun4bindAweme(Function1<? super SearchCardParams, Unit> function1) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[pendingRun4bindAweme][set] value:");
        Integer numValueOf2 = null;
        if (function1 != null) {
            numValueOf = Integer.valueOf(function1.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" field:");
        Function1<? super SearchCardParams, Unit> function12 = this.o;
        if (function12 != null) {
            numValueOf2 = Integer.valueOf(function12.hashCode());
        }
        sb.append(numValueOf2);
        sb.append(' ');
        sb.append(getLogMsgIdentifier());
        C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb));
        this.o = function1;
    }

    public final void LIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        try {
            setPendingRun4bindAweme(null);
            setupView("bind");
            SearchCardParams searchCardParams = this.n;
            if (searchCardParams != null) {
                LIZIZ(this, searchCardParams, aweme, this.g);
            } else {
                setPendingRun4bindAweme(new ALambdaS494S0200000_21(this, aweme, 71));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.videocomponent.SearchVideoComponentFrameLayout", "bi", "java/lang/Exception", ProfileManager.VERSION);
            C1181130gjU.LIZIZ("SearchVideoComponentFl", "bind: e:" + e.getMessage() + ' ' + getLogMsgIdentifier(), e);
        }
    }

    public final void setAweme(String aweme) {
        Aweme aweme2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAweme:");
        sb.append(Integer.valueOf(aweme.hashCode()));
        sb.append(' ');
        sb.append(getLogMsgIdentifier());
        C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb));
        if (aweme.length() != 0 && (aweme2 = (Aweme) GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), aweme, new TypeToken<Aweme>() { // from class: X.0Y3h
        }.getType())) != null) {
            LIZ(aweme2);
        }
    }

    public final void setAwemeIndex(C0Y4G awemeIndex) {
        DynamicPatch dynamicPatch;
        List<Aweme> awemeList;
        Aweme aweme;
        FragmentActivity fragmentActivity;
        C866750Xsc c866750XscLIZ;
        SearchVideoPlayer searchVideoPlayerZk1;
        p pVar;
        Intrinsics.checkNotNullParameter(awemeIndex, "awemeIndex");
        this.d = awemeIndex;
        int i = this.e;
        if (i == -1) {
            return;
        }
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        Integer numValueOf = null;
        str = null;
        str = null;
        str = null;
        str = null;
        str = null;
        String str = null;
        if (c0yd0LIZIZ != null && (dynamicPatch = c0yd0LIZIZ.LIZ) != null && (awemeList = dynamicPatch.getAwemeList()) != null && (aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(awemeList, awemeIndex.LIZIZ)) != null) {
            LIZ(aweme);
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null && (currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (c866750XscLIZ = C872240Y3n.LIZ(fragmentActivity)) != null && (searchVideoPlayerZk1 = c866750XscLIZ.Zk1(this.a)) != null && (pVar = searchVideoPlayerZk1.LJIIIZ) != null) {
                str = pVar.LJII;
            }
            c0yd0LIZIZ.LIZJ = str;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setAwemeIndex]  aweme:null awemeIndex:");
        sb.append(awemeIndex);
        sb.append(" lynxSessionId=");
        sb.append(this.e);
        sb.append(" searchLynxData=");
        if (c0yd0LIZIZ != null) {
            numValueOf = Integer.valueOf(c0yd0LIZIZ.hashCode());
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(getLogMsgIdentifier());
        C1181130gjU.LIZJ("SearchVideoComponentFl", StringBuilderCache.release(sb));
    }

    public final void setComponentData(C865830Xr8 newConfig) {
        C863580XnV c863580XnV;
        C863580XnV c863580XnV2;
        C863580XnV c863580XnV3;
        C865820Xr7 c865820Xr7;
        C863580XnV c863580XnV4;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C865830Xr8 c865830Xr8 = this.g;
        String str = null;
        ArrayList arrayList = null;
        str = null;
        if (c865830Xr8 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[getModuleNeedUpdate] first time bind, don't check diff ");
            sb.append(getLogMsgIdentifier());
            C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb));
        } else {
            ArrayList arrayList2 = new ArrayList();
            C863580XnV c863580XnV5 = c865830Xr8.LIZ;
            if (c863580XnV5 != null && c863580XnV5.LIZ != null && ((c863580XnV4 = newConfig.LIZ) == null || c863580XnV4.LIZ == null)) {
                C20224513y4.LIZ(SBottomBarModule.class, arrayList2);
            }
            C863580XnV c863580XnV6 = c865830Xr8.LIZ;
            if ((c863580XnV6 == null || c863580XnV6.LIZ == null) && (c863580XnV = newConfig.LIZ) != null && c863580XnV.LIZ != null) {
                C20224513y4.LIZ(SBottomBarModule.class, arrayList2);
            }
            C863580XnV c863580XnV7 = newConfig.LIZ;
            if (c863580XnV7 != null && (c865820Xr7 = c863580XnV7.LIZ) != null) {
                str = c865820Xr7.LIZ;
            }
            if (TextUtils.equals(str, "normal_bar")) {
                C20224513y4.LIZ(SBottomBarModule.class, arrayList2);
            }
            C863580XnV c863580XnV8 = c865830Xr8.LIZ;
            if (c863580XnV8 != null && c863580XnV8.LIZIZ != null && ((c863580XnV3 = newConfig.LIZ) == null || c863580XnV3.LIZIZ == null)) {
                C20224513y4.LIZ(SMaskTopLeftModule.class, arrayList2);
            }
            C863580XnV c863580XnV9 = c865830Xr8.LIZ;
            if ((c863580XnV9 == null || c863580XnV9.LIZIZ == null) && (c863580XnV2 = newConfig.LIZ) != null && c863580XnV2.LIZIZ != null) {
                C20224513y4.LIZ(SMaskTopLeftModule.class, arrayList2);
            }
            arrayList = arrayList2;
        }
        this.g = newConfig;
        SearchCardParams searchCardParams = this.n;
        if (searchCardParams != null) {
            searchCardParams.b = newConfig;
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                this.a.bind((Class) it.next(), this.n);
            }
        }
    }

    public final void setLogExtra(HashMap<String, Object> logExtra) {
        final String str;
        Map<String, ? extends Object> map;
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.k = logExtra;
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
            if (entry.getValue() != null) {
                if (entry.getValue() instanceof JavaOnlyMap) {
                    map2.put(entry.getKey(), GsonProtectorUtils.toJson(GsonHolder.LIZIZ().getGson(), entry.getValue()));
                } else {
                    map2.put(entry.getKey(), String.valueOf(entry.getValue()));
                    if (Intrinsics.areEqual("enter_from", entry.getKey())) {
                        ItemMobParam itemMobParam = this.j;
                        if (itemMobParam != null) {
                            String str2 = (String) map2.get("enter_from");
                            if (str2 == null) {
                                str2 = "";
                            }
                            itemMobParam.LJII = str2;
                        }
                        map2.remove("enter_from");
                    }
                }
            }
        }
        if (SearchLynxVideoBtmEnableSettings.isOpen() && map2.keySet().contains("btm") && (str = (String) map2.get("btm")) != null) {
            ItemMobParam itemMobParam2 = this.j;
            if (itemMobParam2 != null) {
                itemMobParam2.LJJLJLI = str;
            }
            map2.remove("btm");
            ItemMobParam itemMobParam3 = this.j;
            if (itemMobParam3 == null || (map = itemMobParam3.LJJLJ) == null || map.isEmpty()) {
                if (ViewCompat.isAttachedToWindow(this)) {
                    ItemMobParam itemMobParam4 = getItemMobParam();
                    if (itemMobParam4 != null) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via((View) this);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        itemMobParam4.LJJLJ = btmSDK.createReportParams(str, pageFinderVia);
                    }
                } else {
                    addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y3d
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view) {
                            this.removeOnAttachStateChangeListener(this);
                            ItemMobParam itemMobParam5 = this.getItemMobParam();
                            if (itemMobParam5 != null) {
                                BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                                String str3 = str;
                                PageFinder pageFinderVia2 = PageFinder.via((View) this);
                                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                                itemMobParam5.LJJLJ = btmSDK2.createReportParams(str3, pageFinderVia2);
                            }
                        }
                    });
                }
            }
        }
        ItemMobParam itemMobParam5 = this.j;
        if (itemMobParam5 != null) {
            itemMobParam5.LJJIIJZLJL = map2;
        }
        LIZLLL(this.j, map2);
        SearchCardParams searchCardParams = this.n;
        if (searchCardParams != null) {
            searchCardParams.LJII(this.j);
        }
    }

    public final void setSessionId(int i) {
        ItemMobParam itemMobParam;
        String str;
        Map<String, ? extends Object> map;
        ItemMobParam itemMobParam2;
        ItemMobParam itemMobParam3;
        final String str2;
        Map<String, ? extends Object> map2;
        String str3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setSessionId] sessionId:");
        sb.append(i);
        sb.append(' ');
        sb.append(getLogMsgIdentifier());
        C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb));
        this.e = i;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJ = new WeakReference<>(this);
        }
        Map<String, String> map3 = null;
        if (c0yd0LIZIZ != null) {
            itemMobParam = c0yd0LIZIZ.LIZLLL;
        } else {
            itemMobParam = null;
        }
        ItemMobParam itemMobParam4 = this.j;
        if (itemMobParam4 != null) {
            map3 = itemMobParam4.LJJIIJZLJL;
            str = itemMobParam4.LJJLJLI;
            map = itemMobParam4.LJJLJ;
        } else {
            str = null;
            map = null;
        }
        if (itemMobParam != null) {
            if (map3 != null) {
                itemMobParam.LJJIIJZLJL = map3;
                LIZLLL(itemMobParam, map3);
            }
            if (str != null) {
                itemMobParam.LJJLJLI = str;
            }
            if (map != null) {
                itemMobParam.LJJLJ = map;
            }
            ItemMobParam itemMobParam5 = this.j;
            if (itemMobParam5 != null && (str3 = itemMobParam5.LJII) != null) {
                itemMobParam.LJII = str3;
            }
            this.j = itemMobParam;
            SearchCardParams searchCardParams = this.n;
            if (searchCardParams != null) {
                searchCardParams.LJII(itemMobParam);
            }
            if (SearchLynxVideoBtmEnableSettings.isOpen() && (((itemMobParam2 = this.j) == null || (map2 = itemMobParam2.LJJLJ) == null || map2.isEmpty()) && (itemMobParam3 = this.j) != null && (str2 = itemMobParam3.LJJLJLI) != null)) {
                if (ViewCompat.isAttachedToWindow(this)) {
                    ItemMobParam itemMobParam6 = getItemMobParam();
                    if (itemMobParam6 != null) {
                        BtmSDK btmSDK = BtmSDK.INSTANCE;
                        PageFinder pageFinderVia = PageFinder.via((View) this);
                        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                        itemMobParam6.LJJLJ = btmSDK.createReportParams(str2, pageFinderVia);
                    }
                } else {
                    addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.0Y3e
                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewDetachedFromWindow(View view) {
                        }

                        @Override // android.view.View.OnAttachStateChangeListener
                        public final void onViewAttachedToWindow(View view) {
                            this.removeOnAttachStateChangeListener(this);
                            ItemMobParam itemMobParam7 = this.getItemMobParam();
                            if (itemMobParam7 != null) {
                                BtmSDK btmSDK2 = BtmSDK.INSTANCE;
                                String str4 = str2;
                                PageFinder pageFinderVia2 = PageFinder.via((View) this);
                                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                                itemMobParam7.LJJLJ = btmSDK2.createReportParams(str4, pageFinderVia2);
                            }
                        }
                    });
                }
            }
        }
        setSessionId$rebindAweme(this);
    }

    public final void setupView(String source) {
        Integer numValueOf;
        C0ZHL moduleContext;
        Fragment containerFragment;
        Fragment fragment;
        Fragment fragment2;
        Integer numValueOf2;
        Integer numValueOf3;
        Integer numValueOf4;
        Integer numValueOf5;
        Integer numValueOf6;
        Integer numValueOf7;
        SearchVideoPlayer searchVideoPlayerZk1;
        p pVar;
        QLiveData<C861570XkG> qLiveData;
        InterfaceC872300Y3t interfaceC872300Y3t;
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[setupView] ");
        sb.append(source);
        sb.append(" params:");
        SearchCardParams searchCardParams = this.n;
        String str = null;
        if (searchCardParams != null) {
            numValueOf = Integer.valueOf(searchCardParams.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(getLogMsgIdentifier());
        C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb));
        if (this.n != null) {
            return;
        }
        InterfaceC872210Y3k interfaceC872210Y3kLJ = LJ(getParent());
        if (interfaceC872210Y3kLJ != null) {
            moduleContext = interfaceC872210Y3kLJ.getModuleContext();
        } else {
            moduleContext = null;
        }
        final C0YSS c0yssLIZ = C1220080hkJ.LIZ(this);
        if (c0yssLIZ != null && (interfaceC872300Y3t = c0yssLIZ.LIZIZ) != null) {
            containerFragment = interfaceC872300Y3t.getContainerFragment();
        } else {
            containerFragment = null;
        }
        if (moduleContext != null) {
            fragment = moduleContext.LIZIZ;
        } else {
            fragment = null;
        }
        if (containerFragment == null) {
            fragment2 = fragment;
        } else {
            fragment2 = containerFragment;
        }
        Triple triple = new Triple(containerFragment, fragment, fragment2);
        Fragment fragment3 = (Fragment) triple.getFirst();
        Fragment fragment4 = (Fragment) triple.getSecond();
        final Fragment fragment5 = (Fragment) triple.getThird();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[setupView] ");
        sb2.append(source);
        sb2.append(" ctx:");
        if (interfaceC872210Y3kLJ != null) {
            numValueOf2 = Integer.valueOf(interfaceC872210Y3kLJ.hashCode());
        } else {
            numValueOf2 = null;
        }
        sb2.append(numValueOf2);
        sb2.append(" moduleContext:");
        if (moduleContext != null) {
            numValueOf3 = Integer.valueOf(moduleContext.hashCode());
        } else {
            numValueOf3 = null;
        }
        sb2.append(numValueOf3);
        sb2.append(" autoPlayBean:");
        if (c0yssLIZ != null) {
            numValueOf4 = Integer.valueOf(c0yssLIZ.hashCode());
        } else {
            numValueOf4 = null;
        }
        sb2.append(numValueOf4);
        sb2.append(" fgAutoPlayBean:");
        if (fragment3 != null) {
            numValueOf5 = Integer.valueOf(fragment3.hashCode());
        } else {
            numValueOf5 = null;
        }
        sb2.append(numValueOf5);
        sb2.append(" fgModuleContext:");
        if (fragment4 != null) {
            numValueOf6 = Integer.valueOf(fragment4.hashCode());
        } else {
            numValueOf6 = null;
        }
        sb2.append(numValueOf6);
        sb2.append(" fg:");
        if (fragment5 != null) {
            numValueOf7 = Integer.valueOf(fragment5.hashCode());
        } else {
            numValueOf7 = null;
        }
        sb2.append(numValueOf7);
        sb2.append(' ');
        sb2.append(getLogMsgIdentifier());
        String strRelease = StringBuilderCache.release(sb2);
        if (moduleContext != null && c0yssLIZ != null && fragment5 != null) {
            C1181130gjU.LIZ("SearchVideoComponentFl", strRelease);
        } else {
            C1181130gjU.LJ("SearchVideoComponentFl", strRelease);
            if (moduleContext == null || c0yssLIZ == null || fragment5 == null) {
                return;
            }
        }
        SearchCardParams searchCardParams2 = new SearchCardParams(new AbstractC863730Xnk() { // from class: X.0Y3Z
            @Override // X.InterfaceC862100Xl7
            public final Fragment fragment() {
                return fragment5;
            }

            @Override // X.InterfaceC862100Xl7
            public final InterfaceC872300Y3t LJIJI() {
                return c0yssLIZ.LIZIZ;
            }

            @Override // X.InterfaceC862100Xl7
            public final int getDisplayPosition() {
                int i;
                C0Y4G c0y4g = this.d;
                if (c0y4g != null) {
                    i = c0y4g.LIZ;
                } else {
                    i = -1;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[getDisplayPosition] rank:");
                sb3.append(i);
                sb3.append(' ');
                sb3.append(this.getLogMsgIdentifier());
                C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb3));
                return i;
            }

            @Override // X.InterfaceC862100Xl7
            public final a0 getScrollStateManager() {
                a0 a0Var = c0yssLIZ.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[getScrollStateManager] ");
                sb3.append(a0Var.hashCode());
                sb3.append(' ');
                sb3.append(this.getLogMsgIdentifier());
                C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb3));
                return a0Var;
            }
        });
        String strLJI = C897930Z4i.LJI(moduleContext);
        if (strLJI == null) {
            strLJI = "general_search";
        }
        searchCardParams2.d = strLJI;
        searchCardParams2.k = true;
        searchCardParams2.v = c0yssLIZ.LIZJ;
        this.n = searchCardParams2;
        searchCardParams2.LJII(this.j);
        searchCardParams2.N = false;
        SPlayerModule sPlayerModule = new SPlayerModule(this, searchCardParams2);
        C861140XjZ c861140XjZ = (C861140XjZ) C09CR.LIZ(this.a, C861140XjZ.class);
        if (c861140XjZ != null && (qLiveData = c861140XjZ.n) != null) {
            qLiveData.observe(fragment5, new AObserverS251S0100000_21(this, 18));
        }
        QUIManager qUIManager = this.a;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        qUIManager.init(sPlayerModule, context, searchCardParams2.a.fragment(), true);
        addView(this.a.rootView());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[setupView] ");
        sb3.append(source);
        sb3.append(" success ");
        sb3.append(getLogMsgIdentifier());
        C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb3));
        Function1<? super SearchCardParams, Unit> function1 = this.o;
        if (function1 != null) {
            function1.invoke(searchCardParams2);
        }
        setPendingRun4bindAweme(null);
        C872200Y3j source2 = C872200Y3j.LIZ;
        Intrinsics.checkNotNullParameter(source2, "source");
        this.b = new C872130Y3c(source2, sPlayerModule.getUiManager());
        ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21(this, 1124);
        C872130Y3c c872130Y3c = this.b;
        if (c872130Y3c != null) {
            c872130Y3c.LJIILJJIL(fragment5, new AObjectS159S0100000_21(aLambdaS852S0100000_21, 363));
            c872130Y3c.LJIIL(fragment5, new AObjectS77S0200000_21(this, aLambdaS852S0100000_21, 41));
            c872130Y3c.LIZLLL(fragment5, new AObjectS159S0100000_21(aLambdaS852S0100000_21, 364));
            c872130Y3c.LJIIZILJ(fragment5, new AObjectS159S0100000_21(aLambdaS852S0100000_21, 365));
            c872130Y3c.LJIIIZ(fragment5, new AObjectS159S0100000_21(aLambdaS852S0100000_21, 366));
            c872130Y3c.LJIILL(fragment5, new AObjectS157S0100000_19(this, 101));
            c872130Y3c.LJIIJJI(fragment5, new AObjectS157S0100000_19(this, 102));
            c872130Y3c.LJIIJ(fragment5, new AObjectS77S0200000_21(this, aLambdaS852S0100000_21, 42));
            c872130Y3c.LJFF(fragment5, new AObjectS157S0100000_19(this, 103));
            c872130Y3c.LJ(fragment5, new AObjectS157S0100000_19(this, 97));
            c872130Y3c.LJIILIIL(fragment5, new AObjectS77S0200000_21(this, fragment5, 40));
            c872130Y3c.LJIILLIIL(fragment5, new AObjectS159S0100000_21(this, 360));
            c872130Y3c.LJII(fragment5, new AObjectS157S0100000_19(this, 98));
            c872130Y3c.LJI(fragment5, new AObjectS157S0100000_19(this, 99));
            c872130Y3c.LJIIIIZZ(fragment5, new AObjectS159S0100000_21(this, 361));
            c872130Y3c.LJIJ(fragment5, new AObjectS157S0100000_19(this, 100));
            c872130Y3c.LIZ(fragment5, new AObjectS159S0100000_21(this, 362));
        }
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(this.e);
        if (c0yd0LIZIZ != null) {
            FragmentActivity activity = fragment5.getActivity();
            if (activity != null && (searchVideoPlayerZk1 = C872240Y3n.LIZ(activity).Zk1(this.a)) != null && (pVar = searchVideoPlayerZk1.LJIIIZ) != null) {
                str = pVar.LJII;
            }
            c0yd0LIZIZ.LIZJ = str;
        }
    }

    public static void LIZLLL(ItemMobParam itemMobParam, final Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        String str = "";
        if (map.keySet().contains("request_id") && itemMobParam != null) {
            String str2 = (String) map.get("request_id");
            if (str2 == null) {
                str2 = "";
            }
            itemMobParam.LJIILJJIL = str2;
        }
        if (map.keySet().contains("token_type") && itemMobParam != null) {
            String str3 = (String) map.get("token_type");
            if (str3 == null) {
                str3 = "";
            }
            itemMobParam.LJJIIZI = str3;
        }
        if (map.keySet().contains("is_aladdin") && itemMobParam != null) {
            String str4 = (String) map.get("is_aladdin");
            if (str4 != null) {
                str = str4;
            }
            itemMobParam.LJJLI = str;
        }
        if (map.keySet().contains("search_result_id") && itemMobParam != null) {
            itemMobParam.LJIL = new Function1<Aweme, String>() { // from class: com.ss.android.ugc.aweme.xsearch.videocomponent.SearchVideoComponentFrameLayout$setMobFromLog$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ String invoke(Aweme aweme) {
                    String str5 = map.get("search_result_id");
                    if (str5 == null) {
                        return "";
                    }
                    return str5;
                }
            };
        }
        String str5 = (String) map.get("list_item_id");
        if (str5 != null && itemMobParam != null) {
            itemMobParam.LJJIFFI = new ALambdaS63S1000000_12(str5, 180);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r13, java.util.Map r14, boolean r15) {
        /*
            r12 = this;
            com.ss.android.ugc.aweme.base.SearchCardParams r0 = r12.n
            r8 = 0
            if (r0 == 0) goto Ldd
            com.ss.android.ugc.aweme.feed.model.Aweme r6 = r0.f8617m
            if (r6 == 0) goto Ldd
            X.0Y3c r2 = r12.b
            if (r2 == 0) goto L9a
            com.ss.android.ugc.aweme.feed.model.Video r0 = r6.getVideo()
            if (r0 == 0) goto Ld9
            int r0 = r0.getDuration()
            java.lang.Integer r9 = java.lang.Integer.valueOf(r0)
            if (r9 == 0) goto Lda
            int r3 = r9.intValue()
            float r1 = (float) r13
            r0 = 1120403456(0x42c80000, float:100.0)
            float r1 = r1 * r0
            float r0 = (float) r3
            float r1 = r1 / r0
            java.lang.Float r10 = java.lang.Float.valueOf(r1)
        L2b:
            X.0XqO r0 = r2.LIZIZ()
            if (r0 == 0) goto Ld6
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<java.lang.Float> r7 = r0.D
            if (r7 == 0) goto L38
            r7.setValue(r10)
        L38:
            java.lang.String r5 = " seek:"
            java.lang.String r4 = " progress:"
            java.lang.String r3 = "SPlayerModule"
            if (r15 == 0) goto L9d
            if (r14 == 0) goto L9b
            java.lang.String r0 = "needRecordSeekDuration"
            java.util.LinkedHashMap r14 = (java.util.LinkedHashMap) r14
            java.lang.Object r1 = r14.get(r0)
        L4a:
            boolean r0 = r1 instanceof java.lang.Boolean
            if (r0 != 0) goto L4f
            r1 = r8
        L4f:
            java.lang.StringBuilder r11 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[seek] play totalTime:"
            r11.append(r0)
            r11.append(r9)
            r11.append(r4)
            r11.append(r10)
            java.lang.String r0 = " record:"
            r11.append(r0)
            r11.append(r1)
            r11.append(r5)
            if (r7 == 0) goto L76
            int r0 = r7.hashCode()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
        L76:
            r11.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r11)
            X.C1181120gjT.LIZ(r3, r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L8b
            X.C405220Fnx.LJ(r6)
        L8b:
            X.0XqO r0 = r2.LIZIZ()
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<kotlin.Unit> r1 = r0.A
            if (r1 == 0) goto L9a
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.setValue(r0)
        L9a:
            return
        L9b:
            r1 = r8
            goto L4a
        L9d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[seek] pause totalTime:"
            r1.append(r0)
            r1.append(r9)
            r1.append(r4)
            r1.append(r10)
            r1.append(r5)
            if (r7 == 0) goto Lbc
            int r0 = r7.hashCode()
            java.lang.Integer r8 = java.lang.Integer.valueOf(r0)
        Lbc:
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1181120gjT.LIZ(r3, r0)
            X.0XqO r0 = r2.LIZIZ()
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData<kotlin.Unit> r1 = r0.x
            if (r1 == 0) goto L9a
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            r1.setValue(r0)
            return
        Ld6:
            r7 = r8
            goto L38
        Ld9:
            r9 = r8
        Lda:
            r10 = r8
            goto L2b
        Ldd:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "[seek] aweme==null!! "
            r1.append(r0)
            java.lang.String r0 = r12.getLogMsgIdentifier()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "SearchVideoComponentFl"
            X.C1181130gjU.LJ(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xsearch.videocomponent.SearchVideoComponentFrameLayout.LIZJ(int, java.util.Map, boolean):void");
    }

    public static final void LIZIZ(SearchVideoComponentFrameLayout searchVideoComponentFrameLayout, SearchCardParams searchCardParams, Aweme aweme, C865830Xr8 c865830Xr8) {
        C864720XpL c864720XpL;
        Integer numValueOf;
        int i;
        View view;
        searchVideoComponentFrameLayout.c = C0YYD.LIZ(aweme);
        Object parent = searchVideoComponentFrameLayout.getParent();
        C865830Xr8 config = null;
        if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
            c864720XpL = new C864720XpL(view);
            searchCardParams.f8615J = c864720XpL;
        } else {
            c864720XpL = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[bindInner][bind] position:");
        sb.append(searchCardParams.p);
        sb.append(" uiDelegate:");
        if (c864720XpL != null) {
            numValueOf = Integer.valueOf(c864720XpL.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(searchVideoComponentFrameLayout.c);
        sb.append(' ');
        sb.append(searchVideoComponentFrameLayout.getLogMsgIdentifier());
        C1181130gjU.LIZ("SearchVideoComponentFl", StringBuilderCache.release(sb));
        searchCardParams.f8618t.LIZ.clear();
        searchCardParams.b = c865830Xr8;
        searchCardParams.LJI(aweme);
        InterfaceC863380XnB interfaceC863380XnBLIZLLL = new C863600XnX().LIZ(searchCardParams);
        if (interfaceC863380XnBLIZLLL != null) {
            config = interfaceC863380XnBLIZLLL.getConfig();
        }
        searchCardParams.b = config;
        C0Y4G c0y4g = searchVideoComponentFrameLayout.d;
        if (c0y4g != null) {
            i = c0y4g.LIZ;
        } else {
            i = -1;
        }
        searchCardParams.p = i;
        searchVideoComponentFrameLayout.a.bind(SPlayerModule.class, searchCardParams);
        searchVideoComponentFrameLayout.l = true;
    }
}
