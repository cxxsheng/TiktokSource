package com.ss.android.ugc.aweme.feed.alien_card.template;

import X.C01BN;
import X.C083V;
import X.C1011320cJb;
import X.C1021250cZc;
import X.C1030540cob;
import X.C1110170et2;
import X.C1259590im2;
import X.C1530330poi;
import X.C1674180tYj;
import X.C1674200tYl;
import X.C1675190taM;
import X.C1675200taN;
import X.C1675550taw;
import X.C1675570tay;
import X.C1675600tb1;
import X.C1676640tch;
import X.C1676690tcm;
import X.C1676760tct;
import X.C780720Ud9;
import X.C899003Wn;
import X.InterfaceC1034670cvG;
import X.InterfaceC1659530tB6;
import X.InterfaceC1676670tck;
import X.InterfaceC1676680tcl;
import X.RunnableC1675480tap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.event.GuestModeChangeEvent;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.compliance_protection_business.teen_mode.service.TeenModeBusinessServiceImpl;
import com.ss.android.ugc.aweme.feed.adapter.dynamicviewholder.bulletviewholder.BulletHolderManager;
import com.ss.android.ugc.aweme.feed.alien_card.frequency_control.FeedAlienCardControlDeleteCardOpt;
import com.ss.android.ugc.aweme.feed.alien_card.frequency_control.FeedAlienCardControlUploadParams;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse;
import com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardLeakOpt;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.AlienCardTemplateDownGradeSetting;
import com.ss.android.ugc.aweme.feed.alien_card.template.component.AlienCardTemplateComponent;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardControlType;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardDeleteType;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardInsertType;
import com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateIdxManager;
import com.ss.android.ugc.aweme.feed.listener.InsertResult;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedEventCardClientData;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedCardEventPushConfig;
import com.ss.ugc.aweme.FeedCardEventTrackInfo;
import com.ss.ugc.aweme.FeedCardGaiYaInfo;
import com.ss.ugc.aweme.FeedCardLynxConfig;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class AlienCardTemplateManager {
    public static final AlienCardTemplateManager LIZ;
    public static final Map<String, AlienCardTemplateComponent> LIZIZ;
    public static final Map<String, WeakReference<AlienCardTemplateComponent>> LIZJ;
    public static final Lazy LIZLLL;
    public static long LJ;
    public static final Map<Integer, WeakReference<AlienCardTemplateViewModel>> LJFF;
    public static final Map<Integer, Map<String, C1676690tcm>> LJI;
    public static final Lazy LJII;
    public static final Lazy LJIIIIZZ;
    public static final Map<String, Integer> LJIIIZ;
    public static final Map<String, Integer> LJIIJ;
    public static final Map<String, Integer> LJIIJJI;
    public static boolean LJIIL;
    public static int LJIILIIL;
    public static int LJIILJJIL;

    public static boolean LJJ() {
        if (!ComplianceServiceProvider.businessService().isGuestMode() && !TeenModeBusinessServiceImpl.LIZLLL().isTeenModeOn()) {
            return false;
        }
        return true;
    }

    public static void LIZIZ() {
        Iterator it = ((LinkedHashMap) LJI).values().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Map) it.next()).values().iterator();
            while (it2.hasNext()) {
                ((C1676690tcm) it2.next()).LIZIZ = true;
            }
        }
    }

    static {
        AlienCardTemplateManager alienCardTemplateManager = new AlienCardTemplateManager();
        LIZ = alienCardTemplateManager;
        LIZIZ = new LinkedHashMap();
        LIZJ = new LinkedHashMap();
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(281));
        LJFF = new LinkedHashMap();
        LJI = new LinkedHashMap();
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(279));
        LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(280));
        LJIIIZ = new LinkedHashMap();
        LJIIJ = new LinkedHashMap();
        LJIIJJI = new LinkedHashMap();
        LJIILIIL = 1;
        LJIILJJIL = 1;
        IAccountUserService.IAccountUserChangeListener iAccountUserChangeListener = new IAccountUserService.IAccountUserChangeListener() { // from class: X.0tcw
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "AlienCardTemplateManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                AlienCardTemplateManager.LIZ.getClass();
                AlienCardTemplateManager.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                AlienCardTemplateManager.LIZ.getClass();
                AlienCardTemplateManager.LIZIZ();
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                AlienCardTemplateManager.LIZ.getClass();
                AlienCardTemplateManager.LIZIZ();
            }
        };
        TeenModeStatusListener teenModeStatusListener = new TeenModeStatusListener() { // from class: X.0tcj
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z) {
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z) {
                AlienCardTemplateManager.LIZ.getClass();
                AlienCardTemplateManager.LIZIZ();
            }
        };
        if (!LJIIL) {
            LJIIL = true;
            AccountProxyService.userService().addUserChangeListener(iAccountUserChangeListener);
            ITeenModeService.DefaultImpls.addTeenModeStatusListener$default(TeenModeServiceProxy.INSTANCE, teenModeStatusListener, false, 2, null);
            EventBusWrapper.register(alienCardTemplateManager);
            alienCardTemplateManager.getClass();
            LJJI(null, "AlienCardTemplateManager ensureInit", "homepage_hot");
        }
    }

    @Subscribe
    public final void onGuestModeChange(GuestModeChangeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LIZIZ();
    }

    public static boolean LJIL(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        if (Intrinsics.areEqual(feedParam.getEventType(), "homepage_hot") && feedParam.getPageType() == 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZ(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        Set<String> set = C1675600tb1.LIZ;
        if (!C1675600tb1.LIZLLL(aweme) || aweme == null || (feedEventCardInfo = aweme.feedEventCardInfo) == null || (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) == null) {
            return false;
        }
        int i = feedCardTemplateInfo.leftSlideType;
        if (i == 1) {
            if (aweme == null || aweme.getAuthor() == null) {
                return false;
            }
            return true;
        }
        if (i <= 0) {
            return false;
        }
        return true;
    }

    public static AlienCardTemplateViewModel LJIIL(Fragment fragment) {
        FragmentActivity activity;
        ViewModel viewModel;
        AlienCardTemplateViewModel alienCardTemplateViewModel;
        if (fragment == null) {
            return null;
        }
        if (!fragment.isDetached() && fragment.getActivity() != null && (activity = fragment.getActivity()) != null && activity.getApplication() != null) {
            Reference reference = (Reference) ((LinkedHashMap) LJFF).get(Integer.valueOf(fragment.hashCode()));
            if (reference == null || (alienCardTemplateViewModel = (AlienCardTemplateViewModel) reference.get()) == null) {
                try {
                    viewModel = ViewModelProviders.of(fragment).get((Class<ViewModel>) AlienCardTemplateViewModel.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ali.tem.ali5", "gvmod", "java/lang/Exception", ProfileManager.VERSION);
                    viewModel = null;
                }
                alienCardTemplateViewModel = (AlienCardTemplateViewModel) viewModel;
                if (alienCardTemplateViewModel == null) {
                    return null;
                }
                LJFF.put(Integer.valueOf(fragment.hashCode()), new WeakReference<>(alienCardTemplateViewModel));
            }
            return alienCardTemplateViewModel;
        }
        LJFF.remove(Integer.valueOf(fragment.hashCode()));
        return null;
    }

    public static boolean LJIJJLI(Aweme aweme) {
        FeedEventCardInfo feedEventCardInfo;
        String str;
        if (aweme == null) {
            return false;
        }
        Set<String> set = C1675600tb1.LIZ;
        if (C1675600tb1.LJ(aweme) && C1675600tb1.LIZLLL(aweme)) {
            if (C1675600tb1.LJI(aweme)) {
                if (!C1675600tb1.LJI(aweme) || C1675200taN.LIZ(aweme) == null) {
                    return false;
                }
                return true;
            }
            if (!C1675600tb1.LJFF(aweme) || (feedEventCardInfo = aweme.feedEventCardInfo) == null || (str = feedEventCardInfo.schema) == null || str.length() == 0 || BulletHolderManager.LJI(aweme) == null) {
                return false;
            }
            return true;
        }
        return false;
    }

    public static void LJJIIJZLJL(Aweme aweme) throws JSONException {
        String str;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedEventCardInfo feedEventCardInfo;
        Set<String> set = C1675600tb1.LIZ;
        if (C1675600tb1.LJFF(aweme)) {
            C1674180tYj.LIZIZ(aweme, "preload");
            JSONObject jSONObject = null;
            if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null) {
                str = feedEventCardInfo.schema;
            } else {
                str = null;
                if (aweme != null) {
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("schema", str);
                jSONObject2.put("feed_card_template", jSONObject);
                C1530330poi.LIZJ(str, jSONObject2);
                C1021250cZc.LIZIZ("preloadLynxResourceInner", aweme, 4);
                C1674180tYj.LIZLLL(aweme, "preload");
            }
            FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
            if (feedEventCardInfo2 != null && (feedCardTemplateInfo = feedEventCardInfo2.feedCardTemplate) != null) {
                jSONObject = FormatExtensionKtKt.toJSONObject(feedCardTemplateInfo);
            }
            JSONObject jSONObject22 = new JSONObject();
            jSONObject22.put("schema", str);
            jSONObject22.put("feed_card_template", jSONObject);
            C1530330poi.LIZJ(str, jSONObject22);
            C1021250cZc.LIZIZ("preloadLynxResourceInner", aweme, 4);
            C1674180tYj.LIZLLL(aweme, "preload");
        }
    }

    public static C1676690tcm LJIIJ(Fragment fragment, String str) {
        Integer numValueOf;
        Map<Integer, Map<String, C1676690tcm>> map = LJI;
        if (fragment != null) {
            numValueOf = Integer.valueOf(fragment.hashCode());
        } else {
            numValueOf = null;
        }
        Map map2 = (Map) ((LinkedHashMap) map).get(numValueOf);
        if (map2 == null) {
            return null;
        }
        return (C1676690tcm) map2.get(str);
    }

    public static void LJJIIZ(int i, Aweme aweme) {
        Object objCreateFailure;
        FeedCardGaiYaInfo feedCardGaiYaInfo;
        String str;
        long j;
        String str2;
        FeedCardTemplateInfo feedCardTemplateInfo;
        if (aweme != null) {
            try {
                FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                if (feedEventCardInfo != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null) {
                    feedCardGaiYaInfo = feedCardTemplateInfo.gaiyaInfo;
                } else {
                    feedCardGaiYaInfo = null;
                }
                String str3 = "";
                if (feedCardGaiYaInfo == null || (str = feedCardGaiYaInfo.gaiyaToken) == null) {
                    str = "";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SPEC_");
                FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
                if (feedEventCardInfo2 != null && (str2 = feedEventCardInfo2.businessId) != null) {
                    str3 = str2;
                }
                sb.append(str3);
                String strRelease = StringBuilderCache.release(sb);
                JsonObject jsonObject = new JsonObject();
                if (feedCardGaiYaInfo == null) {
                    j = 0;
                } else {
                    j = feedCardGaiYaInfo.gaiyaStartTime;
                }
                jsonObject.add("activityTime", new JsonPrimitive((Number) Long.valueOf(j * 1000)));
                C1259590im2.LIZLLL(str, strRelease, i, jsonObject);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ali.tem.ali5", "rslatok", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    public static void LJJI(Aweme aweme, String msg, String str) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Set<String> set = C1675600tb1.LIZ;
        C1675600tb1.LJIILJJIL(aweme, msg, str);
    }

    public static void LJJII(Fragment fragment, final Aweme aweme, final AlienCardControlType alienCardControlType) {
        final AlienCardTemplateViewModel alienCardTemplateViewModelLJIIL = LJIIL(fragment);
        if (alienCardTemplateViewModelLJIIL == null) {
            return;
        }
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0taa
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                FeedEventCardInfo feedEventCardInfo;
                LiveData liveData = (LiveData) alienCardTemplateViewModelLJIIL.c.getValue();
                C1675320taZ c1675320taZ = new C1675320taZ();
                Aweme aweme2 = aweme;
                AlienCardControlType alienCardControlType2 = alienCardControlType;
                c1675320taZ.LIZIZ = aweme2;
                if (aweme2 != null && (feedEventCardInfo = aweme2.feedEventCardInfo) != null) {
                    str = feedEventCardInfo.businessId;
                } else {
                    str = null;
                }
                c1675320taZ.LIZ = str;
                c1675320taZ.LJ = alienCardControlType2;
                liveData.setValue(c1675320taZ);
            }
        });
    }

    public static boolean LJIIIZ(Aweme aweme, Integer num, String str) {
        AlienCardTemplateComponent alienCardTemplateComponent;
        if (AlienCardLeakOpt.LIZ()) {
            Reference reference = (Reference) ((LinkedHashMap) LIZJ).get(str);
            if (reference == null || (alienCardTemplateComponent = (AlienCardTemplateComponent) reference.get()) == null) {
                return false;
            }
            return alienCardTemplateComponent.LJJZ(aweme, num);
        }
        AlienCardTemplateComponent alienCardTemplateComponent2 = (AlienCardTemplateComponent) ((LinkedHashMap) LIZIZ).get(str);
        if (alienCardTemplateComponent2 == null) {
            return false;
        }
        return alienCardTemplateComponent2.LJJZ(aweme, num);
    }

    public static int LJIIJJI(int i, int i2, InterfaceC1659530tB6 interfaceC1659530tB6) {
        if (i <= 0) {
            return -1;
        }
        int currentPosition = interfaceC1659530tB6.feedDataContext().getCurrentPosition();
        int i3 = i + currentPosition;
        int size = interfaceC1659530tB6.feedDataContext().v3().size();
        if (i3 <= size) {
            return i3;
        }
        int i4 = i3 - i2;
        int i5 = currentPosition + 1;
        if (i5 <= i4 && i4 <= size) {
            return i4;
        }
        if (i4 <= currentPosition) {
            return i5;
        }
        return -2;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b7 A[PHI: r1 r2
      0x00b7: PHI (r1v2 java.lang.String) = (r1v1 java.lang.String), (r1v10 java.lang.String), (r1v10 java.lang.String) binds: [B:23:0x00b3, B:8:0x0016, B:10:0x001a] A[DONT_GENERATE, DONT_INLINE]
      0x00b7: PHI (r2v1 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String), (r2v5 java.lang.String) binds: [B:23:0x00b3, B:8:0x0016, B:10:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r7, com.ss.android.ugc.aweme.feed.model.Aweme r8, com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType r9) {
        /*
            java.lang.String r0 = "clickEventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            kotlin.Lazy<com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateModel$Companion$networkTagProvider$2$1> r0 = com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateModel.LIZJ
            r4 = 0
            if (r8 == 0) goto Lb1
            java.lang.String r1 = r8.getAid()
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r8.feedEventCardInfo
            if (r0 == 0) goto Lb2
            java.lang.String r2 = r0.businessId
        L14:
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r8.feedEventCardInfo
            if (r0 == 0) goto Lb7
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate
            if (r0 == 0) goto Lb7
            java.lang.String r6 = r0.transInfo
        L1e:
            java.util.Set<java.lang.String> r0 = X.C1675600tb1.LIZ
            java.lang.String r5 = X.C1675600tb1.LIZIZ(r8)
            if (r8 == 0) goto L30
            com.ss.ugc.aweme.FeedEventCardInfo r0 = r8.feedEventCardInfo
            if (r0 == 0) goto L30
            com.ss.ugc.aweme.FeedCardTemplateInfo r0 = r0.feedCardTemplate
            if (r0 == 0) goto L30
            java.lang.String r4 = r0.containerType
        L30:
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            java.lang.String r0 = "card_id"
            r3.put(r0, r1)
            java.lang.String r0 = "business_id"
            r3.put(r0, r2)
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "action_time"
            r3.put(r0, r1)
            java.lang.String r0 = "business_extra"
            r3.put(r0, r6)
            java.lang.String r0 = "main_card_type"
            r3.put(r0, r5)
            java.lang.String r0 = "main_container_type"
            r3.put(r0, r4)
            int r0 = r9.getValue()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = "click_event_type"
            r3.put(r0, r1)
            java.lang.String r0 = "feed_card_template_enter_from"
            r3.put(r0, r7)
            X.0tco r0 = com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardApi.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardApi r1 = X.C1676710tco.LIZ()
            java.lang.String r0 = com.ss.android.ugc.aweme.utils.GsonUtil.toJson(r3)
            io.reactivex.Observable r0 = r1.commitClickEvent(r0)
            io.reactivex.Observable r6 = X.C0G0B.LIZ(r0)
            kotlin.jvm.internal.ALambdaS84S1000000_33 r1 = new kotlin.jvm.internal.ALambdaS84S1000000_33
            r0 = 0
            r1.<init>(r2, r0)
            Y.AConsumerS120S0100000_33 r5 = new Y.AConsumerS120S0100000_33
            r0 = 35
            r5.<init>(r1, r0)
            kotlin.jvm.internal.ALambdaS75S1000000_24 r1 = new kotlin.jvm.internal.ALambdaS75S1000000_24
            r0 = 5
            r1.<init>(r2, r0)
            Y.AConsumerS120S0100000_33 r4 = new Y.AConsumerS120S0100000_33
            r0 = 35
            r4.<init>(r1, r0)
            X.0tcn r3 = new io.reactivex.functions.Action() { // from class: X.0tcn
                static {
                    /*
                        X.0tcn r0 = new X.0tcn
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0tcn) X.0tcn.a X.0tcn
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1676700tcn.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1676700tcn.<init>():void");
                }

                @Override // io.reactivex.functions.Action
                public final void run() {
                    /*
                        r0 = this;
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1676700tcn.run():void");
                }
            }
            r0 = 98
            kotlin.jvm.internal.AFLambdaS391S0000000_33 r2 = kotlin.jvm.internal.AFLambdaS391S0000000_33.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS391S0000000_33 r2 = (kotlin.jvm.internal.AFLambdaS391S0000000_33) r2
            Y.AConsumerS120S0100000_33 r1 = new Y.AConsumerS120S0100000_33
            r0 = 35
            r1.<init>(r2, r0)
            r6.subscribe(r5, r4, r3, r1)
            return
        Lb1:
            r1 = r4
        Lb2:
            r2 = r4
            if (r8 == 0) goto Lb7
            goto L14
        Lb7:
            r6 = r4
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager.LIZJ(java.lang.String, com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardClickEventType):void");
    }

    public static boolean LIZLLL(Aweme aweme, InterfaceC1659530tB6 feedContext, String businessId) {
        String str;
        String str2;
        Boolean boolValueOf;
        String str3;
        String str4;
        String str5;
        String imprId;
        Fragment fragmentP;
        String eventType;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardLynxConfig feedCardLynxConfig;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        FeedCardTemplateInfo feedCardTemplateInfo3;
        FeedCardEventPushConfig feedCardEventPushConfig;
        FeedCardTemplateInfo feedCardTemplateInfo4;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        if (!AlienCardTemplateDownGradeSetting.LIZ() && !AlienCardTemplateDownGradeSetting.LIZIZ(businessId)) {
            Set<String> set = C1675600tb1.LIZ;
            if (!C1675600tb1.LIZLLL(aweme)) {
                return false;
            }
            C083V c083vLJIIJ = feedContext.feedDataContext().LJIIJ(aweme.getAid(), "none");
            if (c083vLJIIJ != null && c083vLJIIJ.LIZJ == 0) {
                Fragment fragmentP2 = feedContext.getFragmentP();
                AlienCardDeleteType alienCardDeleteType = AlienCardDeleteType.DELETE;
                AlienCardTemplateViewModel alienCardTemplateViewModelLJIIL = LJIIL(fragmentP2);
                if (alienCardTemplateViewModelLJIIL != null) {
                    ThreadUtils.LIZIZ(new RunnableC1675480tap(alienCardTemplateViewModelLJIIL, aweme, alienCardDeleteType));
                }
                String eventType2 = feedContext.getFeedParamP().getEventType();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                C1675190taM.LIZIZ(eventMapBuilderNewBuilder, aweme);
                eventMapBuilderNewBuilder.appendParam("group_id", aweme.getAid());
                FeedEventCardInfo feedEventCardInfo = aweme.feedEventCardInfo;
                String eventType3 = null;
                if (feedEventCardInfo != null) {
                    str = feedEventCardInfo.businessId;
                } else {
                    str = null;
                }
                eventMapBuilderNewBuilder.appendParam("business_id", str);
                FeedEventCardInfo feedEventCardInfo2 = aweme.feedEventCardInfo;
                if (feedEventCardInfo2 != null && (feedCardTemplateInfo4 = feedEventCardInfo2.feedCardTemplate) != null) {
                    str2 = feedCardTemplateInfo4.feedCardUuid;
                } else {
                    str2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("feed_card_uuid", str2);
                FeedEventCardInfo feedEventCardInfo3 = aweme.feedEventCardInfo;
                if (feedEventCardInfo3 != null && (feedCardTemplateInfo3 = feedEventCardInfo3.feedCardTemplate) != null && (feedCardEventPushConfig = feedCardTemplateInfo3.eventPushConfig) != null) {
                    boolValueOf = Boolean.valueOf(feedCardEventPushConfig.enable);
                } else {
                    boolValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("is_bytelink_subscribe", boolValueOf);
                eventMapBuilderNewBuilder.appendParam("source", aweme.alienCardSource);
                eventMapBuilderNewBuilder.appendParam("card_impl_type", C1675600tb1.LIZ(aweme));
                eventMapBuilderNewBuilder.appendParam("enter_from", eventType2);
                eventMapBuilderNewBuilder.appendParam("is_pitaya", 0);
                FeedEventCardInfo feedEventCardInfo4 = aweme.feedEventCardInfo;
                if (feedEventCardInfo4 != null && (feedCardTemplateInfo2 = feedEventCardInfo4.feedCardTemplate) != null && (feedCardEventTrackInfo = feedCardTemplateInfo2.eventTrack) != null) {
                    str3 = feedCardEventTrackInfo.transType;
                } else {
                    str3 = null;
                }
                eventMapBuilderNewBuilder.appendParam("trans_type", str3);
                FeedEventCardInfo feedEventCardInfo5 = aweme.feedEventCardInfo;
                if (feedEventCardInfo5 != null) {
                    str4 = feedEventCardInfo5.schema;
                } else {
                    str4 = null;
                }
                eventMapBuilderNewBuilder.appendParam("schema", str4);
                FeedEventCardInfo feedEventCardInfo6 = aweme.feedEventCardInfo;
                if (feedEventCardInfo6 != null && (feedCardTemplateInfo = feedEventCardInfo6.feedCardTemplate) != null && (feedCardLynxConfig = feedCardTemplateInfo.lynxConfig) != null) {
                    str5 = feedCardLynxConfig.dynamicUrl;
                } else {
                    str5 = null;
                }
                eventMapBuilderNewBuilder.appendParam("dynamic_url", str5);
                LogPbBean logPbBean = aweme.logPb;
                if (logPbBean != null) {
                    imprId = logPbBean.getImprId();
                } else {
                    imprId = null;
                }
                eventMapBuilderNewBuilder.appendParam("impr_id", imprId);
                eventMapBuilderNewBuilder.appendParam("main_card_type", C1675600tb1.LIZIZ(aweme));
                eventMapBuilderNewBuilder.appendParam("card_impl_type", C1675600tb1.LIZ(aweme));
                TrackerAttributionWrapper.mobClickHelperOnEventV3("feed_card_template_delete", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "trackFeedCardTemplateDelete", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("delete card, from:");
                sb.append(businessId);
                LJJI(aweme, StringBuilderCache.release(sb), eventType2);
                C1675550taw.LIZ.getClass();
                if (FeedAlienCardControlDeleteCardOpt.LIZ() && Intrinsics.areEqual(feedContext.getFeedParamP().getEventType(), "homepage_hot") && (fragmentP = feedContext.getFragmentP()) != null) {
                    FeedParam paramP = feedContext.getParamP();
                    if (paramP != null) {
                        eventType3 = paramP.getEventType();
                    }
                    if (C780720Ud9.LIZLLL(eventType3)) {
                        FeedParam paramP2 = feedContext.getParamP();
                        if (paramP2 == null || (eventType = paramP2.getEventType()) == null) {
                            eventType = "";
                        }
                        C1675570tay c1675570tayLJI = C1675550taw.LJI(fragmentP, eventType);
                        if (c1675570tayLJI != null) {
                            if (c1675570tayLJI.Yk1(aweme)) {
                                LIZ.getClass();
                                LJJI(aweme, "tryClearFreqCountAfterBizDeletedCard v1, current aweme is consumed, do not clear", "homepage_hot");
                            } else {
                                c1675570tayLJI.g = 0;
                                c1675570tayLJI.f = 0;
                                LIZ.getClass();
                                LJJI(aweme, "clearFreqCountAfterBizDeletedCard v1", "homepage_hot");
                                return true;
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static void LJJIII(Fragment fragment, final Aweme aweme, final Integer num, final AlienCardInsertType alienCardInsertType) {
        String value;
        ConcurrentHashMap<String, C1674200tYl> concurrentHashMap = C1674180tYj.LIZ;
        if (alienCardInsertType != null) {
            value = alienCardInsertType.getValue();
        } else {
            value = null;
        }
        C1674180tYj.LIZ(aweme, value, "insert_type");
        final AlienCardTemplateViewModel alienCardTemplateViewModelLJIIL = LJIIL(fragment);
        if (alienCardTemplateViewModelLJIIL == null) {
            return;
        }
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0taY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                FeedEventCardInfo feedEventCardInfo;
                LiveData liveData = (LiveData) alienCardTemplateViewModelLJIIL.b.getValue();
                C1675320taZ c1675320taZ = new C1675320taZ();
                Aweme aweme2 = aweme;
                AlienCardInsertType alienCardInsertType2 = alienCardInsertType;
                Integer num2 = num;
                c1675320taZ.LIZIZ = aweme2;
                if (aweme2 != null && (feedEventCardInfo = aweme2.feedEventCardInfo) != null) {
                    str = feedEventCardInfo.businessId;
                } else {
                    str = null;
                }
                c1675320taZ.LIZ = str;
                c1675320taZ.LIZLLL = alienCardInsertType2;
                c1675320taZ.LIZJ = num2;
                liveData.setValue(c1675320taZ);
            }
        });
    }

    public static void LJJIIJ(final Aweme aweme, String str, String source, Fragment fragment) {
        final AlienCardTemplateViewModel alienCardTemplateViewModelLJIIL;
        Intrinsics.checkNotNullParameter(source, "source");
        if (str != null && !AlienCardTemplateDownGradeSetting.LIZ() && !AlienCardTemplateDownGradeSetting.LIZIZ(str)) {
            Set<String> set = C1675600tb1.LIZ;
            if (!C1675600tb1.LJFF(aweme) || (alienCardTemplateViewModelLJIIL = LJIIL(fragment)) == null) {
                return;
            }
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0tci
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((LiveData) alienCardTemplateViewModelLJIIL.f.getValue()).setValue(aweme);
                }
            });
        }
    }

    public final void LJIIIIZZ(final String businessId, final InterfaceC1659530tB6 feedContext, Map<String, Object> map, final InterfaceC1676670tck interfaceC1676670tck) {
        String str;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        C1674180tYj.LIZIZ(businessId, FetchV3Method.METHOD_GET);
        final String eventType = feedContext.getFeedParamP().getEventType();
        if (LJJ()) {
            C1675190taM.LJII(null, eventType, "feed_mode_error", null, businessId);
            getClass();
            LJI(interfaceC1676670tck, eventType, false, businessId, null, 100, "mode disable", null);
            return;
        }
        if (AlienCardTemplateDownGradeSetting.LIZ()) {
            C1675190taM.LJII(null, eventType, "template_downgrade", null, businessId);
            getClass();
            LJI(interfaceC1676670tck, eventType, false, businessId, null, 100, "ability disable", null);
            return;
        }
        if (AlienCardTemplateDownGradeSetting.LIZIZ(businessId)) {
            C1675190taM.LJII(null, eventType, "business_downgrade", null, businessId);
            getClass();
            LJI(interfaceC1676670tck, eventType, false, businessId, null, 100, "ability disable", null);
            return;
        }
        if (LJIL(feedContext.getFeedParamP()) && C01BN.LIZ()) {
            C1675190taM.LJII(null, eventType, "feed_card_reverse", null, businessId);
            getClass();
            LJI(interfaceC1676670tck, eventType, false, businessId, null, 12, "feed alien card reverse experiment enable", null);
            return;
        }
        if (C1011320cJb.LIZ) {
            C1675190taM.LJII(null, eventType, "low_power_downgrade", null, businessId);
            getClass();
            LJI(interfaceC1676670tck, eventType, false, businessId, null, 14, "low power degrade", null);
            return;
        }
        if (feedContext.getFragmentP() == null) {
            C1675190taM.LJII(null, eventType, "fragment_null", null, businessId);
            getClass();
            LJI(interfaceC1676670tck, eventType, false, businessId, null, 3, "feedContext.getFragmentP() is null", null);
            return;
        }
        AlienCardTemplateViewModel alienCardTemplateViewModelLJIIL = LJIIL(feedContext.getFragmentP());
        if (alienCardTemplateViewModelLJIIL == null) {
            C1675190taM.LJII(null, eventType, "viewmodel_null", null, businessId);
            getClass();
            LJI(interfaceC1676670tck, eventType, false, businessId, null, 3, "viewModel is null", null);
            return;
        }
        FeedAlienCardControlUploadParams.LJ.getClass();
        String strLIZ = C1676760tct.LIZ(feedContext, eventType, businessId);
        if (eventType == null) {
            str = "";
        } else {
            str = eventType;
        }
        alienCardTemplateViewModelLJIIL.Zk1(str, businessId, map, new InterfaceC1034670cvG() { // from class: X.0tcg
            @Override // X.InterfaceC1034670cvG
            public final void onFailure(Throwable th) {
                String message;
                C1675190taM.LJII(null, eventType, "request_error", null, businessId);
                AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
                InterfaceC1676670tck interfaceC1676670tck2 = interfaceC1676670tck;
                String str2 = eventType;
                String str3 = businessId;
                if (th == null || (message = th.getMessage()) == null) {
                    message = "request failure";
                }
                alienCardTemplateManager.getClass();
                AlienCardTemplateManager.LJI(interfaceC1676670tck2, str2, false, str3, null, 5, message, null);
                ConcurrentHashMap<String, C1674200tYl> concurrentHashMap = C1674180tYj.LIZ;
                C1674180tYj.LIZLLL(businessId, FetchV3Method.METHOD_GET);
            }

            @Override // X.InterfaceC1034670cvG
            public final void LIZ(AlienCardFetchResponse alienCardFetchResponse) throws JSONException {
                Aweme aweme;
                LogPbBean logPb;
                String strLJJLIIIJLJLI;
                LogPbBean logPb2;
                LogPbBean logPb3;
                List<Aweme> awemeList;
                String imprId = null;
                if (alienCardFetchResponse != null && (awemeList = alienCardFetchResponse.getAwemeList()) != null) {
                    aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemeList);
                } else {
                    aweme = null;
                }
                AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
                String str2 = eventType;
                if (alienCardFetchResponse != null) {
                    logPb = alienCardFetchResponse.getLogPb();
                } else {
                    logPb = null;
                }
                Fragment fragmentP = feedContext.getFragmentP();
                alienCardTemplateManager.getClass();
                AlienCardTemplateManager.LJIILLIIL(aweme, str2, logPb, "feedcard", fragmentP, null);
                ConcurrentHashMap<String, C1674200tYl> concurrentHashMap = C1674180tYj.LIZ;
                C1674180tYj.LIZLLL(businessId, FetchV3Method.METHOD_GET);
                if (alienCardFetchResponse != null) {
                    strLJJLIIIJLJLI = alienCardFetchResponse.LJJLIIIJLJLI();
                } else {
                    strLJJLIIIJLJLI = null;
                }
                if (!Intrinsics.areEqual(strLJJLIIIJLJLI, businessId)) {
                    String str3 = eventType;
                    if (alienCardFetchResponse != null && (logPb3 = alienCardFetchResponse.getLogPb()) != null) {
                        imprId = logPb3.getImprId();
                    }
                    C1675190taM.LJII(aweme, str3, "response_bid_error", imprId, businessId);
                    InterfaceC1676670tck interfaceC1676670tck2 = interfaceC1676670tck;
                    String str4 = eventType;
                    String str5 = businessId;
                    alienCardTemplateManager.getClass();
                    AlienCardTemplateManager.LJI(interfaceC1676670tck2, str4, false, str5, null, 8, "request business id is not correct", null);
                    return;
                }
                if (aweme == null) {
                    String str6 = eventType;
                    if (alienCardFetchResponse != null && (logPb2 = alienCardFetchResponse.getLogPb()) != null) {
                        imprId = logPb2.getImprId();
                    }
                    C1675190taM.LJII(aweme, str6, "response_aweme_null", imprId, businessId);
                    AlienCardTemplateManager.LJI(interfaceC1676670tck, eventType, false, businessId, null, 6, "request aweme list is null or empty", alienCardFetchResponse);
                    return;
                }
                AlienCardTemplateManager.LJJIIJZLJL(aweme);
                C1110170et2 c1110170et2 = new C1110170et2();
                c1110170et2.LIZJ = alienCardFetchResponse;
                if (alienCardFetchResponse != null) {
                    alienCardFetchResponse.setAwemeList(CollectionsKt__CollectionsJVMKt.listOf(aweme));
                }
                c1110170et2.LIZ = 1;
                AlienCardTemplateManager.LJI(interfaceC1676670tck, eventType, true, businessId, c1110170et2, 1, c1110170et2.LIZIZ, c1110170et2.LIZJ);
            }
        }, strLIZ);
        C1675190taM.LJI(businessId, feedContext.getFeedParamP().getEventType());
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(int r10, java.lang.String r11, java.lang.String r12, X.C1030540cob r13, X.InterfaceC1676680tcl r14) {
        /*
            r9 = this;
            r1 = -2
            if (r10 == r1) goto L47
            r0 = -1
            if (r10 == r0) goto L43
            java.lang.String r7 = "param error"
            if (r10 != r1) goto L45
        La:
            r6 = 2
        Lb:
            X.0tch r5 = new X.0tch
            r2 = 0
            if (r13 == 0) goto L3f
            com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse r0 = r13.LIZJ
            if (r0 == 0) goto L3f
            java.util.List r0 = r0.getAwemeList()
            if (r0 == 0) goto L3f
            java.lang.Object r1 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
        L20:
            com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse r0 = r13.LIZJ
            if (r0 == 0) goto L2e
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r0.getLogPb()
            if (r0 == 0) goto L2e
            java.lang.String r2 = r0.getImprId()
        L2e:
            r0 = 4
            r5.<init>(r0, r1, r2)
            r4 = 0
            r2 = 0
            r9.getClass()
            r0 = r14
            r3 = r12
            r1 = r11
            r8 = r4
            LJIIZILJ(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return
        L3f:
            r1 = r2
            if (r13 == 0) goto L2e
            goto L20
        L43:
            java.lang.String r7 = "offset is not allow below 0"
        L45:
            r6 = 3
            goto Lb
        L47:
            java.lang.String r7 = "insert index out of awemeList.size"
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager.LJIILL(int, java.lang.String, java.lang.String, X.0cob, X.0tcl):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0064 A[PHI: r8
      0x0064: PHI (r8v3 java.lang.String) = (r8v1 java.lang.String), (r8v4 java.lang.String) binds: [B:27:0x0062, B:25:0x005e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIILIIL(java.lang.String r7, X.C1030540cob r8, X.InterfaceC1659530tB6 r9, com.ss.android.ugc.aweme.feed.model.Aweme r10, int r11, X.InterfaceC1676680tcl r12) throws org.json.JSONException {
        /*
            r5 = r8
            if (r5 == 0) goto Lb
            com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager r0 = com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager.LIZ
            r0.getClass()
            LJJIIJZLJL(r10)
        Lb:
            boolean r0 = X.C1021250cZc.LIZ(r10)
            r4 = r7
            if (r0 == 0) goto L1b
            androidx.fragment.app.Fragment r1 = r9.getFragmentP()
            java.lang.String r0 = "Framework Insert"
            LJJIIJ(r10, r4, r0, r1)
        L1b:
            if (r5 != 0) goto L71
            com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardInsertType r2 = com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardInsertType.LOCAL_INSERT
        L1f:
            X.C1674180tYj.LIZJ(r10)
            androidx.fragment.app.Fragment r1 = r9.getFragmentP()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r11)
            LJJIII(r1, r10, r0, r2)
            if (r5 == 0) goto L3a
            com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse r1 = r5.LIZJ
            if (r1 == 0) goto L3a
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r10)
            r1.setAwemeList(r0)
        L3a:
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r9.getFeedParamP()
            java.lang.String r2 = r0.getEventType()
            X.0tch r6 = new X.0tch
            r9 = 0
            if (r5 == 0) goto L6f
            com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse r0 = r5.LIZJ
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.feed.model.LogPbBean r0 = r0.getLogPb()
            if (r0 == 0) goto L6f
            java.lang.String r1 = r0.getImprId()
        L55:
            r0 = 4
            r6.<init>(r0, r10, r1)
            r3 = 1
            if (r5 == 0) goto L60
            java.lang.String r8 = r5.LIZIZ
            if (r8 != 0) goto L64
        L60:
            java.lang.String r8 = ""
            if (r5 == 0) goto L66
        L64:
            com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse r9 = r5.LIZJ
        L66:
            r1 = r12
            r7 = r3
            LJIIZILJ(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            X.C1674180tYj.LJ(r10)
            return
        L6f:
            r1 = r9
            goto L55
        L71:
            com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardInsertType r2 = com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardInsertType.FETCH_AND_INSERT
            goto L1f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardTemplateManager.LJIILIIL(java.lang.String, X.0cob, X.0tB6, com.ss.android.ugc.aweme.feed.model.Aweme, int, X.0tcl):void");
    }

    public final void LJIILJJIL(String str, C1030540cob c1030540cob, InterfaceC1659530tB6 interfaceC1659530tB6, Aweme aweme, int i, InterfaceC1676680tcl interfaceC1676680tcl) throws JSONException {
        String imprId;
        AlienCardFetchResponse alienCardFetchResponse;
        LogPbBean logPb;
        String eventType = interfaceC1659530tB6.getFeedParamP().getEventType();
        if (c1030540cob != null && (alienCardFetchResponse = c1030540cob.LIZJ) != null && (logPb = alienCardFetchResponse.getLogPb()) != null) {
            imprId = logPb.getImprId();
        } else {
            imprId = null;
        }
        InsertResult insertResultLJIIJJI = interfaceC1659530tB6.feedDataContext().LJIIJJI("alien_card", aweme, i);
        if (insertResultLJIIJJI != null && insertResultLJIIJJI.getStatusCode() != 0) {
            if (insertResultLJIIJJI.getStatusCode() == 1) {
                C1676640tch c1676640tch = new C1676640tch(aweme, imprId, true);
                String str2 = insertResultLJIIJJI.LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str2, "getStatusMsg(...)");
                getClass();
                LJIIZILJ(interfaceC1676680tcl, eventType, false, str, c1030540cob, c1676640tch, 4, str2, null);
                return;
            }
            C1676640tch c1676640tch2 = new C1676640tch(4, aweme, imprId);
            getClass();
            LJIIZILJ(interfaceC1676680tcl, eventType, false, str, c1030540cob, c1676640tch2, 101, "insert failure", null);
            return;
        }
        LJIILIIL(str, c1030540cob, interfaceC1659530tB6, aweme, i, interfaceC1676680tcl);
    }

    public static void LJIILLIIL(final Aweme aweme, String str, LogPbBean logPbBean, String cardSource, Fragment fragment, Integer num) throws JSONException {
        FeedEventCardInfo feedEventCardInfo;
        String aid;
        String aid2;
        String str2;
        Object objCreateFailure;
        FeedCardTemplateInfo feedCardTemplateInfo;
        FeedCardEventTrackInfo feedCardEventTrackInfo;
        FeedCardTemplateInfo feedCardTemplateInfo2;
        FeedCardEventTrackInfo feedCardEventTrackInfo2;
        FeedEventCardClientData feedEventCardClientData;
        String imprId;
        String aid3;
        String str3;
        Boolean boolValueOf;
        Integer numValueOf;
        String str4;
        FeedEventCardInfo feedEventCardInfo2;
        FeedEventCardInfo feedEventCardInfo3;
        FeedCardTemplateInfo feedCardTemplateInfo3;
        FeedCardEventPushConfig feedCardEventPushConfig;
        FeedEventCardInfo feedEventCardInfo4;
        FeedCardTemplateInfo feedCardTemplateInfo4;
        Intrinsics.checkNotNullParameter(cardSource, "cardSource");
        if (aweme != null) {
            feedEventCardInfo = aweme.feedEventCardInfo;
        } else {
            feedEventCardInfo = null;
        }
        if (feedEventCardInfo != null) {
            if (logPbBean != null) {
                imprId = logPbBean.getImprId();
            } else {
                imprId = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C1675190taM.LIZIZ(eventMapBuilderNewBuilder, aweme);
            if (aweme != null) {
                aid3 = aweme.getAid();
            } else {
                aid3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid3);
            if (aweme != null && (feedEventCardInfo4 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo4 = feedEventCardInfo4.feedCardTemplate) != null) {
                str3 = feedCardTemplateInfo4.feedCardUuid;
            } else {
                str3 = null;
            }
            eventMapBuilderNewBuilder.appendParam("feed_card_uuid", str3);
            if (aweme != null && (feedEventCardInfo3 = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo3 = feedEventCardInfo3.feedCardTemplate) != null && (feedCardEventPushConfig = feedCardTemplateInfo3.eventPushConfig) != null) {
                boolValueOf = Boolean.valueOf(feedCardEventPushConfig.enable);
            } else {
                boolValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("is_bytelink_subscribe", boolValueOf);
            if (aweme != null) {
                numValueOf = Integer.valueOf(aweme.getAwemeType());
            } else {
                numValueOf = null;
            }
            eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            if (aweme != null && (feedEventCardInfo2 = aweme.feedEventCardInfo) != null) {
                str4 = feedEventCardInfo2.schema;
            } else {
                str4 = null;
            }
            eventMapBuilderNewBuilder.appendParam("schema", str4);
            eventMapBuilderNewBuilder.appendParam("impr_id", imprId);
            Set<String> set = C1675600tb1.LIZ;
            eventMapBuilderNewBuilder.appendParam("main_card_type", C1675600tb1.LIZIZ(aweme));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("feedbullet_get_card", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "com.ss.android.ugc.aweme.feed.alien_card.template.util.AlienCardTemplateTrackerKt", "trackFeedBulletGetCard", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        }
        Set<String> set2 = C1675600tb1.LIZ;
        if (C1675600tb1.LJ(aweme)) {
            C1674180tYj.LIZ(aweme, cardSource, "source");
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            C1674180tYj.LIZ(aweme, aid, "group_id");
            C1674180tYj.LIZ(aweme, str, "enter_from");
            if (aweme != null) {
                aweme.logPb = logPbBean;
                aweme.alienCardSource = cardSource;
                FeedEventCardInfo feedEventCardInfo5 = aweme.feedEventCardInfo;
                if (feedEventCardInfo5 != null && (feedEventCardClientData = feedEventCardInfo5.clientData) != null) {
                    feedEventCardClientData.setContainerType(3);
                }
                VideoControl videoControl = aweme.getVideoControl();
                if (videoControl != null) {
                    videoControl.showProgressBar = 0;
                }
            }
            if (num != null) {
                num.intValue();
                AlienCardTemplateManager alienCardTemplateManager = LIZ;
                int iIntValue = num.intValue() + 1;
                alienCardTemplateManager.getClass();
                if (aweme != null && (aid2 = aweme.getAid()) != null) {
                    AlienCardTemplateIdxManager alienCardTemplateIdxManager = AlienCardTemplateIdxManager.LIZ;
                    int i = LJIILJJIL;
                    int i2 = LJIILIIL;
                    alienCardTemplateIdxManager.getClass();
                    String aid4 = aweme.getAid();
                    if (aid4 != null) {
                        FeedEventCardInfo feedEventCardInfo6 = aweme.feedEventCardInfo;
                        if (feedEventCardInfo6 == null || (feedCardTemplateInfo2 = feedEventCardInfo6.feedCardTemplate) == null || (feedCardEventTrackInfo2 = feedCardTemplateInfo2.eventTrack) == null || (str2 = feedCardEventTrackInfo2.businessInfo) == null) {
                            str2 = "{}";
                        }
                        try {
                            objCreateFailure = new JSONObject(str2);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ali.tem.uti.ali6", "puali3cartemi", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        JSONObject jSONObject = (JSONObject) objCreateFailure;
                        if (jSONObject == null) {
                            jSONObject = new JSONObject();
                        }
                        jSONObject.put("main_location_id_global", String.valueOf(i));
                        jSONObject.put("main_location_id", String.valueOf(i2));
                        jSONObject.put("main_location_rnk", String.valueOf(iIntValue));
                        AlienCardTemplateIdxManager.LIZIZ.put(aid4, new C899003Wn(aid4, str2, jSONObject));
                        FeedEventCardInfo feedEventCardInfo7 = aweme.feedEventCardInfo;
                        if (feedEventCardInfo7 != null && (feedCardTemplateInfo = feedEventCardInfo7.feedCardTemplate) != null && (feedCardEventTrackInfo = feedCardTemplateInfo.eventTrack) != null) {
                            feedCardEventTrackInfo.businessInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                        }
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("recordInfoOnGetCard: aid: ");
                    sb.append(aid2);
                    sb.append(", itemIdx: ");
                    sb.append(iIntValue);
                    sb.append(", globalFeedBatchTimes: ");
                    sb.append(LJIILJJIL);
                    sb.append(", feedBatchTimes: ");
                    sb.append(LJIILIIL);
                    String strRelease = StringBuilderCache.release(sb);
                    alienCardTemplateManager.getClass();
                    LJJI(null, strRelease, "homepage_hot");
                }
            }
            C1675190taM.LJIIIZ(aweme, str);
            final AlienCardTemplateViewModel alienCardTemplateViewModelLJIIL = LJIIL(fragment);
            if (alienCardTemplateViewModelLJIIL != null) {
                ThreadUtils.LIZIZ(new Runnable() { // from class: X.0tab
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str5;
                        FeedEventCardInfo feedEventCardInfo8;
                        LiveData liveData = (LiveData) alienCardTemplateViewModelLJIIL.a.getValue();
                        C1675320taZ c1675320taZ = new C1675320taZ();
                        Aweme aweme2 = aweme;
                        c1675320taZ.LIZIZ = aweme2;
                        if (aweme2 != null && (feedEventCardInfo8 = aweme2.feedEventCardInfo) != null) {
                            str5 = feedEventCardInfo8.businessId;
                        } else {
                            str5 = null;
                        }
                        c1675320taZ.LIZ = str5;
                        liveData.setValue(c1675320taZ);
                    }
                });
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onGetCard: ");
            sb2.append(cardSource);
            LJJI(aweme, StringBuilderCache.release(sb2), str);
        }
    }

    public final void LJIJI(String businessId, Aweme aweme, int i, InterfaceC1659530tB6 feedContext, InterfaceC1676680tcl interfaceC1676680tcl, Function0<Boolean> function0) throws JSONException {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        String eventType = feedContext.getFeedParamP().getEventType();
        int i2 = 6;
        String str = null;
        if (!AlienCardTemplateDownGradeSetting.LIZ() && !AlienCardTemplateDownGradeSetting.LIZIZ(businessId)) {
            if (LJIL(feedContext.getFeedParamP()) && C01BN.LIZ()) {
                C1676640tch c1676640tch = new C1676640tch(i2, aweme, str);
                getClass();
                LJIIZILJ(interfaceC1676680tcl, eventType, false, businessId, null, c1676640tch, 12, "feed alien card reverse experiment enable", null);
                return;
            }
            if (C1011320cJb.LIZ) {
                C1676640tch c1676640tch2 = new C1676640tch(i2, aweme, str);
                getClass();
                LJIIZILJ(interfaceC1676680tcl, eventType, false, businessId, null, c1676640tch2, 14, "low power degrade", null);
                return;
            }
            if (feedContext.getFragmentP() == null) {
                C1676640tch c1676640tch3 = new C1676640tch(i2, aweme, str);
                getClass();
                LJIIZILJ(interfaceC1676680tcl, eventType, false, businessId, null, c1676640tch3, 3, "feedContext.getFragmentP() is null", null);
                return;
            }
            if (aweme != null && LJIJJLI(aweme)) {
                List<Aweme> listV3 = feedContext.feedDataContext().v3();
                if (i >= 0 && i <= listV3.size()) {
                    if (function0 != null && !function0.invoke().booleanValue()) {
                        C1676640tch c1676640tch4 = new C1676640tch(i2, aweme, str);
                        getClass();
                        LJIIZILJ(interfaceC1676680tcl, eventType, false, businessId, null, c1676640tch4, 11, "insert cancel by business", null);
                        return;
                    }
                    C1674180tYj.LIZJ(aweme);
                    String aid = aweme.getAid();
                    int currentPosition = i - feedContext.feedDataContext().getCurrentPosition();
                    if (aid != null) {
                        LJIIJJI.put(aid, Integer.valueOf(currentPosition));
                    }
                    if (LJIL(feedContext.getFeedParamP())) {
                        LJIILJJIL(businessId, null, feedContext, aweme, i, interfaceC1676680tcl);
                    } else {
                        feedContext.feedDataContext().LJIILL("alien_card_insert_card", aweme, i);
                        LJIILIIL(businessId, null, feedContext, aweme, i, interfaceC1676680tcl);
                    }
                    C1674180tYj.LJ(aweme);
                    return;
                }
                C1676640tch c1676640tch5 = new C1676640tch(i2, aweme, str);
                getClass();
                LJIIZILJ(interfaceC1676680tcl, eventType, false, businessId, null, c1676640tch5, 2, "insert index out of bounds", null);
                return;
            }
            C1676640tch c1676640tch6 = new C1676640tch(i2, aweme, str);
            getClass();
            LJIIZILJ(interfaceC1676680tcl, eventType, false, businessId, null, c1676640tch6, 3, "aweme data is unavailable", null);
            return;
        }
        C1676640tch c1676640tch7 = new C1676640tch(i2, aweme, str);
        getClass();
        LJIIZILJ(interfaceC1676680tcl, eventType, false, businessId, null, c1676640tch7, 100, "ability disable", null);
    }

    public final void LJ(final String businessId, final int i, final int i2, final InterfaceC1659530tB6 feedContext, Map<String, Object> map, final InterfaceC1676680tcl interfaceC1676680tcl, final Function0<Boolean> function0) {
        Integer numValueOf;
        String str;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        C1674180tYj.LIZIZ(businessId, FetchV3Method.METHOD_GET);
        final String eventType = feedContext.getFeedParamP().getEventType();
        if (LJJ()) {
            getClass();
            LJIIZILJ(interfaceC1676680tcl, eventType, false, businessId, null, null, 100, "mode disable", null);
            return;
        }
        if (!AlienCardTemplateDownGradeSetting.LIZ() && !AlienCardTemplateDownGradeSetting.LIZIZ(businessId)) {
            C1676690tcm c1676690tcmLJIIJ = LJIIJ(feedContext.getFragmentP(), businessId);
            if (c1676690tcmLJIIJ != null) {
                if (c1676690tcmLJIIJ.LIZ) {
                    getClass();
                    LJIIZILJ(interfaceC1676680tcl, eventType, false, businessId, null, null, 9, "lock failure", null);
                    return;
                }
            } else {
                c1676690tcmLJIIJ = new C1676690tcm();
            }
            c1676690tcmLJIIJ.LIZ = true;
            c1676690tcmLJIIJ.LIZIZ = false;
            Fragment fragmentP = feedContext.getFragmentP();
            if (fragmentP != null) {
                numValueOf = Integer.valueOf(fragmentP.hashCode());
            } else {
                numValueOf = null;
            }
            Map<Integer, Map<String, C1676690tcm>> map2 = LJI;
            Map<String, C1676690tcm> linkedHashMap = (Map) ((LinkedHashMap) map2).get(numValueOf);
            if (linkedHashMap == null) {
                linkedHashMap = new LinkedHashMap<>();
            }
            linkedHashMap.put(businessId, c1676690tcmLJIIJ);
            map2.put(numValueOf, linkedHashMap);
            String eventType2 = feedContext.getFeedParamP().getEventType();
            if (LJIL(feedContext.getFeedParamP()) && C01BN.LIZ()) {
                getClass();
                LJIIZILJ(interfaceC1676680tcl, eventType2, false, businessId, null, null, 12, "feed alien card reverse experiment enable", null);
            } else if (C1011320cJb.LIZ) {
                getClass();
                LJIIZILJ(interfaceC1676680tcl, eventType2, false, businessId, null, null, 14, "low power degrade", null);
            } else if (feedContext.getFragmentP() == null) {
                getClass();
                LJIIZILJ(interfaceC1676680tcl, eventType2, false, businessId, null, null, 3, "feedContext.getFragmentP() is null", null);
            } else {
                int iLJIIJJI = LJIIJJI(i, i2, feedContext);
                if (iLJIIJJI < 0) {
                    LJIILL(iLJIIJJI, eventType2, businessId, null, interfaceC1676680tcl);
                } else {
                    AlienCardTemplateViewModel alienCardTemplateViewModelLJIIL = LJIIL(feedContext.getFragmentP());
                    if (alienCardTemplateViewModelLJIIL == null) {
                        getClass();
                        LJIIZILJ(interfaceC1676680tcl, eventType, false, businessId, null, null, 3, "get viewModel is null", null);
                        C1676690tcm c1676690tcmLJIIJ2 = LJIIJ(feedContext.getFragmentP(), businessId);
                        if (c1676690tcmLJIIJ2 != null) {
                            c1676690tcmLJIIJ2.LIZ = false;
                            return;
                        }
                        return;
                    }
                    FeedAlienCardControlUploadParams.LJ.getClass();
                    String strLIZ = C1676760tct.LIZ(feedContext, eventType, businessId);
                    if (eventType == null) {
                        str = "";
                    } else {
                        str = eventType;
                    }
                    alienCardTemplateViewModelLJIIL.Zk1(str, businessId, map, new InterfaceC1034670cvG() { // from class: X.0tcf
                        @Override // X.InterfaceC1034670cvG
                        public final void onFailure(Throwable th) {
                            String message;
                            AlienCardTemplateManager alienCardTemplateManager = AlienCardTemplateManager.LIZ;
                            InterfaceC1676680tcl interfaceC1676680tcl2 = interfaceC1676680tcl;
                            String str2 = eventType;
                            String str3 = businessId;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("request failure, ");
                            if (th != null) {
                                message = th.getMessage();
                            } else {
                                message = null;
                            }
                            sb.append(message);
                            String strRelease = StringBuilderCache.release(sb);
                            alienCardTemplateManager.getClass();
                            AlienCardTemplateManager.LJIIZILJ(interfaceC1676680tcl2, str2, false, str3, null, null, 5, strRelease, null);
                            C1676690tcm c1676690tcmLJIIJ3 = AlienCardTemplateManager.LJIIJ(feedContext.getFragmentP(), businessId);
                            if (c1676690tcmLJIIJ3 != null) {
                                c1676690tcmLJIIJ3.LIZ = false;
                            }
                            ConcurrentHashMap<String, C1674200tYl> concurrentHashMap = C1674180tYj.LIZ;
                            C1674180tYj.LIZLLL(businessId, FetchV3Method.METHOD_GET);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
                        @Override // X.InterfaceC1034670cvG
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void LIZ(com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse r25) throws org.json.JSONException {
                            /*
                                Method dump skipped, instructions count: 522
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C1676620tcf.LIZ(com.ss.android.ugc.aweme.feed.alien_card.template.AlienCardFetchResponse):void");
                        }
                    }, strLIZ);
                    C1675190taM.LJI(businessId, feedContext.getFeedParamP().getEventType());
                    return;
                }
            }
            C1676690tcm c1676690tcmLJIIJ3 = LJIIJ(feedContext.getFragmentP(), businessId);
            if (c1676690tcmLJIIJ3 != null) {
                c1676690tcmLJIIJ3.LIZ = false;
                return;
            }
            return;
        }
        getClass();
        LJIIZILJ(interfaceC1676680tcl, eventType, false, businessId, null, null, 100, "ability disable", null);
    }

    public static void LJI(InterfaceC1676670tck interfaceC1676670tck, String str, boolean z, String str2, C1110170et2 c1110170et2, int i, String str3, AlienCardFetchResponse alienCardFetchResponse) {
        String str4;
        Aweme aweme;
        List<Aweme> awemeList;
        if (c1110170et2 == null) {
            c1110170et2 = new C1110170et2();
        }
        c1110170et2.LIZ = i;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c1110170et2.LIZIZ = str3;
        c1110170et2.LIZJ = alienCardFetchResponse;
        if (z) {
            if (interfaceC1676670tck != null) {
                interfaceC1676670tck.LIZ(c1110170et2);
            }
        } else if (interfaceC1676670tck != null) {
            interfaceC1676670tck.LIZIZ(c1110170et2);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetch ");
        if (z) {
            str4 = "success";
        } else {
            str4 = "failure";
        }
        sb.append(str4);
        sb.append(", from:");
        sb.append(str2);
        sb.append(", state:");
        sb.append(c1110170et2.LIZ);
        sb.append(", message:");
        sb.append(c1110170et2.LIZIZ);
        String strRelease = StringBuilderCache.release(sb);
        AlienCardFetchResponse alienCardFetchResponse2 = c1110170et2.LIZJ;
        if (alienCardFetchResponse2 != null && (awemeList = alienCardFetchResponse2.getAwemeList()) != null) {
            aweme = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemeList);
        } else {
            aweme = null;
        }
        LJJI(aweme, strRelease, str);
    }

    public static void LJIIZILJ(InterfaceC1676680tcl interfaceC1676680tcl, String str, boolean z, String str2, C1030540cob c1030540cob, C1676640tch c1676640tch, int i, String str3, AlienCardFetchResponse alienCardFetchResponse) {
        Aweme aweme;
        String str4;
        String str5;
        List<Aweme> awemeList;
        if (c1030540cob == null) {
            c1030540cob = new C1030540cob();
        }
        c1030540cob.LIZ = i;
        Intrinsics.checkNotNullParameter(str3, "<set-?>");
        c1030540cob.LIZIZ = str3;
        c1030540cob.LIZJ = alienCardFetchResponse;
        Aweme aweme2 = null;
        if (z) {
            if (interfaceC1676680tcl != null) {
                interfaceC1676680tcl.LIZ(c1030540cob);
            }
        } else {
            if (interfaceC1676680tcl != null) {
                interfaceC1676680tcl.LJIIIIZZ(c1030540cob);
            }
            if (c1676640tch != null) {
                if (!c1676640tch.LIZJ) {
                    aweme = c1676640tch.LIZ;
                }
            } else {
                aweme = null;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insert_type_");
            sb.append(i);
            String strRelease = StringBuilderCache.release(sb);
            if (c1676640tch != null) {
                str4 = c1676640tch.LIZIZ;
            } else {
                str4 = null;
            }
            C1675190taM.LJII(aweme, str, strRelease, str4, str2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("insert ");
        if (z) {
            str5 = "success";
        } else {
            str5 = "failure";
        }
        sb2.append(str5);
        sb2.append(", from:");
        sb2.append(str2);
        sb2.append(", state:");
        sb2.append(c1030540cob.LIZ);
        sb2.append(", message:");
        sb2.append(c1030540cob.LIZIZ);
        String strRelease2 = StringBuilderCache.release(sb2);
        AlienCardFetchResponse alienCardFetchResponse2 = c1030540cob.LIZJ;
        if (alienCardFetchResponse2 != null && (awemeList = alienCardFetchResponse2.getAwemeList()) != null) {
            aweme2 = (Aweme) CollectionsKt___CollectionsKt.firstOrNull((List) awemeList);
        }
        LJJI(aweme2, strRelease2, str);
    }
}
