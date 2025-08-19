package com.ss.android.ugc.aweme.feed.bottombar.provider;

import X.AnonymousClass0958;
import X.C03UU;
import X.C1025120cfr;
import X.C1080210e6i;
import X.C1502605nh;
import X.C1690690tzM;
import X.C1700060uET;
import X.C19MP;
import X.C19N9;
import X.C19ND;
import X.C19NE;
import X.C19NJ;
import X.C19NM;
import X.C19NR;
import X.C19NX;
import X.C803370VWq;
import X.C8298035x;
import X.C931360aEd;
import X.InterfaceC1502805nj;
import X.InterfaceC1659530tB6;
import X.InterfaceC1701670uH4;
import Y.ACallableS431S0100000_44;
import Y.AConsumerS128S0100000_41;
import Y.AObserverS382S0200000_1;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.appjump.AppJumpEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.diversion.api.IDiversionAppService;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.experiment.XiGuaRelatedVideoBarDiversionExperiment;
import com.ss.android.ugc.aweme.feed.experiment.XiguaDialogCancelableSettings;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomXiGuaRelativeVideoPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionCacheHelper;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaDiversionHelper;
import com.ss.android.ugc.aweme.feed.recommend.util.XiGuaMiddleRelativeVideoHelper;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.miniapp_api.settings.TmaMpShowConfigSettings;
import com.ss.android.ugc.aweme.utils.GsonHolder;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.RelatedVideoStruct;
import com.ss.ugc.aweme.XiguaRelatedBarStruct;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class FeedBottomXiGuaRelativeBarProvider implements IBottomBarProvider, C19MP, ByteXGenericLifecycleObserver {
    public static volatile FeedBottomXiGuaRelativeBarProvider h;
    public boolean a;
    public C1700060uET b;
    public View c;
    public VideoItemParams d;
    public XiguaRelatedBarStruct e;
    public final boolean f;
    public boolean g;

    public static FeedBottomXiGuaRelativeBarProvider LJJIIJZLJL() {
        if (h == null) {
            synchronized (FeedBottomXiGuaRelativeBarProvider.class) {
                if (h == null) {
                    h = new FeedBottomXiGuaRelativeBarProvider();
                }
            }
        }
        return h;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPause() {
        this.a = true;
    }

    @Override // X.C19MP
    public final void LJIIIZ(int i, Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final List<String> LJIILJJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIJJLI() {
        return "xigua";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIIIZZ() {
        return C1080210e6i.LIZJ();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        if (this.a && TmaMpShowConfigSettings.canReportMpShow()) {
            Task.call(new ACallableS431S0100000_44(this, 2), MobClickHelper.getExecutorService());
        }
        LJJIJLIJ(this.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Boolean] */
    public FeedBottomXiGuaRelativeBarProvider() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        this.f = ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    public final XiGuaMiddleRelativeVideoHelper LJJIIZI() {
        InterfaceC1659530tB6 interfaceC1659530tB6;
        Context contextP;
        String nameValue;
        VideoItemParams videoItemParams = this.d;
        String eventType = null;
        if (videoItemParams == null || (interfaceC1659530tB6 = videoItemParams.mFeedContext) == null || (contextP = interfaceC1659530tB6.getContextP()) == null) {
            return null;
        }
        VideoItemParams videoItemParams2 = this.d;
        if (videoItemParams2 != null) {
            eventType = videoItemParams2.getEventType();
        }
        if (XiGuaRelatedVideoBarDiversionExperiment.LIZ()) {
            nameValue = "related_video";
        } else {
            nameValue = BottomBarName.RELATED_XIGUA.getNameValue();
        }
        return new XiGuaMiddleRelativeVideoHelper(eventType, contextP, "bottom_bar", nameValue);
    }

    public final void LJJIJ() {
        String str;
        String eventType;
        InterfaceC1659530tB6 interfaceC1659530tB6;
        String host;
        Context contextP;
        InterfaceC1659530tB6 interfaceC1659530tB62;
        FeedBottomXiGuaRelativeVideoPresenter.x.getClass();
        FeedBottomXiGuaRelativeVideoPresenter.Companion.LJIILL(false);
        XiguaRelatedBarStruct xiguaRelatedBarStruct = this.e;
        if (xiguaRelatedBarStruct != null && (str = xiguaRelatedBarStruct.openUrl) != null) {
            Uri uri = Uri.parse(str);
            Context contextP2 = null;
            Aweme aweme = null;
            contextP2 = null;
            if (uri != null && (host = uri.getHost()) != null && StringsKt__StringsJVMKt.startsWith$default(host, "microapp", false, 2, null)) {
                VideoItemParams videoItemParams = this.d;
                if (videoItemParams != null && (interfaceC1659530tB62 = videoItemParams.mFeedContext) != null) {
                    contextP = interfaceC1659530tB62.getContextP();
                } else {
                    contextP = null;
                }
                VideoItemParams videoItemParams2 = this.d;
                if (videoItemParams2 != null) {
                    aweme = videoItemParams2.getAweme();
                }
                SmartRouter.buildRoute(contextP, FeedBottomXiGuaRelativeVideoPresenter.Companion.LIZIZ(aweme, this.d, str)).open();
                return;
            }
            VideoItemParams videoItemParams3 = this.d;
            if (videoItemParams3 != null) {
                eventType = videoItemParams3.getEventType();
            } else {
                eventType = null;
            }
            String strLIZ = AnonymousClass0958.LIZ(str, "microapp_enter_from", eventType);
            VideoItemParams videoItemParams4 = this.d;
            if (videoItemParams4 != null && (interfaceC1659530tB6 = videoItemParams4.mFeedContext) != null) {
                contextP2 = interfaceC1659530tB6.getContextP();
            }
            SmartRouter.buildRoute(contextP2, strLIZ).open();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIIJI() {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomXiGuaRelativeBarProvider.LJJIJIIJI():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LIZIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJI(BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LJ(bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIILIIL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return false;
    }

    public static long LJJIIZ(Aweme aweme) {
        Integer num;
        int iIntValue;
        if (aweme != null && (num = aweme.duration) != null && (iIntValue = num.intValue()) > 0) {
            return (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 100) / iIntValue;
        }
        return 0L;
    }

    public final HashMap<String, String> LJJIJIL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        HashMap<String, String> map = new HashMap<>();
        Lazy lazy = XiGuaDiversionHelper.LIZ;
        if (XiGuaDiversionHelper.LIZIZ(this.e)) {
            map.put("if_kuaduan", ProfileManager.VERSION);
        }
        return map;
    }

    public final HashMap<String, String> LJJIIJ(VideoItemParams videoItemParams) {
        boolean zLIZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        HashMap<String, String> map = new HashMap<>();
        Lazy lazy = XiGuaDiversionHelper.LIZ;
        Aweme aweme = videoItemParams.getAweme();
        XiguaRelatedBarStruct xiguaRelatedBarStruct = this.e;
        if (aweme != null) {
            if (xiguaRelatedBarStruct != null) {
                zLIZ = XiGuaDiversionHelper.LIZIZ(xiguaRelatedBarStruct);
            } else {
                RelatedVideoStruct relatedVideoStruct = aweme.relatedVideo;
                if (relatedVideoStruct != null) {
                    zLIZ = XiGuaDiversionHelper.LIZ(relatedVideoStruct);
                }
            }
            if (zLIZ) {
                map.put("if_kuaduan", ProfileManager.VERSION);
            }
        }
        return map;
    }

    @Override // X.C19MP
    public final void LJIIZILJ(Aweme aweme) {
        long currentPosition;
        Aweme aweme2;
        Integer num;
        int iIntValue;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        VideoItemParams videoItemParams = this.d;
        if (videoItemParams != null && (aweme2 = videoItemParams.getAweme()) != null && (num = aweme2.duration) != null && (iIntValue = num.intValue()) > 0) {
            currentPosition = (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 100) / iIntValue;
        } else {
            currentPosition = 0;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJII(eventMapBuilderNewBuilder, this.d);
        eventMapBuilderNewBuilder.appendParam("duration", ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition());
        eventMapBuilderNewBuilder.appendParam("percent", currentPosition);
        FeedBottomXiGuaRelativeVideoPresenter.x.getClass();
        eventMapBuilderNewBuilder.appendParam("open_state", FeedBottomXiGuaRelativeVideoPresenter.Companion.LJIIIIZZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("go_xigua_popup_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomXiGuaRelativeBarProvider", "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomXiGuaRelativeBarProvider", "reportDialogShow", "()V", "0");
        XiGuaMiddleRelativeVideoHelper xiGuaMiddleRelativeVideoHelperLJJIIZI = LJJIIZI();
        if (xiGuaMiddleRelativeVideoHelperLJJIIZI != null) {
            xiGuaMiddleRelativeVideoHelperLJJIIZI.LIZJ(aweme);
        }
    }

    public final void LJJIJLIJ(VideoItemParams videoItemParams) {
        RelatedVideoStruct relatedVideoStruct;
        XiguaRelatedBarStruct xiguaRelatedBarStruct;
        String str;
        if (videoItemParams != null && videoItemParams.getAweme() != null) {
            FeedBottomXiGuaRelativeVideoPresenter.Companion companion = FeedBottomXiGuaRelativeVideoPresenter.x;
            XiguaRelatedBarStruct xiguaRelatedBarStruct2 = this.e;
            companion.getClass();
            if (!FeedBottomXiGuaRelativeVideoPresenter.Companion.LIZJ(xiguaRelatedBarStruct2)) {
                return;
            }
            Aweme aweme = videoItemParams.getAweme();
            if (aweme != null) {
                relatedVideoStruct = aweme.relatedVideo;
            } else {
                relatedVideoStruct = null;
            }
            if (FeedBottomXiGuaRelativeVideoPresenter.Companion.LIZLLL(relatedVideoStruct, this.e) && (xiguaRelatedBarStruct = this.e) != null && (str = xiguaRelatedBarStruct.rightDesc) != null) {
                IBottomBarProvider.v0.getClass();
                InterfaceC1701670uH4 interfaceC1701670uH4LIZ = C03UU.LIZ(videoItemParams);
                if (interfaceC1701670uH4LIZ != null) {
                    BottomBarContent bottomBarContent = new BottomBarContent();
                    bottomBarContent.text = str;
                    interfaceC1701670uH4LIZ.LJJJJZI(bottomBarContent);
                    return;
                }
                return;
            }
            IBottomBarProvider.v0.getClass();
            InterfaceC1701670uH4 interfaceC1701670uH4LIZ2 = C03UU.LIZ(videoItemParams);
            if (interfaceC1701670uH4LIZ2 != null) {
                interfaceC1701670uH4LIZ2.LJJJJZI(null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIILL(VideoItemParams videoItemParams, String str) {
        C1080210e6i.LJI(str, videoItemParams);
        return str;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJIIL(View view, BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LIZLLL(view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIJ(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final int LJIL(int i, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return i;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJIFFI(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LIZ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJJIJIL(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJJIIJ(videoItemParams);
    }

    public final void LJJIJIIJIL(boolean z, boolean z2) {
        Aweme aweme;
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJII(eventMapBuilderNewBuilder, this.d);
        eventMapBuilderNewBuilder.appendParam("duration", ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition());
        VideoItemParams videoItemParams = this.d;
        if (videoItemParams != null) {
            aweme = videoItemParams.getAweme();
        } else {
            aweme = null;
        }
        eventMapBuilderNewBuilder.appendParam("percent", LJJIIZ(aweme));
        if (z) {
            str = "confirm";
        } else {
            str = "cancel";
        }
        eventMapBuilderNewBuilder.appendParam("click_position", str);
        eventMapBuilderNewBuilder.appendParam("is_unshow", z2 ? 1 : 0);
        FeedBottomXiGuaRelativeVideoPresenter.x.getClass();
        eventMapBuilderNewBuilder.appendParam("open_state", FeedBottomXiGuaRelativeVideoPresenter.Companion.LJIIIIZZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("go_xigua_popup_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomXiGuaRelativeBarProvider", "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomXiGuaRelativeBarProvider", "reportDialogClick", "(ZZ)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x00ae A[RETURN] */
    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(com.ss.android.ugc.aweme.feed.model.BottomBarInfo r9, com.ss.android.ugc.aweme.feed.model.VideoItemParams r10) {
        /*
            r8 = this;
            java.lang.String r0 = "videoItemParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "barInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r1 = r10.getEventType()
            java.lang.String r0 = "homepage_hot"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            r7 = 1
            r6 = 0
            if (r0 == 0) goto L25
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.getAweme()
            com.ss.ugc.aweme.FeedComponentHideCtrl r0 = r0.feedComponentHideCtrl
            if (r0 == 0) goto L25
            boolean r0 = r0.hideXigua
            if (r0 != r7) goto L25
            return r6
        L25:
            int r1 = X.C356801Jz.LIZ()
            r0 = -100
            if (r1 != r0) goto L2e
            return r6
        L2e:
            int r0 = X.C356801Jz.LIZ()
            if (r0 != 0) goto L35
            return r6
        L35:
            int r1 = com.ss.android.ugc.aweme.experiment.BottomBarUnbindExp.LIZ()
            r0 = 2
            r3 = 3
            if (r1 == r0) goto L63
            int r0 = com.ss.android.ugc.aweme.experiment.BottomBarUnbindExp.LIZ()
            if (r0 == r3) goto L63
            r0 = 0
        L44:
            java.lang.String r2 = "getAweme(...)"
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r10.getAweme()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r1)
            if (r0 == 0) goto L65
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r1)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.getSystemOrigin()
            if (r0 != r7) goto L65
            return r6
        L63:
            r0 = 1
            goto L44
        L65:
            int r0 = com.ss.android.ugc.aweme.experiment.BottomBarUnbindExp.LIZ()
            if (r0 == r7) goto L71
            int r0 = com.ss.android.ugc.aweme.experiment.BottomBarUnbindExp.LIZ()
            if (r0 != r3) goto Laf
        L71:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r10.getAweme()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
            com.ss.android.ugc.aweme.feed.model.AwemeStarAtlas r0 = r0.getStarAtlasInfo()
            if (r0 == 0) goto Laf
            java.lang.String r0 = r0.logExtra
            if (r0 == 0) goto Laf
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L95
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L95
            java.lang.String r0 = "is_star"
            boolean r5 = r1.optBoolean(r0, r6)     // Catch: java.lang.Throwable -> L95
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L93
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L93
            goto La9
        L93:
            r4 = move-exception
            goto L97
        L95:
            r4 = move-exception
            r5 = 0
        L97:
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.f.bo.pro4.fee112"
            java.lang.String r0 = "issta11atl"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        La9:
            kotlin.Result.m1872isFailureimpl(r0)
            if (r5 == 0) goto Laf
            return r6
        Laf:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomXiGuaRelativeBarProvider.LJIIJ(com.ss.android.ugc.aweme.feed.model.BottomBarInfo, com.ss.android.ugc.aweme.feed.model.VideoItemParams):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:90:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(com.ss.android.ugc.aweme.app.event.EventMapBuilder r7, com.ss.android.ugc.aweme.feed.model.VideoItemParams r8) {
        /*
            Method dump skipped, instructions count: 367
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomXiGuaRelativeBarProvider.LJJII(com.ss.android.ugc.aweme.app.event.EventMapBuilder, com.ss.android.ugc.aweme.feed.model.VideoItemParams):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LIZLLL(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIJJI(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJFF(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIJ(videoItemParams, view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJ(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIL(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LJII(VideoItemParams videoItemParams, Aweme aweme, int i) {
        C1080210e6i.LIZIZ(videoItemParams, aweme);
        return null;
    }

    @Override // X.C19MP
    public final void LJIJJ(Aweme aweme, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        LJJIJ();
        if (z) {
            LJJIJIIJIL(false, z2);
            XiGuaMiddleRelativeVideoHelper xiGuaMiddleRelativeVideoHelperLJJIIZI = LJJIIZI();
            if (xiGuaMiddleRelativeVideoHelperLJJIIZI != null) {
                xiGuaMiddleRelativeVideoHelperLJJIIZI.LIZ(aweme, z2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJI(ArrayList<QUIModule> conflictModule, QModel qModel, QUIAction qUIAction) {
        VideoItemParams videoItemParams;
        Aweme aweme;
        C19NE c19neLIZ;
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        Intrinsics.checkNotNullParameter(qUIAction, "qUIAction");
        if (qUIAction == QUIAction.HIDE && (qModel instanceof VideoItemParams) && (videoItemParams = (VideoItemParams) qModel) != null && (aweme = videoItemParams.getAweme()) != null && (c19neLIZ = C803370VWq.LIZ(((VideoItemParams) qModel).mFeedContext.getContextP())) != null) {
            c19neLIZ.Yk1(aweme);
        }
    }

    public final void LJJIJL(int i, Aweme aweme, boolean z) {
        Lazy<Keva> lazy = XiGuaMiddleRelativeVideoHelper.LIZLLL;
        C19ND.LIZIZ().storeBoolean("xg_native_lv_diversion_checked", z);
        XiGuaDiversionCacheHelper.LJ(z);
        boolean zBooleanValue = ((Boolean) C19ND.LIZ(aweme.relatedVideo, this.e).getSecond()).booleanValue();
        if (z) {
            C19ND.LIZIZ().storeInt("xg_native_lv_diversion_enter_type", i);
            XiGuaDiversionCacheHelper.LIZLLL(i);
        } else if (zBooleanValue) {
            C19ND.LIZIZ().storeInt("xg_native_lv_diversion_enter_type", 0);
            XiGuaDiversionCacheHelper.LIZLLL(0);
        }
        XiGuaDiversionHelper.LJ(zBooleanValue);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIIJJI(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        C1700060uET c1700060uET;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        this.d = videoItemParams;
        this.c = bar;
        this.e = (XiguaRelatedBarStruct) GsonProtectorUtils.fromJson(GsonHolder.LIZIZ().getGson(), barInfo.extra, XiguaRelatedBarStruct.class);
        C1025120cfr c1025120cfr = videoItemParams.feedItemFragment;
        if (c1025120cfr != null) {
            FragmentActivity activity = c1025120cfr.getActivity();
            if (activity != null) {
                c1700060uET = (C1700060uET) ViewModelProviders.of(activity).get(C1700060uET.class);
            } else {
                c1700060uET = null;
            }
            this.b = c1700060uET;
            try {
                ViewModelProvider.Factory factory = c1025120cfr.getFactory();
                Intrinsics.checkNotNullExpressionValue(factory, "<get-factory>(...)");
                ((FeedItemFragmentVM) new ViewModelProvider(c1025120cfr, factory).get(FeedItemFragmentVM.class)).b.observe(c1025120cfr, new AObserverS382S0200000_1(c1025120cfr, this, 1));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.pro4.fee112", "obsvm", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        LJJIJLIJ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void onBarShow(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        FeedBottomXiGuaRelativeVideoPresenter.x.getClass();
        Keva keva = FeedBottomXiGuaRelativeVideoPresenter.y;
        boolean z = keva.getBoolean("if_shown", false);
        this.g = z;
        boolean z2 = keva.getBoolean("if_clicked", false);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJII(eventMapBuilderNewBuilder, videoItemParams);
        eventMapBuilderNewBuilder.appendParam("if_shown", C931360aEd.LJFF(Boolean.valueOf(z)));
        eventMapBuilderNewBuilder.appendParam("if_clicked", C931360aEd.LJFF(Boolean.valueOf(z2)));
        eventMapBuilderNewBuilder.appendParam("open_state", FeedBottomXiGuaRelativeVideoPresenter.Companion.LJIIIIZZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("xigua_related_video_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomXiGuaRelativeBarProvider", "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomXiGuaRelativeBarProvider", "mobShowRealImpl", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;)V", "0");
        if (!z) {
            keva.storeBoolean("if_shown", true);
        }
        FeedBottomXiGuaRelativeVideoPresenter.Companion.LJIILIIL(videoItemParams.getAweme(), videoItemParams, this.e, "mp_show");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, android.net.Uri] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, android.net.Uri] */
    /* JADX WARN: Type inference failed for: r0v67, types: [T, android.net.Uri] */
    @Override // X.C19MP
    public final void LJ(Aweme aweme, boolean z, boolean z2) throws JSONException {
        String str;
        String eventType;
        String str2;
        String str3;
        String strOptString;
        String eventType2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        XiguaRelatedBarStruct xiguaRelatedBarStruct = this.e;
        FeedBottomXiGuaRelativeVideoPresenter.x.getClass();
        if (!FeedBottomXiGuaRelativeVideoPresenter.Companion.LIZJ(xiguaRelatedBarStruct)) {
            LJJIJ();
        } else {
            FeedBottomXiGuaRelativeVideoPresenter.Companion.LJIILL(true);
            if (xiguaRelatedBarStruct != null && (str = xiguaRelatedBarStruct.openAppSchema) != null) {
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                ?? r0 = Uri.parse(str);
                objectRef.element = r0;
                Set<String> queryParameterNames = r0.getQueryParameterNames();
                Uri.Builder builderBuildUpon = ((Uri) objectRef.element).buildUpon();
                VideoItemParams videoItemParams = this.d;
                if (videoItemParams == null || (eventType = videoItemParams.getEventType()) == null) {
                    eventType = "";
                }
                Intrinsics.checkNotNull(builderBuildUpon);
                Intrinsics.checkNotNull(queryParameterNames);
                LJJIII(builderBuildUpon, "enter_from", eventType, queryParameterNames);
                LJJIII(builderBuildUpon, "impr_type", "__aweme_related_bar__", queryParameterNames);
                LJJIII(builderBuildUpon, "skip_from", "aweme_microapp", queryParameterNames);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("snssdk");
                sb.append(AppContextManager.INSTANCE.getAppId());
                sb.append("://");
                LJJIII(builderBuildUpon, "back_schema", StringBuilderCache.release(sb), queryParameterNames);
                LJJIII(builderBuildUpon, Constants.PACKAGE_NAME, "com.ss.android.ugc.aweme", queryParameterNames);
                LJJIII(builderBuildUpon, "source", "aweme_related_bar", queryParameterNames);
                String deviceId = DeviceRegisterManager.getDeviceId();
                Intrinsics.checkNotNullExpressionValue(deviceId, "getDeviceId(...)");
                LJJIII(builderBuildUpon, "did", deviceId, queryParameterNames);
                String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                LJJIII(builderBuildUpon, "aweme_uid", curUserId, queryParameterNames);
                if (AccountProxyService.userService().isLogin()) {
                    str2 = "12";
                } else {
                    str2 = "13";
                }
                LJJIII(builderBuildUpon, "aweme_ut", str2, queryParameterNames);
                LJJIII(builderBuildUpon, "gd_label", "click_schema_lhft_xg_bar_lahuo_and", queryParameterNames);
                if (z) {
                    str3 = "popup_click";
                } else {
                    str3 = "bar_click";
                }
                LJJIII(builderBuildUpon, MiPushCommandMessage.KEY_REASON, str3, queryParameterNames);
                LJJIII(builderBuildUpon, "flag", "lahuo", queryParameterNames);
                LJJIII(builderBuildUpon, "show_back", ProfileManager.VERSION, queryParameterNames);
                LJJIII(builderBuildUpon, "timestamp", String.valueOf(System.currentTimeMillis()), queryParameterNames);
                ?? Build = builderBuildUpon.build();
                objectRef.element = Build;
                String queryParameter = Build.getQueryParameter("log_pb");
                if (!TextUtils.isEmpty(queryParameter)) {
                    VideoItemParams videoItemParams2 = this.d;
                    if (videoItemParams2 != null) {
                        eventType2 = videoItemParams2.getEventType();
                    } else {
                        eventType2 = null;
                    }
                    Intrinsics.checkNotNull(queryParameter);
                    JSONObject jSONObjectLJII = FeedBottomXiGuaRelativeVideoPresenter.Companion.LJII(eventType2, queryParameter);
                    strOptString = jSONObjectLJII.optString("xigua_source");
                    T element = objectRef.element;
                    Intrinsics.checkNotNullExpressionValue(element, "element");
                    objectRef.element = SchemaUtilsKt.removeQueryParameterSafely((Uri) element, "log_pb").buildUpon().appendQueryParameter("log_pb", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJII)).build();
                } else {
                    strOptString = null;
                }
                AppJumpEntry.checkStartActivityAuth(TokenCert.Companion.with("bpea-feed_related_video_bottombar_jump_xigua"), null, new ALambdaS515S0200000_42(objectRef, (Ref.ObjectRef<Uri>) this, (FeedBottomXiGuaRelativeBarProvider) 51));
                ((FeedBottomXiGuaRelativeVideoPresenter.ReportReasonService) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).create("https://ugapk.com").create(FeedBottomXiGuaRelativeVideoPresenter.ReportReasonService.class)).report(ProfileManager.VERSION, ((Uri) objectRef.element).getQueryParameter("did"), ((Uri) objectRef.element).getQueryParameter("did"), ((Uri) objectRef.element).getQueryParameter("dy_gid"), ((Uri) objectRef.element).getQueryParameter("dy_itemid"), ((Uri) objectRef.element).getQueryParameter("dy_itemid"), ((Uri) objectRef.element).getQueryParameter("xg_gid"), ((Uri) objectRef.element).getQueryParameter("xg_uid"), ((Uri) objectRef.element).getQueryParameter("enter_from"), ((Uri) objectRef.element).getQueryParameter("dy_itemid"), ((Uri) objectRef.element).getQueryParameter("enter_from"), strOptString).observeOn(Schedulers.io()).subscribeOn(Schedulers.io()).subscribe(new Consumer() { // from class: X.04ZG
                    @Override // io.reactivex.functions.Consumer
                    public final void accept(Object obj) {
                    }
                }, new AConsumerS128S0100000_41((Function1) AFLambdaS356S0000000_4.get$arr$(280), 17));
            }
        }
        if (z) {
            LJJIJIIJIL(true, z2);
            XiGuaMiddleRelativeVideoHelper xiGuaMiddleRelativeVideoHelperLJJIIZI = LJJIIZI();
            if (xiGuaMiddleRelativeVideoHelperLJJIIZI != null) {
                xiGuaMiddleRelativeVideoHelperLJJIIZI.LIZIZ(aweme, z2);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) throws JSONException {
        Context contextP;
        String str;
        String str2;
        boolean z;
        String str3;
        String str4;
        String queryParameter;
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        String nameValue;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        FeedBottomXiGuaRelativeVideoPresenter.x.getClass();
        Keva keva = FeedBottomXiGuaRelativeVideoPresenter.y;
        boolean z2 = keva.getBoolean("if_clicked", false);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LJJII(eventMapBuilderNewBuilder, videoItemParams);
        eventMapBuilderNewBuilder.appendParam("duration", ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition());
        eventMapBuilderNewBuilder.appendParam("percent", LJJIIZ(videoItemParams.getAweme()));
        eventMapBuilderNewBuilder.appendParam("if_clicked", C931360aEd.LJFF(Boolean.valueOf(z2)));
        eventMapBuilderNewBuilder.appendParam("if_shown", C931360aEd.LJFF(Boolean.valueOf(this.g)));
        eventMapBuilderNewBuilder.appendParam("open_state", FeedBottomXiGuaRelativeVideoPresenter.Companion.LJIIIIZZ());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("xigua_related_video_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomXiGuaRelativeBarProvider", "com.ss.android.ugc.aweme.feed.bottombar.provider.FeedBottomXiGuaRelativeBarProvider", "mobClickImpl", "(Lcom/ss/android/ugc/aweme/feed/model/VideoItemParams;)V", "0");
        if (!z2) {
            keva.storeBoolean("if_clicked", true);
        }
        FeedBottomXiGuaRelativeVideoPresenter.Companion.LJIILIIL(videoItemParams.getAweme(), videoItemParams, this.e, "mp_click");
        C1700060uET c1700060uET = this.b;
        String nameValue2 = "related_video";
        if (c1700060uET != null && (qLiveData2 = c1700060uET.a) != null) {
            if (XiGuaRelatedVideoBarDiversionExperiment.LIZ()) {
                nameValue = "related_video";
            } else {
                nameValue = BottomBarName.RELATED_XIGUA.getNameValue();
            }
            qLiveData2.postValue(nameValue);
        }
        C1700060uET c1700060uET2 = this.b;
        if (c1700060uET2 != null && (qLiveData = c1700060uET2.b) != null) {
            qLiveData.postValue("xigua");
        }
        final Aweme aweme = videoItemParams.getAweme();
        if (aweme == null) {
            return false;
        }
        XiguaRelatedBarStruct xiguaRelatedBarStruct = this.e;
        Context contextP2 = null;
        if (xiguaRelatedBarStruct != null && (str4 = xiguaRelatedBarStruct.openUrl) != null) {
            Uri uri = Uri.parse(str4);
            if (uri != null) {
                queryParameter = uri.getQueryParameter("new_lynx_style_mark");
            } else {
                queryParameter = null;
            }
            if (Intrinsics.areEqual(queryParameter, ProfileManager.VERSION)) {
                String strLIZ = AnonymousClass0958.LIZ(str4, "microapp_enter_from", videoItemParams.getEventType());
                InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
                if (interfaceC1659530tB6 != null) {
                    contextP2 = interfaceC1659530tB6.getContextP();
                }
                SmartRouter.buildRoute(contextP2, strLIZ).open();
                return true;
            }
        }
        if (XiGuaRelatedVideoBarDiversionExperiment.LIZ() && FeedBottomXiGuaRelativeVideoPresenter.Companion.LJIIL(this.e)) {
            XiguaRelatedBarStruct xiguaRelatedBarStruct2 = this.e;
            if (xiguaRelatedBarStruct2 == null || xiguaRelatedBarStruct2.type != 0) {
                IDiversionAppService.LIZ.getClass();
                if (C8298035x.LIZ().LIZIZ("com.ss.android.article.video") && FeedBottomXiGuaRelativeVideoPresenter.Companion.LJI(aweme.relatedVideo, this.e) != 1) {
                    XiguaRelatedBarStruct xiguaRelatedBarStruct3 = this.e;
                    if (xiguaRelatedBarStruct3 == null) {
                        return true;
                    }
                    if (xiguaRelatedBarStruct3.type != 2 && 0 == 0) {
                        if (xiguaRelatedBarStruct3 == null) {
                            return true;
                        }
                        if (xiguaRelatedBarStruct3.type != 3 && xiguaRelatedBarStruct3.type != 4) {
                            return true;
                        }
                    }
                    final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    IDiversionAppService.LIZ.getClass();
                    IDiversionAppService iDiversionAppServiceLIZ = C8298035x.LIZ();
                    InterfaceC1659530tB6 interfaceC1659530tB62 = videoItemParams.mFeedContext;
                    if (interfaceC1659530tB62 != null && (contextP = interfaceC1659530tB62.getContextP()) != null) {
                        if (!XiGuaRelatedVideoBarDiversionExperiment.LIZ()) {
                            nameValue2 = BottomBarName.RELATED_XIGUA.getNameValue();
                        }
                        final HashMap<String, String> mapLIZJ = C19NR.LIZJ(aweme, "bottom_bar", nameValue2);
                        C19NX c19nx = new C19NX("bpea-feed_related_video_bottombar_jump_xigua");
                        if (this.f) {
                            str = "https://ugapk.com/JDVFd";
                        } else {
                            str = "https://ugapk.com/JH7jU";
                        }
                        c19nx.LIZLLL = str;
                        Aweme aweme2 = videoItemParams.getAweme();
                        Intrinsics.checkNotNullExpressionValue(aweme2, "getAweme(...)");
                        XiguaRelatedBarStruct xiguaRelatedBarStruct4 = this.e;
                        String str5 = "click_schema_lhft_xigua_newdibar_lx_dj_android";
                        if (this.f) {
                            str2 = "click_schema_lhft_xigua_newdibar_lx_dj_android";
                        } else {
                            str2 = "click_schema_lhft_xigua_newdibar_lx_dy_android";
                        }
                        String strLJIIIZ = FeedBottomXiGuaRelativeVideoPresenter.Companion.LJIIIZ(aweme2, videoItemParams, xiguaRelatedBarStruct4, str2);
                        Intrinsics.checkNotNullParameter(strLJIIIZ, "<set-?>");
                        c19nx.LIZJ = strLJIIIZ;
                        if (FeedBottomXiGuaRelativeVideoPresenter.Companion.LJI(aweme.relatedVideo, this.e) == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        c19nx.LJ = z;
                        XiguaRelatedBarStruct xiguaRelatedBarStruct5 = this.e;
                        if (xiguaRelatedBarStruct5 == null || (str3 = xiguaRelatedBarStruct5.jumpConfirmTitle) == null) {
                            str3 = "打开西瓜视频观看";
                        }
                        String string = contextP.getString(R.string.__res_0x7f1119dd);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        String string2 = contextP.getString(R.string.__res_0x7f1119dc);
                        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                        c19nx.LJFF = iDiversionAppServiceLIZ.LJI(contextP, new C1502605nh(str3, string, string2, null), true, ((Boolean) XiguaDialogCancelableSettings.LIZ.getValue()).booleanValue());
                        C19NJ c19nj = new C19NJ();
                        String eventType = videoItemParams.getEventType();
                        if (eventType == null) {
                            eventType = "";
                        }
                        c19nj.LIZ = eventType;
                        c19nj.LIZIZ = aweme.getAid();
                        c19nj.LIZJ = "xigua";
                        XiguaRelatedBarStruct xiguaRelatedBarStruct6 = this.e;
                        if (!this.f) {
                            str5 = "click_schema_lhft_xigua_newdibar_lx_dy_android";
                        }
                        HashMap<String, String> mapLJIIJJI = FeedBottomXiGuaRelativeVideoPresenter.Companion.LJIIJJI(aweme, videoItemParams, xiguaRelatedBarStruct6, str5);
                        Intrinsics.checkNotNullParameter(mapLJIIJJI, "<set-?>");
                        c19nj.LJFF = mapLJIIJJI;
                        Intrinsics.checkNotNullParameter(mapLIZJ, "<set-?>");
                        c19nj.LIZLLL = mapLIZJ;
                        c19nx.LJIIJ = c19nj;
                        c19nx.LJIIJJI = new C19NM() { // from class: X.19NK
                            @Override // X.C05DI
                            public final void LIZ() {
                                this.LIZ.LJJIJL(2, aweme, booleanRef.element);
                            }

                            @Override // X.C19NM, X.C05DI
                            public final void LIZIZ() {
                                this.LIZ.LJJIJL(1, aweme, booleanRef.element);
                                this.LIZ.LJJIJIIJI();
                            }
                        };
                        c19nx.LJIIL = new InterfaceC1502805nj() { // from class: X.14tb
                            @Override // X.InterfaceC1502805nj
                            public final void LIZ(boolean z3) {
                                String str6;
                                HashMap<String, String> map = mapLIZJ;
                                if (z3) {
                                    str6 = ProfileManager.VERSION;
                                } else {
                                    str6 = "0";
                                }
                                map.put("if_remind_open", str6);
                                booleanRef.element = z3;
                            }
                        };
                        iDiversionAppServiceLIZ.LJ(contextP, c19nx);
                        return true;
                    }
                    return true;
                }
            }
            LJJIJIIJI();
            return true;
        }
        if (!FeedBottomXiGuaRelativeVideoPresenter.Companion.LIZJ(this.e)) {
            LJJIJ();
        } else {
            String strLJIILJJIL = FeedBottomXiGuaRelativeVideoPresenter.Companion.LJIILJJIL(videoItemParams.mFeedContext.getContextP(), this.e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append((char) 12298);
            sb.append(strLJIILJJIL);
            sb.append((char) 12299);
            StringBuilderCache.release(sb);
            Context contextP3 = videoItemParams.mFeedContext.getContextP();
            if (contextP3 != null) {
                C19N9.LIZ(contextP3, aweme, this.e, this);
                return true;
            }
        }
        return true;
    }

    public static void LJJIII(Uri.Builder builder, String str, String str2, Set set) {
        if (!set.contains(str)) {
            builder.appendQueryParameter(str, str2);
        }
    }
}
