package com.ss.android.ugc.aweme.feed.bottombar;

import X.C1025120cfr;
import X.C1229440hzP;
import X.C21620319cc;
import X.C806302yg;
import X.C892803Ud;
import X.InterfaceC1701670uH4;
import X.InterfaceC860503Hs;
import X.InterfaceC861103Hy;
import Y.ACListenerS18S0200000_4;
import Y.ACListenerS25S0300000_24;
import Y.AObserverS254S0100000_24;
import android.graphics.Typeface;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.bottombar.ab.FeedBottomBarOpt;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.large_font.exp.FeedMainModuleLargeFontAdaption;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContainer;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarIcon;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.BottomBarSeparator;
import com.ss.android.ugc.aweme.feed.model.BottomBarTitle;
import com.ss.android.ugc.aweme.feed.model.CommonBottomBarContext;
import com.ss.android.ugc.aweme.feed.model.FeedInteractionContext;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.TabLandGuideTriggerEventType;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.ugc.aweme.ComponentControlInfo;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS144S0110000_33;
import kotlin.jvm.internal.ALambdaS256S0300000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public final class FeedCommonBottomBarPresenter extends IExtendBusinessFeedKtAsyncPresenter<InterfaceC1701670uH4, InterfaceC860503Hs> implements InterfaceC1701670uH4, ByteXGenericLifecycleObserver {
    public static final Integer[] B = {0, 2};

    /* renamed from: t, reason: collision with root package name */
    public BottomBarInfo f9801t;
    public JSONObject u;
    public IBottomBarProvider w;
    public long x;
    public View y;
    public QUIModule z;
    public final C892803Ud v = new C892803Ud();
    public final C806302yg A = C21620319cc.LIZIZ.dataService().LIZLLL();

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter
    public final InterfaceC861103Hy LJJJJLI() {
        return this;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter
    public final Class<InterfaceC1701670uH4> LJJJJLL() {
        return InterfaceC1701670uH4.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedKtAsyncPresenter
    public final Class<InterfaceC860503Hs> LJJJJZ() {
        return InterfaceC860503Hs.class;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        C892803Ud c892803UdLIZ;
        FeedInteractionContext feedInteractionContextLJIL;
        CommonBottomBarContext commonBottomBarContextLIZ;
        if (FeedBottomBarOpt.LIZ()) {
            VideoItemParams videoItemParamsLJJJJL = LJJJJL();
            if (videoItemParamsLJJJJL != null && (feedInteractionContextLJIL = videoItemParamsLJJJJL.LJIL()) != null && (commonBottomBarContextLIZ = feedInteractionContextLJIL.LIZ()) != null) {
                c892803UdLIZ = commonBottomBarContextLIZ.LIZ();
            } else {
                return;
            }
        } else {
            c892803UdLIZ = this.v;
        }
        if (c892803UdLIZ != null) {
            c892803UdLIZ.LIZ.clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        BottomBarInfo bottomBarInfoLJJLIIIIJ;
        IBottomBarProvider iBottomBarProviderLJJLIIIJILLIZJL;
        View view = this.y;
        if (view != null && (bottomBarInfoLJJLIIIIJ = LJJLIIIIJ()) != null && (iBottomBarProviderLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) != null) {
            iBottomBarProviderLJJLIIIJILLIZJL.LJFF(LJJIZ(), view, bottomBarInfoLJJLIIIIJ);
        }
        this.y = null;
        LJJLIIIJLLLLLLLZ(null);
        if (!FeedBottomBarOpt.LIZ()) {
            this.u = null;
        }
        LJJLIL(null);
    }

    public final BottomBarInfo LJJLIIIIJ() {
        FeedInteractionContext feedInteractionContextLJIL;
        CommonBottomBarContext commonBottomBarContextLIZ;
        if (FeedBottomBarOpt.LIZ()) {
            VideoItemParams videoItemParamsLJJJJL = LJJJJL();
            if (videoItemParamsLJJJJL != null && (feedInteractionContextLJIL = videoItemParamsLJJJJL.LJIL()) != null && (commonBottomBarContextLIZ = feedInteractionContextLJIL.LIZ()) != null) {
                return commonBottomBarContextLIZ.LIZIZ();
            }
            return null;
        }
        return this.f9801t;
    }

    public final JSONObject LJJLIIIJ() {
        String str;
        if (FeedBottomBarOpt.LIZ()) {
            try {
                BottomBarInfo bottomBarInfoLJJLIIIIJ = LJJLIIIIJ();
                if (bottomBarInfoLJJLIIIIJ != null && (str = bottomBarInfoLJJLIIIIJ.extra) != null) {
                    return new JSONObject(str);
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.bo.fee55", "getBarInfoExtra", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return this.u;
    }

    public final IBottomBarProvider LJJLIIIJILLIZJL() {
        FeedInteractionContext feedInteractionContextLJIL;
        CommonBottomBarContext commonBottomBarContextLIZ;
        if (FeedBottomBarOpt.LIZ()) {
            VideoItemParams videoItemParamsLJJJJL = LJJJJL();
            if (videoItemParamsLJJJJL != null && (feedInteractionContextLJIL = videoItemParamsLJJJJL.LJIL()) != null && (commonBottomBarContextLIZ = feedInteractionContextLJIL.LIZ()) != null) {
                return commonBottomBarContextLIZ.LIZJ();
            }
            return null;
        }
        return this.w;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        String strLJIJJLI;
        String str;
        String authorUid;
        HashMap<String, String> mapLIZJ;
        HashMap<String, String> map;
        HashMap<String, String> map2;
        if (this.x != 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.x;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
            BottomBarInfo bottomBarInfoLJJLIIIIJ = LJJLIIIIJ();
            String str2 = null;
            if (bottomBarInfoLJJLIIIIJ != null) {
                str = bottomBarInfoLJJLIIIIJ.id;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("bar_name", str);
            eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
            eventMapBuilderNewBuilder.appendParam("main_duration", jElapsedRealtime);
            BottomBarInfo bottomBarInfoLJJLIIIIJ2 = LJJLIIIIJ();
            if (bottomBarInfoLJJLIIIIJ2 != null && (map = bottomBarInfoLJJLIIIIJ2.tracerInfo) != null && (!map.isEmpty())) {
                BottomBarInfo bottomBarInfoLJJLIIIIJ3 = LJJLIIIIJ();
                if (bottomBarInfoLJJLIIIIJ3 != null) {
                    map2 = bottomBarInfoLJJLIIIIJ3.tracerInfo;
                } else {
                    map2 = null;
                }
                Intrinsics.checkNotNull(map2);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    if (StringUtilsKt.isNonNullOrEmpty(entry.getValue())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                eventMapBuilderNewBuilder.appendParam(MapsKt__MapsKt.toMap(linkedHashMap));
            }
            IBottomBarProvider iBottomBarProviderLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
            if (iBottomBarProviderLJJLIIIJILLIZJL != null && (mapLIZJ = iBottomBarProviderLJJLIIIJILLIZJL.LIZJ(LJJIZ())) != null) {
                for (Map.Entry<String, String> entry2 : mapLIZJ.entrySet()) {
                    String key = entry2.getKey();
                    String value = entry2.getValue();
                    if (StringUtilsKt.isNonNullOrEmpty(value)) {
                        eventMapBuilderNewBuilder.appendParam(key, value);
                    }
                }
            }
            Aweme aweme = LJJIZ().getAweme();
            if (aweme != null && aweme.isCopyRightLongVideo()) {
                Aweme aweme2 = LJJIZ().getAweme();
                if (aweme2 != null) {
                    authorUid = aweme2.getAuthorUid();
                } else {
                    authorUid = null;
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                ILongVideoPlusService.LIZ.getClass();
                eventMapBuilderNewBuilder.appendParam((Map<? extends String, ? extends String>) ILongVideoPlusService.Companion.LIZ().LJIJJ(null, LJJIZ().getAweme(), LJJIZ().getEventType()));
            }
            String value2 = eventMapBuilderNewBuilder.getValue("bar_name");
            BottomBarName bottomBarName = BottomBarName.RELATED_VIDEO;
            if (Intrinsics.areEqual(value2, bottomBarName.getNameValue())) {
                FeedBottomBarMobHelper feedBottomBarMobHelper = FeedBottomBarMobHelper.INSTANCE;
                Aweme aweme3 = LJJIZ().getAweme();
                JSONObject jSONObjectLJJLIIIJ = LJJLIIIJ();
                feedBottomBarMobHelper.getClass();
                eventMapBuilderNewBuilder.appendParam("bar_source", FeedBottomBarMobHelper.LIZ(jSONObjectLJJLIIIJ, aweme3));
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("bar_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.bottombar.FeedCommonBottomBarPresenter", "com.ss.android.ugc.aweme.feed.bottombar.FeedCommonBottomBarPresenter", "mobStayTimeEvent", "(J)V", "0");
            if (jElapsedRealtime < PageSessionHandleDelay.DEFAULT && Intrinsics.areEqual(this.h, "homepage_hot")) {
                BottomBarInfo bottomBarInfoLJJLIIIIJ4 = LJJLIIIIJ();
                if (bottomBarInfoLJJLIIIIJ4 != null) {
                    str2 = bottomBarInfoLJJLIIIIJ4.id;
                }
                if (!Intrinsics.areEqual(str2, BottomBarName.RELATED_SEARCH.getNameValue()) && !Intrinsics.areEqual(str2, BottomBarName.COMPILATION_DETAIL.getNameValue()) && !Intrinsics.areEqual(str2, BottomBarName.TRENDING_PAGE.getNameValue()) && !Intrinsics.areEqual(str2, bottomBarName.getNameValue()) && !Intrinsics.areEqual(str2, BottomBarName.RELATED_TOUTIAO.getNameValue())) {
                    C1229440hzP.LIZ(LJJIJLIJ(), "bottom_bar");
                } else {
                    C1229440hzP.LIZ(LJJIJLIJ(), str2);
                }
            }
            this.x = 0L;
        }
        IBottomBarProvider iBottomBarProviderLJJLIIIJILLIZJL2 = LJJLIIIJILLIZJL();
        if (iBottomBarProviderLJJLIIIJILLIZJL2 != null && iBottomBarProviderLJJLIIIJILLIZJL2.LJIJI()) {
            TabLandGuideTriggerEventType tabLandGuideTriggerEventType = TabLandGuideTriggerEventType.ClickBottomBar;
            IBottomBarProvider iBottomBarProviderLJJLIIIJILLIZJL3 = LJJLIIIJILLIZJL();
            if (iBottomBarProviderLJJLIIIJILLIZJL3 == null || (strLJIJJLI = iBottomBarProviderLJJLIIIJILLIZJL3.LJIJJLI()) == null) {
                strLJIJJLI = "";
            }
            tabLandGuideTriggerEventType.setStrType(strLJIJJLI);
            EventBusWrapper.post(tabLandGuideTriggerEventType);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLIIIJJIZ() {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r7.getQContext()
            android.content.Context r1 = r0.context()
            boolean r0 = r1 instanceof androidx.appcompat.app.AppCompatActivity
            r4 = 0
            if (r0 == 0) goto L24
            androidx.core.app.ComponentActivity r1 = (androidx.core.app.ComponentActivity) r1
            if (r1 == 0) goto L24
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.LJJIZ()
            androidx.lifecycle.LifecycleOwner r0 = X.AnonymousClass0857.LIZIZ(r1, r0)
            if (r0 == 0) goto L24
            androidx.lifecycle.Lifecycle r0 = r0.getLifecycle()
            if (r0 == 0) goto L24
            r0.addObserver(r7)
        L24:
            android.view.View r3 = r7.y
            if (r3 == 0) goto L4e
            com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider r2 = r7.LJJLIIIJILLIZJL()
            if (r2 == 0) goto L4e
            com.ss.android.ugc.aweme.feed.model.BottomBarInfo r1 = r7.LJJLIIIIJ()
            if (r1 == 0) goto L4e
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.LJJIZ()
            r2.onBarShow(r0, r3, r1)
            X.0qdU r0 = com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService.LIZ
            r0.getClass()
            com.bytedance.ies.ugc.aweme.hunter.service.IHunterPreActiveService r3 = X.C1561810qdU.LIZIZ
            java.lang.String r2 = "bottom_bar_show"
            java.lang.String r1 = r1.id
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r3.LIZ(r2, r1, r0)
        L4e:
            com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider r2 = r7.LJJLIIIJILLIZJL()
            r1 = 1
            if (r2 == 0) goto L67
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.LJJIZ()
            r7.LJJLIIIIJ()
            boolean r0 = r2.LIZIZ(r0)
            if (r0 != 0) goto L67
        L62:
            r0 = 0
            r7.x = r0
            return
        L67:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r3)
            r7.LJJL(r3)
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.LJJIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L94
            boolean r0 = X.C1693080u3D.LJIIZILJ(r0)
            if (r0 != r1) goto L94
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.LJJIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L8f
            java.lang.String r4 = r0.getSeriesId()
        L8f:
            java.lang.String r0 = "playlet_id"
            r3.appendParam(r0, r4)
        L94:
            com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider r2 = r7.LJJLIIIJILLIZJL()
            if (r2 == 0) goto Ld2
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r1 = r7.LJJIZ()
            com.ss.android.ugc.aweme.feed.model.BottomBarInfo r0 = r7.LJJLIIIIJ()
            java.util.HashMap r0 = r2.LIZ(r0, r1)
            if (r0 == 0) goto Ld2
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r4 = r0.iterator()
        Lb0:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Ld2
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r1)
            if (r0 == 0) goto Lb0
            r3.appendParam(r2, r1)
            goto Lb0
        Ld2:
            java.lang.String r0 = "bar_name"
            java.lang.String r1 = r3.getValue(r0)
            com.ss.android.ugc.aweme.constants.BottomBarName r0 = com.ss.android.ugc.aweme.constants.BottomBarName.RELATED_VIDEO
            java.lang.String r0 = r0.getNameValue()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lfe
            com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper r2 = com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper.INSTANCE
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r7.LJJIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.getAweme()
            org.json.JSONObject r0 = r7.LJJLIIIJ()
            r2.getClass()
            java.lang.String r1 = com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomBarMobHelper.LIZ(r0, r1)
            java.lang.String r0 = "bar_source"
            r3.appendParam(r0, r1)
        Lfe:
            java.lang.String r0 = "bottom_bar_show"
            java.util.Map r1 = r3.builder()
            java.lang.String r2 = "com.ss.android.ugc.aweme.feed.bottombar.FeedCommonBottomBarPresenter"
            java.lang.String r3 = "com.ss.android.ugc.aweme.feed.bottombar.FeedCommonBottomBarPresenter"
            java.lang.String r4 = "mobShowEvent"
            java.lang.String r5 = "()V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.FeedCommonBottomBarPresenter.LJJLIIIJJIZ():void");
    }

    @Override // X.InterfaceC1701670uH4
    public final void LJJJJZI(BottomBarContent bottomBarContent) {
        DuxTextView duxTextView;
        View view = this.y;
        if (view != null && (duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zcf)) != null) {
            if (bottomBarContent != null) {
                LJJLIIIJLJLI(duxTextView, bottomBarContent, false);
            } else {
                duxTextView.setVisibility(8);
            }
        }
    }

    public final void LJJLIIIJLLLLLLLZ(BottomBarInfo bottomBarInfo) {
        FeedInteractionContext feedInteractionContextLJIL;
        CommonBottomBarContext commonBottomBarContextLIZ;
        if (FeedBottomBarOpt.LIZ()) {
            VideoItemParams videoItemParamsLJJJJL = LJJJJL();
            if (videoItemParamsLJJJJL != null && (feedInteractionContextLJIL = videoItemParamsLJJJJL.LJIL()) != null && (commonBottomBarContextLIZ = feedInteractionContextLJIL.LIZ()) != null) {
                commonBottomBarContextLIZ.LIZLLL(bottomBarInfo);
                return;
            }
            return;
        }
        this.f9801t = bottomBarInfo;
    }

    public final void LJJLIL(IBottomBarProvider iBottomBarProvider) {
        FeedInteractionContext feedInteractionContextLJIL;
        CommonBottomBarContext commonBottomBarContextLIZ;
        if (FeedBottomBarOpt.LIZ()) {
            VideoItemParams videoItemParamsLJJJJL = LJJJJL();
            if (videoItemParamsLJJJJL != null && (feedInteractionContextLJIL = videoItemParamsLJJJJL.LJIL()) != null && (commonBottomBarContextLIZ = feedInteractionContextLJIL.LIZ()) != null) {
                commonBottomBarContextLIZ.LJ(iBottomBarProvider);
                return;
            }
            return;
        }
        this.w = iBottomBarProvider;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        QLiveData<Boolean> qLiveData = ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).b;
        C1025120cfr feedItemFragment2 = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
        qLiveData.observe(feedItemFragment2, new AObserverS254S0100000_24(this, 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJL(com.ss.android.ugc.aweme.kiwi.model.QModel r7) throws java.lang.Throwable {
        /*
            r6 = this;
            android.view.View r1 = r6.getView()
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.ss.android.ugc.aweme.feed.model.BottomBarInfo r0 = r6.LJJLIIIIJ()
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.BottomBarInfo r0 = r6.LJJLIIIIJ()
            if (r0 == 0) goto Lc7
            int r0 = r0.viewType
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L1b:
            r2 = 0
            r5 = 2131370874(0x7f0a237a, float:1.8361767E38)
            r3 = 8
            r4 = 2131413959(0x7f0acbc7, float:1.8449154E38)
            if (r1 == 0) goto Lac
            int r0 = r1.intValue()
            if (r0 != 0) goto L74
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r6.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r0.LJIIJ(r4)
            r0.LJJIJLIJ(r3)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r6.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r0.LJIIJ(r5)
            r0.LJJIJLIJ(r2)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r6.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r0.LJIIJ(r5)
            android.view.View r1 = r0.LJJIJIL()
            r6.y = r1
            if (r1 == 0) goto L5c
            r1.setVisibility(r2)
            com.ss.android.ugc.aweme.feed.model.BottomBarInfo r0 = r6.LJJLIIIIJ()
            r6.LJJLIIIJJI(r1, r0)
        L5c:
            com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider r3 = r6.LJJLIIIJILLIZJL()
            if (r3 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.BottomBarInfo r2 = r6.LJJLIIIIJ()
            if (r2 == 0) goto L73
            android.view.View r1 = r6.y
            if (r1 == 0) goto L73
            com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r6.LJJIZ()
            r3.LJIIJJI(r0, r1, r2)
        L73:
            return
        L74:
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto Lac
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r6.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r0.LJIIJ(r4)
            r0.LJJIJLIJ(r2)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r6.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r0.LJIIJ(r5)
            r0.LJJIJLIJ(r3)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r6.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r0.LJIIJ(r4)
            android.view.View r1 = r0.LJJIJIL()
            r6.y = r1
            if (r1 == 0) goto L5c
            r1.setVisibility(r2)
            com.ss.android.ugc.aweme.feed.model.BottomBarInfo r0 = r6.LJJLIIIIJ()
            r6.LJJLIIIJJI(r1, r0)
            goto L5c
        Lac:
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r6.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r0.LJIIJ(r5)
            android.view.View r0 = r0.LJJIJIL()
            r0.setVisibility(r3)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r6.getQuery()
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r0.LJIIJ(r4)
            r0.LJJIJLIJ(r3)
            goto L5c
        Lc7:
            r1 = 0
            goto L1b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.bottombar.FeedCommonBottomBarPresenter.LJJJJJL(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public final void LJJL(EventMapBuilder eventMapBuilder) {
        String str;
        String aid;
        Long l;
        String str2;
        HashMap<String, String> map;
        ComponentControlInfo componentControlInfo;
        eventMapBuilder.appendParam("enter_from", LJJIZ().getEventType());
        BottomBarInfo bottomBarInfoLJJLIIIIJ = LJJLIIIIJ();
        HashMap<String, String> map2 = null;
        if (bottomBarInfoLJJLIIIIJ != null) {
            str = bottomBarInfoLJJLIIIIJ.id;
        } else {
            str = null;
        }
        eventMapBuilder.appendParam("bar_name", str);
        Aweme aweme = LJJIZ().getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilder.appendParam("group_id", aid);
        Aweme aweme2 = LJJIZ().getAweme();
        if (aweme2 != null) {
            l = aweme2.authorUserId;
        } else {
            l = null;
        }
        eventMapBuilder.appendParam("author_id", l);
        Aweme aweme3 = LJJIZ().getAweme();
        if (aweme3 != null && (componentControlInfo = aweme3.componentControl) != null) {
            str2 = componentControlInfo.dataSourceUrl;
        } else {
            str2 = null;
        }
        eventMapBuilder.appendParam("data_source_url", str2);
        Aweme aweme4 = LJJIZ().getAweme();
        if (aweme4 != null && aweme4.isCopyRightLongVideo()) {
            ILongVideoPlusService.LIZ.getClass();
            eventMapBuilder.appendParam((Map<? extends String, ? extends String>) ILongVideoPlusService.Companion.LIZ().LJIJJ(null, LJJIZ().getAweme(), LJJIZ().getEventType()));
        }
        BottomBarInfo bottomBarInfoLJJLIIIIJ2 = LJJLIIIIJ();
        if (bottomBarInfoLJJLIIIIJ2 != null && (map = bottomBarInfoLJJLIIIIJ2.tracerInfo) != null && (!map.isEmpty())) {
            BottomBarInfo bottomBarInfoLJJLIIIIJ3 = LJJLIIIIJ();
            if (bottomBarInfoLJJLIIIIJ3 != null) {
                map2 = bottomBarInfoLJJLIIIIJ3.tracerInfo;
            }
            Intrinsics.checkNotNull(map2);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                String value = entry.getValue();
                if (value != null && value.length() != 0) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            eventMapBuilder.appendParam(MapsKt__MapsKt.toMap(linkedHashMap));
        }
    }

    public static String LJJLI(String str, HashMap map) {
        if (map != null && map.size() != 0) {
            Uri.Builder builderBuildUpon = Uri.parse(str).buildUpon();
            for (Map.Entry entry : map.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            String string = builderBuildUpon.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        return str;
    }

    public final int LJJJLL(int i, BottomBarItemTag bottomBarItemTag) {
        C806302yg c806302yg;
        if (C21620319cc.LIZIZ.LIZJ().LIZLLL() != null) {
            if (bottomBarItemTag == BottomBarItemTag.LeftIcon) {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r1.LIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            if (bottomBarItemTag == BottomBarItemTag.RightIcon) {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r1.LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
        }
        if (FeedMainModuleLargeFontAdaption.LIZ() && (c806302yg = this.A) != null) {
            return (int) (c806302yg.LIZLLL * TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final float LJJJZ(int i, BottomBarItemTag bottomBarItemTag) {
        C806302yg c806302yg;
        if (C21620319cc.LIZIZ.LIZJ().LIZLLL() != null) {
            if (bottomBarItemTag == BottomBarItemTag.LeftMainText) {
                return TypedValue.applyDimension(1, r1.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            }
            if (bottomBarItemTag == BottomBarItemTag.RightSubText) {
                return TypedValue.applyDimension(1, r1.LIZJ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            }
        }
        if (FeedMainModuleLargeFontAdaption.LIZ() && (c806302yg = this.A) != null) {
            return c806302yg.LIZLLL * TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
        }
        return TypedValue.applyDimension(2, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public final void LJJLIIIJJI(View view, BottomBarInfo bottomBarInfo) throws Throwable {
        int i;
        BottomBarIcon bottomBarIcon;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ImageView imageView;
        TextView textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        BottomBarSeparator bottomBarSeparator;
        int i2;
        BottomBarContent bottomBarContentLJI;
        IBottomBarProvider iBottomBarProviderLJJLIIIJILLIZJL;
        BottomBarContent bottomBarContentLJIIL;
        BottomBarTitle bottomBarTitle;
        Object objCreateFailure;
        Typeface typefaceDefaultFromStyle;
        BottomBarIcon bottomBarIcon2;
        Object objCreateFailure2;
        if (bottomBarInfo != null) {
            if (bottomBarInfo.container != null) {
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                BottomBarContainer bottomBarContainer = bottomBarInfo.container;
                Intrinsics.checkNotNull(bottomBarContainer);
                if (bottomBarContainer.height > 0) {
                    Intrinsics.checkNotNull(bottomBarInfo.container);
                    layoutParams.height = UnitUtils.dp2px(r0.height);
                } else {
                    layoutParams.height = UnitUtils.dp2px(40.0d);
                }
                BottomBarContainer bottomBarContainer2 = bottomBarInfo.container;
                Intrinsics.checkNotNull(bottomBarContainer2);
                if (bottomBarContainer2.width > 0) {
                    Intrinsics.checkNotNull(bottomBarInfo.container);
                    layoutParams.width = UnitUtils.dp2px(r0.width);
                } else {
                    layoutParams.width = -1;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                ALambdaS864S0100000_33 aLambdaS864S0100000_33 = new ALambdaS864S0100000_33(view, 289);
                BottomBarContainer bottomBarContainer3 = bottomBarInfo.container;
                Intrinsics.checkNotNull(bottomBarContainer3);
                if (StringUtilsKt.isNonNullOrEmpty(bottomBarContainer3.backgroundColor)) {
                    try {
                        BottomBarContainer bottomBarContainer4 = bottomBarInfo.container;
                        Intrinsics.checkNotNull(bottomBarContainer4);
                        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bottomBarContainer4.backgroundColor));
                        objCreateFailure2 = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bo.fee55", "sevcon4", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                        aLambdaS864S0100000_33.invoke();
                    }
                    Result.m1865boximpl(objCreateFailure2);
                } else {
                    aLambdaS864S0100000_33.invoke();
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS25S0300000_24(this, bottomBarInfo, bottomBarInfo, 13));
        }
        SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kj8);
        if (smartImageView != null) {
            ALambdaS908S0100000_24 aLambdaS908S0100000_24 = new ALambdaS908S0100000_24(this, 382);
            if (bottomBarInfo != null && (bottomBarIcon2 = bottomBarInfo.headIcon) != null) {
                LJJLIIJ(smartImageView, bottomBarIcon2, 16, aLambdaS908S0100000_24, BottomBarItemTag.LeftIcon);
            }
        }
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        BottomBarContent bottomBarContent = null;
        if (duxTextView != null) {
            if (bottomBarInfo != null && (bottomBarTitle = bottomBarInfo.title) != null) {
                if (StringUtilsKt.isNonNullOrEmpty(bottomBarTitle.text)) {
                    duxTextView.setVisibility(0);
                    duxTextView.setText(bottomBarTitle.text);
                } else {
                    duxTextView.setVisibility(8);
                }
                int i3 = bottomBarTitle.fontSize;
                if (i3 <= 0) {
                    i3 = 13;
                }
                duxTextView.setTextSize(0, LJJJZ(i3, BottomBarItemTag.LeftMainText));
                ALambdaS864S0100000_33 aLambdaS864S0100000_332 = new ALambdaS864S0100000_33(duxTextView, 288);
                if (StringUtilsKt.isNonNullOrEmpty(bottomBarTitle.fontColor)) {
                    try {
                        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bottomBarTitle.fontColor));
                        objCreateFailure = Unit.INSTANCE;
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.bo.fee55", "setit", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                        aLambdaS864S0100000_332.invoke();
                    }
                    Result.m1865boximpl(objCreateFailure);
                } else {
                    aLambdaS864S0100000_332.invoke();
                }
                if (bottomBarInfo == null || bottomBarInfo.viewType != 2) {
                    if (bottomBarTitle.bold == 1) {
                        typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
                    } else {
                        typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
                    }
                    duxTextView.setTypeface(typefaceDefaultFromStyle);
                }
            } else {
                duxTextView.setVisibility(8);
            }
        }
        DuxTextView duxTextView2 = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ods);
        if (duxTextView2 != null && (((iBottomBarProviderLJJLIIIJILLIZJL = LJJLIIIJILLIZJL()) != null && (bottomBarContentLJIIL = iBottomBarProviderLJJLIIIJILLIZJL.LJIIL(view, bottomBarInfo)) != null) || (bottomBarInfo != null && (bottomBarContentLJIIL = bottomBarInfo.mainContent) != null))) {
            LJJLIIIJLJLI(duxTextView2, bottomBarContentLJIIL, true);
        }
        IBottomBarProvider iBottomBarProviderLJJLIIIJILLIZJL2 = LJJLIIIJILLIZJL();
        if (iBottomBarProviderLJJLIIIJILLIZJL2 != null && (bottomBarContentLJI = iBottomBarProviderLJJLIIIJILLIZJL2.LJI(bottomBarInfo)) != null) {
            bottomBarContent = bottomBarContentLJI;
        } else if (bottomBarInfo != null) {
            bottomBarContent = bottomBarInfo.subContent;
        }
        LJJJJZI(bottomBarContent);
        SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z0k);
        if (smartImageView2 == null) {
            i = 8;
        } else {
            ALambdaS256S0300000_33 aLambdaS256S0300000_33 = new ALambdaS256S0300000_33(bottomBarInfo, (BottomBarInfo) this, (FeedCommonBottomBarPresenter) new ALambdaS903S0100000_19(this, 449), (Function1<? super SmartImageView, Unit>) 7);
            if (bottomBarInfo != null && (bottomBarIcon = bottomBarInfo.tailIcon) != null) {
                i = 8;
                LJJLIIJ(smartImageView2, bottomBarIcon, 8, aLambdaS256S0300000_33, BottomBarItemTag.RightIcon);
            } else {
                i = 8;
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z0c);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS18S0200000_4(this, bottomBarInfo, 135));
            }
        }
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.gaw);
        if (imageView2 != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.f51)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ods)) != null && bottomBarInfo != null && (bottomBarSeparator = bottomBarInfo.dotSeparator) != null) {
            if (bottomBarSeparator.show != 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getVisibility() == 0 && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getVisibility() == 0) {
                textView.setVisibility(i);
                i2 = 0;
                imageView2.setVisibility(i2);
                if (StringUtilsKt.isNonNullOrEmpty(bottomBarSeparator.diffChar) && bottomBarSeparator.show == 1) {
                    imageView2.setVisibility(i);
                    textView.setVisibility(0);
                    textView.setText(bottomBarSeparator.diffChar);
                }
            } else {
                textView.setVisibility(i);
                i2 = 8;
                imageView2.setVisibility(i2);
                if (StringUtilsKt.isNonNullOrEmpty(bottomBarSeparator.diffChar)) {
                    imageView2.setVisibility(i);
                    textView.setVisibility(0);
                    textView.setText(bottomBarSeparator.diffChar);
                }
            }
        }
        View view2 = this.y;
        if (view2 != null && (imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.z0k)) != null) {
            imageView.setVisibility(0);
        }
        View view3 = this.y;
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.z0c)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        }
    }

    public final void LJJLIIIJLJLI(DuxTextView duxTextView, BottomBarContent bottomBarContent, boolean z) {
        Object objCreateFailure;
        Typeface typefaceDefaultFromStyle;
        TextUtils.TruncateAt truncateAt;
        if (StringUtilsKt.isNonNullOrEmpty(bottomBarContent.text)) {
            duxTextView.setVisibility(0);
            duxTextView.setText(bottomBarContent.text);
        } else {
            duxTextView.setVisibility(8);
        }
        int i = bottomBarContent.fontSize;
        if (i <= 0) {
            i = 13;
        }
        duxTextView.setTextSize(0, LJJJZ(i, BottomBarItemTag.LeftMainText));
        ALambdaS144S0110000_33 aLambdaS144S0110000_33 = new ALambdaS144S0110000_33(z, duxTextView, 2);
        if (StringUtilsKt.isNonNullOrEmpty(bottomBarContent.fontColor)) {
            try {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(bottomBarContent.fontColor));
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bo.fee55", "sebarcon2v", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                aLambdaS144S0110000_33.invoke();
            }
            Result.m1865boximpl(objCreateFailure);
        } else {
            aLambdaS144S0110000_33.invoke();
        }
        BottomBarInfo bottomBarInfoLJJLIIIIJ = LJJLIIIIJ();
        if (bottomBarInfoLJJLIIIIJ == null || bottomBarInfoLJJLIIIIJ.viewType != 2) {
            if (bottomBarContent.bold == 1) {
                typefaceDefaultFromStyle = Typeface.defaultFromStyle(1);
            } else {
                typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
            }
            duxTextView.setTypeface(typefaceDefaultFromStyle);
        }
        if (bottomBarContent.truncate == 0) {
            truncateAt = null;
        } else if (bottomBarContent.ellipsis == 1) {
            truncateAt = TextUtils.TruncateAt.MIDDLE;
        } else {
            truncateAt = TextUtils.TruncateAt.END;
        }
        duxTextView.setEllipsize(truncateAt);
    }

    public final void LJJLIIJ(final SmartImageView smartImageView, BottomBarIcon bottomBarIcon, int i, final Function1<? super SmartImageView, Unit> function1, BottomBarItemTag bottomBarItemTag) {
        List<String> urlList;
        List<String> urlList2;
        String str;
        UrlModel urlModel = bottomBarIcon.iconUrl;
        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && (!urlList.isEmpty()) && bottomBarIcon.show == 1) {
            smartImageView.setVisibility(0);
            UrlModel urlModel2 = bottomBarIcon.iconUrl;
            if (urlModel2 != null && (urlList2 = urlModel2.getUrlList()) != null && (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList2)) != null) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display(new ImageDisplayListener() { // from class: X.05NC
                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageFailed(Uri uri, Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onRelease(Uri uri) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onStart(Uri uri, View view) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                    public final void onFailed(Uri uri, View view, Throwable th) {
                        function1.invoke(smartImageView);
                    }
                });
            }
        } else {
            function1.invoke(smartImageView);
        }
        if (smartImageView.getVisibility() == 0) {
            if (bottomBarIcon.width > 0 || bottomBarIcon.height > 0) {
                ViewGroup.LayoutParams layoutParams = smartImageView.getLayoutParams();
                int i2 = bottomBarIcon.width;
                if (i2 <= 0) {
                    i2 = i;
                }
                int i3 = bottomBarIcon.height;
                if (i3 > 0) {
                    i = i3;
                }
                layoutParams.width = LJJJLL(i2, bottomBarItemTag);
                layoutParams.height = LJJJLL(i, bottomBarItemTag);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            }
        }
    }
}
