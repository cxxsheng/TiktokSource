package com.ss.android.ugc.aweme.rewarded_ad.feed;

import X.C0XNL;
import X.C1223610hq0;
import X.InterfaceC1223620hq1;
import android.content.Context;
import android.net.Uri;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.excitingvideo.utils.extensions.ExtensionsKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendant;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.xml.transform.Transformer;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class FeedAdRewardLynxPendant extends FrameLayout {
    public static final int j;
    public static final int k;
    public static final int l;

    /* renamed from: m, reason: collision with root package name */
    public static final int f11974m;
    public String a;
    public boolean b;
    public boolean c;
    public boolean d;
    public AnnieXLynxView e;
    public final List<Pair<String, JSONObject>> f;
    public Aweme g;
    public State h;
    public final Set<InterfaceC1223620hq1> i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class State {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ State[] $VALUES;
        public static final State COUNTING;
        public static final State FAIL;
        public static final State IDLE;
        public static final State SUCCESS;
        public final int value;

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public final int getValue() {
            return this.value;
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        static {
            State state = new State("IDLE", 0, 0);
            IDLE = state;
            State state2 = new State("COUNTING", 1, 1);
            COUNTING = state2;
            State state3 = new State("SUCCESS", 2, 2);
            SUCCESS = state3;
            State state4 = new State("FAIL", 3, 3);
            FAIL = state4;
            State[] stateArr = {state, state2, state3, state4};
            $VALUES = stateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stateArr);
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public State(String str, int i, int i2) {
            this.value = i2;
        }
    }

    public final Aweme getCurAweme() {
        return this.g;
    }

    public final AnnieXLynxView getLynxView() {
        return this.e;
    }

    public final String getTemplateUrl() {
        return this.a;
    }

    static {
        new C1223610hq0();
        j = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 209, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        k = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        l = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        f11974m = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 180, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedAdRewardLynxPendant(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = new ArrayList();
        this.h = State.IDLE;
        this.i = new LinkedHashSet();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.f.FeedAdRewardLynxPendant", "com_ss_android_ugc_aweme_rewarded_ad_feed_FeedAdRewardLynxPendant_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(String str) {
        Uri uri;
        if (!this.b && !this.c && str != null && (uri = Uri.parse(str)) != null) {
            this.a = str;
            AnnieXLynxModel annieXLynxModelBuild = new AnnieXLynxModelBuilder("default_bid", MapsKt__MapsKt.emptyMap(), LynxViewBuilderParams.Companion.parseUri(uri), false).build(uri, true, null, null, "annieXCard");
            AnnieX annieX = AnnieX.INSTANCE;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AnnieXLynxView annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(annieX, context, annieXLynxModelBuild);
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerHolder(FeedAdRewardLynxPendant.class, this);
            contextProviderFactory.registerHolder(AnnieXLynxView.class, annieXLynxViewCreateLynxView);
            IAnnieXLifeCycle iAnnieXLifeCycle = new IAnnieXLifeCycle() { // from class: X.1FqJ
                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
                    IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
                    IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
                    IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
                    IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
                    IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onTemplateBundleReady(TemplateBundle templateBundle) {
                    IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final String shouldRedirectImageUrl(String str2) {
                    return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str2);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onTimingSetup(Map<String, Object> map) throws JSONException {
                    JSONObject jSONObject;
                    FeedAdRewardLynxPendant feedAdRewardLynxPendant = this.a;
                    if (map != null) {
                        jSONObject = new JSONObject(map);
                    } else {
                        jSONObject = null;
                    }
                    FeedAdRewardLynxPendant.LJ(feedAdRewardLynxPendant, true, jSONObject, null, 4);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
                    FeedAdRewardLynxPendant feedAdRewardLynxPendant = this.a;
                    feedAdRewardLynxPendant.d = true;
                    List<Pair> listCopy = ExtensionsKt.copy(feedAdRewardLynxPendant.f);
                    ((ArrayList) this.a.f).clear();
                    FeedAdRewardLynxPendant feedAdRewardLynxPendant2 = this.a;
                    for (Pair pair : listCopy) {
                        feedAdRewardLynxPendant2.LIZLLL((String) pair.getFirst(), (JSONObject) pair.getSecond());
                    }
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                    IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadStart(Uri uri2, AnnieXLynxView annieXLynxView) {
                    IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri2, annieXLynxView);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onPageStart(AnnieXLynxView annieXLynxView, String str2) {
                    IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str2);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onReceivedError(AnnieXLynxView annieXLynxView, String str2) {
                    IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str2);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onTemplateReady(String str2, boolean z) {
                    IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str2, z);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
                    IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
                    IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str2) throws JSONException {
                    FeedAdRewardLynxPendant feedAdRewardLynxPendant = this.a;
                    feedAdRewardLynxPendant.b = false;
                    feedAdRewardLynxPendant.c = false;
                    FeedAdRewardLynxPendant.LJ(feedAdRewardLynxPendant, false, null, str2, 2);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadUriSuccess(Uri uri2, AnnieXLynxView annieXLynxView) {
                    FeedAdRewardLynxPendant feedAdRewardLynxPendant = this.a;
                    feedAdRewardLynxPendant.b = false;
                    feedAdRewardLynxPendant.c = true;
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onLoadFail(Uri uri2, Throwable e) throws JSONException {
                    Intrinsics.checkNotNullParameter(uri2, "uri");
                    Intrinsics.checkNotNullParameter(e, "e");
                    FeedAdRewardLynxPendant feedAdRewardLynxPendant = this.a;
                    feedAdRewardLynxPendant.b = false;
                    feedAdRewardLynxPendant.c = false;
                    FeedAdRewardLynxPendant.LJ(feedAdRewardLynxPendant, false, null, e.toString(), 2);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onModuleMethodInvoked(String str2, String str3, int i) {
                    IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str2, str3, i);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str2) {
                    IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str2);
                }

                @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
                public final void loadImage(Context context2, String str2, String str3, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
                    IAnnieXLifeCycle.DefaultImpls.loadImage(this, context2, str2, str3, f, f2, transformer, completionHandler);
                }
            };
            this.b = true;
            this.c = false;
            annieXLynxViewCreateLynxView.load(annieXLynxModelBuild, contextProviderFactory, iAnnieXLifeCycle);
            addView(annieXLynxViewCreateLynxView, new FrameLayout.LayoutParams(-1, -1));
            this.e = annieXLynxViewCreateLynxView;
        }
    }

    public final void LIZLLL(String name, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.d) {
            AnnieXLynxView annieXLynxView = this.e;
            if (annieXLynxView != null) {
                annieXLynxView.sendEvent(name, jSONObject, true);
                return;
            }
            return;
        }
        ((ArrayList) this.f).add(new Pair(name, jSONObject));
    }

    public final void LIZJ(Aweme aweme, boolean z) {
        String aid;
        String aid2;
        this.g = aweme;
        State state = State.IDLE;
        this.h = state;
        JSONObject jSONObject = new JSONObject();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.putOpt("awemeId", aid);
        jSONObject.putOpt("selected", Boolean.valueOf(z));
        LIZLLL("inspire.feedAdRewardPendantOnSelect", jSONObject);
        if (z) {
            if (aweme != null) {
                aid2 = aweme.getAid();
            } else {
                aid2 = null;
            }
            LJFF(state, aid2, null, null);
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        if (i != getVisibility()) {
            return;
        }
        Iterator<InterfaceC1223620hq1> it = this.i.iterator();
        while (it.hasNext()) {
            it.next().LIZ(i);
        }
    }

    public final void LIZIZ(Aweme aweme, String str) {
        String aid;
        long jLongValue;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        Long creativeId;
        JSONObject jSONObject = new JSONObject();
        String logExtra = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        jSONObject.putOpt("awemeId", aid);
        jSONObject.putOpt("data", str);
        if (aweme != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (creativeId = awemeRawAdLIZIZ2.getCreativeId()) != null) {
            jLongValue = creativeId.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObject.putOpt("creativeId", Long.valueOf(jLongValue));
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            logExtra = awemeRawAdLIZIZ.getLogExtra();
        }
        jSONObject.putOpt("logExtra", logExtra);
        LIZLLL("inspire.feedAdRewardPendantOnDataChange", jSONObject);
    }

    public final void LJFF(State newState, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (this.h == newState) {
            return;
        }
        this.h = newState;
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("awemeId", str);
        jSONObject.putOpt("status", Integer.valueOf(this.h.getValue()));
        jSONObject.putOpt("inspireNum", num);
        jSONObject.putOpt("errorMsg", str2);
        LIZLLL("inspire.feedAdRewardPendantOnStatusUpdate", jSONObject);
    }

    public static void LJ(FeedAdRewardLynxPendant feedAdRewardLynxPendant, boolean z, JSONObject jSONObject, String str, int i) throws JSONException {
        int i2;
        JSONObject jSONObjectOptJSONObject;
        if ((i & 2) != 0) {
            jSONObject = null;
        }
        if ((i & 4) != 0) {
            str = null;
        }
        feedAdRewardLynxPendant.getClass();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("render_type", "lynx");
            if (z) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject2.putOpt("is_success", Integer.valueOf(i2));
            jSONObject2.putOpt("error_msg", str);
            jSONObject2.putOpt("url", feedAdRewardLynxPendant.a);
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("metrics")) != null) {
                com.bytedance.android.ad.sdk.utils.ExtensionsKt.LIZJ(jSONObject2, jSONObjectOptJSONObject);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rew.f.FeedAdRewardLynxPendant", "sendPerfLog", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("feed_ad_reward_pendant_perf", jSONObject2, "com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendant", "com.ss.android.ugc.aweme.rewarded_ad.feed.FeedAdRewardLynxPendant", "sendPerfLog", "(ZLorg/json/JSONObject;Ljava/lang/String;)V", "0");
    }
}
