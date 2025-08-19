package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.lynx;

import X.AbstractC1078480e3v;
import X.AnonymousClass0340;
import X.C1078470e3u;
import X.C1678790tgA;
import X.C1DCZ;
import X.C1EH0;
import X.C2322761FpH;
import X.C2322951Fpa;
import X.C285040Azb;
import X.C399610Feu;
import X.C556160Lkp;
import X.C852803Et;
import X.C931603dn;
import X.InterfaceC19380410lD;
import X.InterfaceC972203kL;
import X.InterfaceC986203mb;
import X.InterfaceC987503mo;
import Y.AObjectS170S0100000_33;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.os.SystemClock;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter_api.IHunterPreserveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.familiar.story.exp.StoryFlowLynxUseCachePool;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.SocialExtentionsKt;
import com.ss.android.ugc.aweme.utils.SocialLog;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class Story2FeedHunterPresenter extends AbstractC1078480e3v implements WeakHandler.IHandler {
    public boolean n;
    public FrameLayout o;
    public HunterContainerView p;
    public HunterCachePool q;
    public String r;
    public C931603dn s;

    /* renamed from: t, reason: collision with root package name */
    public final WeakHandler f9738t;
    public long u;
    public final Lazy v;
    public final AObjectS170S0100000_33 w;

    @Override // X.AbstractC1078480e3v
    public final void unBind() {
        C556160Lkp.LIZ.LJIILJJIL(this.w);
        HunterContainerView hunterContainerView = this.p;
        if (hunterContainerView != null) {
            hunterContainerView.LJIJ();
        }
        this.u = 9223372036854775L;
        this.r = null;
    }

    public Story2FeedHunterPresenter() {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "Story2FeedHunterPresenter_<init>_handler");
        this.f9738t = weakHandler;
        this.u = 9223372036854775L;
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 265));
        this.w = new AObjectS170S0100000_33(this, 151);
    }

    public final void Y() {
        String aid;
        InterfaceC986203mb interfaceC986203mbLIZIZ;
        FamiliarFeed familiarFeed = this.g.b;
        if (familiarFeed != null) {
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" deleteOnError ");
            Aweme aweme = familiarFeed.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            socialLog.LIZLLL("Story2HunterPtr", StringBuilderCache.release(sb));
            InterfaceC972203kL interfaceC972203kL = this.g.i;
            if (interfaceC972203kL != null && (interfaceC986203mbLIZIZ = interfaceC972203kL.LIZIZ()) != null) {
                interfaceC986203mbLIZIZ.Js(familiarFeed);
            }
        }
    }

    public final void a0() {
        Message messageObtain = Message.obtain(this.f9738t);
        messageObtain.what = 99;
        if (!QmiHandler.hasMessages2(this.f9738t, 99)) {
            this.f9738t.sendMessageDelayed(messageObtain, RangesKt___RangesKt.coerceAtLeast(500 - RangesKt___RangesKt.coerceAtLeast(SystemClock.elapsedRealtime() - this.u, 0L), 0L) + 100);
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void V(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.V(fragment);
        this.s = (C931603dn) ViewModelProviders.of(fragment).get(C931603dn.class);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        InterfaceC987503mo interfaceC987503mo;
        MutableLiveData mutableLiveDataU80;
        if (message != null && message.what == 99 && (interfaceC987503mo = this.k) != null && (mutableLiveDataU80 = interfaceC987503mo.u80()) != null && Intrinsics.areEqual(mutableLiveDataU80.getValue(), Boolean.TRUE)) {
            Z(true);
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.o = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.y9a);
        this.p = (HunterContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.y8_);
        if (((Boolean) StoryFlowLynxUseCachePool.LIZ.getValue()).booleanValue()) {
            int i = 0;
            this.q = new HunterCachePool(i, 3, i);
        }
    }

    public final void Z(boolean z) {
        String str;
        String aid;
        if (z) {
            str = "play";
        } else {
            str = "stop";
        }
        this.r = str;
        SocialLog socialLog = SocialLog.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" sendPlayEventToFe: ");
        sb.append(str);
        socialLog.LIZLLL("Story2HunterPtr", StringBuilderCache.release(sb));
        HunterContainerView hunterContainerView = this.p;
        if (hunterContainerView != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("type", str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.fri2.car.q.ly.sto18", "senpletfe", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
            hunterContainerView.LJIIZILJ("cardPlayStatus", jSONObject);
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveDataU80;
        MutableLiveData mutableLiveDataZQ0;
        MutableLiveData mutableLiveDataVm0;
        MutableLiveData mutableLiveDataPv0;
        MutableLiveData mutableLiveDataG90;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null && (mutableLiveDataG90 = interfaceC987503mo.g90()) != null) {
            mutableLiveDataG90.observe(fragment, new C852803Et(new ALambdaS917S0100000_33(this, 217)));
        }
        InterfaceC987503mo interfaceC987503mo2 = this.k;
        if (interfaceC987503mo2 != null && (mutableLiveDataPv0 = interfaceC987503mo2.pv0()) != null) {
            mutableLiveDataPv0.observe(fragment, new C852803Et(new ALambdaS917S0100000_33(this, 218)));
        }
        InterfaceC987503mo interfaceC987503mo3 = this.k;
        if (interfaceC987503mo3 != null && (mutableLiveDataVm0 = interfaceC987503mo3.vm0()) != null) {
            mutableLiveDataVm0.observe(fragment, new C852803Et(new ALambdaS885S0100000_1(this, 111)));
        }
        InterfaceC987503mo interfaceC987503mo4 = this.k;
        if (interfaceC987503mo4 != null && (mutableLiveDataZQ0 = interfaceC987503mo4.zQ0()) != null) {
            mutableLiveDataZQ0.observe(fragment, new C852803Et(new ALambdaS917S0100000_33(this, 219)));
        }
        InterfaceC987503mo interfaceC987503mo5 = this.k;
        if (interfaceC987503mo5 != null && (mutableLiveDataU80 = interfaceC987503mo5.u80()) != null) {
            mutableLiveDataU80.observe(fragment, new C852803Et(new ALambdaS917S0100000_33(this, 220)));
        }
    }

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) throws JSONException {
        FamiliarFeed familiarFeed;
        AnonymousClass0340 anonymousClass0340LJJLIIJ;
        String strLIZIZ;
        String aid;
        String aid2;
        String enterFrom;
        String eventType;
        User author;
        String aid3;
        JSONObject jSONObjectLIZ;
        String strLIZIZ2;
        IHunterPreserveData c2322951Fpa;
        Application application;
        C399610Feu c399610FeuLJJLJ;
        Aweme aweme;
        Aweme aweme2;
        super.T(c1078470e3u);
        C931603dn c931603dn = this.s;
        if (c931603dn != null) {
            Boolean value = c931603dn.a.getValue();
            Boolean bool = Boolean.FALSE;
            if (!Intrinsics.areEqual(value, bool)) {
                c931603dn.a.setValue(bool);
            }
        }
        HunterContainerView hunterContainerView = this.p;
        if (hunterContainerView != null) {
            hunterContainerView.setVisibility(8);
        }
        if (c1078470e3u != null && (familiarFeed = c1078470e3u.b) != null && (anonymousClass0340LJJLIIJ = familiarFeed.LJJLIIJ()) != null && (strLIZIZ = anonymousClass0340LJJLIIJ.LIZIZ()) != null) {
            String curUserId = AccountProxyService.userService().getCurUserId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("story_live_card_");
            Aweme aweme3 = this.j;
            Context applicationContext = null;
            if (aweme3 != null) {
                aid = aweme3.getAid();
            } else {
                aid = null;
            }
            sb.append(aid);
            sb.append('_');
            sb.append(curUserId);
            String strRelease = StringBuilderCache.release(sb);
            FamiliarFeed familiarFeed2 = c1078470e3u.b;
            if (familiarFeed2 != null && (aweme2 = familiarFeed2.getAweme()) != null && aweme2.getPreserveData() == null) {
                aweme2.setPreserveData(new C2322951Fpa());
            }
            JSONObject jSONObject = new JSONObject();
            Aweme aweme4 = this.j;
            if (aweme4 != null) {
                aid2 = aweme4.getAid();
            } else {
                aid2 = null;
            }
            jSONObject.put("groupId", aid2);
            InterfaceC972203kL interfaceC972203kL = this.g.i;
            if (interfaceC972203kL != null) {
                enterFrom = interfaceC972203kL.getEnterFrom();
            } else {
                enterFrom = null;
            }
            jSONObject.put("enter_from", enterFrom);
            InterfaceC972203kL interfaceC972203kL2 = this.g.i;
            if (interfaceC972203kL2 != null) {
                eventType = interfaceC972203kL2.getEventType();
            } else {
                eventType = null;
            }
            jSONObject.put("event_type", eventType);
            FamiliarFeed familiarFeed3 = c1078470e3u.b;
            JSONObject jSONObject2 = new JSONObject();
            InterfaceC19380410lD interfaceC19380410lDLIZ = C1DCZ.LIZIZ.LIZ();
            String str = this.g.f;
            if (str == null) {
                str = "homepage_familiar";
            }
            if (familiarFeed3 != null && (aweme = familiarFeed3.getAweme()) != null) {
                author = aweme.getAuthor();
            } else {
                author = null;
            }
            jSONObject2.put("is_friend", SocialExtentionsKt.LIZIZ(Boolean.valueOf(interfaceC19380410lDLIZ.LJI(author, str))));
            jSONObject.put("log_params", jSONObject2);
            Aweme aweme5 = this.j;
            if (aweme5 == null || (aid3 = aweme5.getAid()) == null) {
                aid3 = "";
            }
            jSONObject.put("sessionId", aid3);
            Aweme aweme6 = this.j;
            if (aweme6 != null) {
                jSONObjectLIZ = C285040Azb.LIZ(aweme6);
            } else {
                jSONObjectLIZ = null;
            }
            jSONObject.put("aweme_detail", jSONObjectLIZ);
            FamiliarFeed familiarFeed4 = c1078470e3u.b;
            if (familiarFeed4 != null && (c399610FeuLJJLJ = familiarFeed4.LJJLJ()) != null) {
                strLIZIZ2 = c399610FeuLJJLJ.LIZIZ();
            } else {
                strLIZIZ2 = null;
            }
            jSONObject.put("live_raw_data", strLIZIZ2);
            jSONObject.put("cache_key", strRelease);
            HashMap map = new HashMap();
            map.put("aweme_list", CollectionsKt__CollectionsKt.arrayListOf(this.j));
            map.put("cache_key", strRelease);
            Aweme aweme7 = this.j;
            if (aweme7 == null || (c2322951Fpa = aweme7.getPreserveData()) == null) {
                c2322951Fpa = new C2322951Fpa();
            }
            final HunterDynamicData hunterDynamicData = new HunterDynamicData(null, jSONObject, c2322951Fpa, null, map, null, null, null, 1001);
            if (StringsKt__StringsKt.contains$default((CharSequence) strLIZIZ, (CharSequence) "annie_redirect", false, 2, (Object) null)) {
                Context context = this.d;
                if (context != null) {
                    applicationContext = context.getApplicationContext();
                }
                if ((applicationContext instanceof Application) && (application = (Application) applicationContext) != null) {
                    AnnieX.INSTANCE.getClass();
                    AnnieX.LJFF(application).redirect(strLIZIZ, new IAnnieXRedirectProcessor.RedirectCallback() { // from class: X.0teM
                        @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                        public final void onSuccess(String finalSchema) {
                            Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                            this.LIZ.X(finalSchema, hunterDynamicData);
                        }

                        @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                        public final void onFail(int i, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            this.LIZ.Y();
                        }
                    });
                }
            } else {
                X(strLIZIZ, hunterDynamicData);
            }
        }
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null) {
            interfaceC987503mo.yc1(this.o);
        }
        C556160Lkp.LIZ.LJIIIZ(this.w);
    }

    public final void X(String str, HunterDynamicData hunterDynamicData) {
        Object objCreateFailure;
        if (str != null) {
            try {
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.fri2.car.q.ly.sto18", "bihuv", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (str.length() != 0) {
                Uri uri = Uri.parse(str);
                HunterContainerView hunterContainerView = this.p;
                if (hunterContainerView != null) {
                    Intrinsics.checkNotNull(uri);
                    hunterContainerView.LIZ(uri, hunterDynamicData, new HunterConfig(null, new C1EH0(uri), new C1678790tgA(uri), this.q, false, null, "FamiliarFlowFeed", 49), (C2322761FpH) this.v.getValue());
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    Y();
                    return;
                }
                return;
            }
        }
        Y();
    }
}
