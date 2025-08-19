package com.ss.android.ugc.aweme.horizon.holder.lynx;

import X.AbstractC1663530tHY;
import X.C1349370l6q;
import X.C150700b8;
import X.C1656730t6a;
import X.C1677490te4;
import X.C21629519e6;
import X.C2322811FpM;
import Y.ACListenerS43S0100000_6;
import Y.ATListenerS639S0100000_33;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.horizon.base.model.BizModelData;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.IBulletPerfClient;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.base.HunterContainerView;
import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.ies.hunter.base.IHunterUri;
import com.bytedance.ies.hunter.cache.HunterCachePool;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.hunter.model.HunterBindParams;
import com.bytedance.ies.hunter.model.HunterCreateViewParams;
import com.bytedance.ies.hunter.model.HunterLoadParams;
import com.bytedance.ies.hunter.model.HunterProcessParams;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxInitDataWrapper;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.holder.lynx.HorizonLynxViewHolder;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.ugc.aweme.ImageExtraStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import defpackage.v2;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonLynxViewHolder extends AbstractC1663530tHY {
    public final HunterCachePool l;

    /* renamed from: m, reason: collision with root package name */
    public int f10406m;
    public final HunterContainerView n;
    public final SmartImageView o;
    public long p;
    public final LynxScalePresenter q;
    public final C2322811FpM r;
    public final Lazy s;

    public final void LIZJ(String str) {
        if (str == null) {
            this.o.setVisibility(8);
            return;
        }
        this.o.setVisibility(0);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.into(this.o);
        lightenImageRequestBuilderLoad.display();
    }

    @Override // X.AbstractC1663530tHY, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        this.q.LIZLLL(z);
        EventCenter.unregisterJsEventSubscriber("localLife.getLeftBottomHeight", (C1677490te4) this.s.getValue());
        if (z) {
            this.n.destroy();
            this.f10406m = 0;
        } else {
            this.n.LJIILL();
        }
    }

    @Override // X.AbstractC1663530tHY, X.InterfaceC1663700tHp
    public final /* bridge */ /* synthetic */ void LIZIZ(Object obj, int i) {
        LIZIZ((CommonHorizonStruct) obj, i);
    }

    public final void LJ(int i, Throwable th) {
        String message;
        List<ImageUrlStruct> list;
        if (this.p < 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.p;
        this.p = -1L;
        HorizonImageLoadParams horizonImageLoadParams = new HorizonImageLoadParams();
        horizonImageLoadParams.LIZ = this.k.getEventType();
        horizonImageLoadParams.LIZIZ = this.k.LIZIZ().LJJJ.ordinal();
        horizonImageLoadParams.LJFF = jCurrentTimeMillis;
        horizonImageLoadParams.LIZJ = i;
        int size = 0;
        horizonImageLoadParams.LIZLLL = 0;
        String aid = null;
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        horizonImageLoadParams.LJII = message;
        horizonImageLoadParams.LJ = this.f;
        Aweme aweme = this.k.getAweme();
        if (aweme != null && (list = aweme.images) != null) {
            size = list.size();
        }
        horizonImageLoadParams.LJIIJJI = size;
        Aweme aweme2 = this.k.getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        horizonImageLoadParams.LJIIL = aid;
        horizonImageLoadParams.LJIL = C1349370l6q.LIZJ();
        horizonImageLoadParams.LJJ = 2;
        if (i == 0) {
            HorizonImageLoadListener horizonImageLoadListener = this.k.LJJIII;
            if (horizonImageLoadListener != null) {
                horizonImageLoadListener.onFailed(horizonImageLoadParams);
                return;
            }
            return;
        }
        HorizonImageLoadListener horizonImageLoadListener2 = this.k.LJJIII;
        if (horizonImageLoadListener2 == null) {
            return;
        }
        horizonImageLoadListener2.onCompleted(horizonImageLoadParams);
    }

    @Override // X.AbstractC1663530tHY
    /* renamed from: LIZ */
    public final void LIZIZ(CommonHorizonStruct data, int i) {
        String str;
        String str2;
        String str3;
        CommonHorizonStruct commonHorizonStruct;
        ImageUrlStruct urlStruct;
        ImageExtraStruct imageExtraStruct;
        List<String> list;
        BizModelData bizModelDataLIZ;
        String str4;
        String aid;
        Map mapMutableMapOf;
        C1656730t6a c1656730t6a;
        VideoItemParams videoItemParams;
        CommonHorizonStruct commonHorizonStruct2;
        ImageUrlStruct urlStruct2;
        ImageExtraStruct imageExtraStruct2;
        CommonHorizonStruct commonHorizonStruct3;
        ImageUrlStruct urlStruct3;
        ImageExtraStruct imageExtraStruct3;
        Intrinsics.checkNotNullParameter(data, "data");
        this.q.LJIIIIZZ(data, i);
        this.f10406m = 0;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.a, new ATListenerS639S0100000_33(this, 7));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.a, new View.OnLongClickListener() { // from class: X.0BJR
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C0BJR.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C0BJR c0bjr, View view) {
                boolean zOnLongClick;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0bjr.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hor.hol.ly.HorizonLynxViewHolder$onBind$2", "com_ss_android_ugc_aweme_horizon_holder_lynx_HorizonLynxViewHolder$onBind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                View.OnLongClickListener onLongClickListener = c0bjr.a.k.LJIIL;
                if (onLongClickListener != null) {
                    zOnLongClick = onLongClickListener.onLongClick(view);
                } else {
                    zOnLongClick = false;
                }
                Boolean boolValueOf = Boolean.valueOf(zOnLongClick);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS43S0100000_6(this, 489));
        this.p = System.currentTimeMillis();
        int i2 = this.f10406m;
        if (i2 != 1) {
            HunterCachePool hunterCachePool = null;
            if (i2 != 2) {
                HorizonStruct horizonStruct = this.g;
                if ((horizonStruct instanceof CommonHorizonStruct) && (commonHorizonStruct3 = (CommonHorizonStruct) horizonStruct) != null && (urlStruct3 = commonHorizonStruct3.getUrlStruct()) != null && (imageExtraStruct3 = urlStruct3.imageExtra) != null) {
                    str = imageExtraStruct3.cardSchema;
                } else {
                    str = null;
                }
                HorizonStruct horizonStruct2 = this.g;
                if ((horizonStruct2 instanceof CommonHorizonStruct) && (commonHorizonStruct2 = (CommonHorizonStruct) horizonStruct2) != null && (urlStruct2 = commonHorizonStruct2.getUrlStruct()) != null && (imageExtraStruct2 = urlStruct2.imageExtra) != null) {
                    str2 = imageExtraStruct2.cardData;
                } else {
                    str2 = null;
                }
                if (str != null && str2 != null) {
                    this.n.setVisibility(0);
                    this.o.setVisibility(8);
                    this.f10406m = 1;
                    CommonHorizonModel commonHorizonModel = this.k.LJIJ;
                    if (commonHorizonModel != null) {
                        bizModelDataLIZ = commonHorizonModel.LIZ(C1656730t6a.LIZIZ);
                    } else {
                        bizModelDataLIZ = null;
                    }
                    if ((bizModelDataLIZ instanceof C1656730t6a) && (c1656730t6a = (C1656730t6a) bizModelDataLIZ) != null && (videoItemParams = c1656730t6a.LIZ) != null) {
                        str4 = videoItemParams.slidesLynxFontColor;
                    } else {
                        str4 = null;
                    }
                    ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("PhotoLeftGenericDescP");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryLoadLynx, ");
                    sb.append(str4);
                    sb.append(", ");
                    Aweme aweme = this.k.getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append('}');
                    eCLoggerTag.d(StringBuilderCache.release(sb));
                    if (str4 != null) {
                        mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("lynx_font_color", str4));
                    } else {
                        mapMutableMapOf = null;
                    }
                    IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
                    if (C21629519e6.LJJIJIIJIL(this.k.getAweme())) {
                        String str5 = ProfileManager.VERSION;
                        if (mapMutableMapOf == null) {
                            Pair[] pairArr = new Pair[1];
                            if (iPoiDCardServiceLJIJ == null || !iPoiDCardServiceLJIJ.LIZ(this.k.getAweme())) {
                                str5 = "0";
                            }
                            pairArr[0] = TuplesKt.to("poi_device_samecity", str5);
                            mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                        } else {
                            if (iPoiDCardServiceLJIJ == null || !iPoiDCardServiceLJIJ.LIZ(this.k.getAweme())) {
                                str5 = "0";
                            }
                            mapMutableMapOf.put("poi_device_samecity", str5);
                        }
                    }
                    HunterContainerView hunterContainerView = this.n;
                    Uri uri = Uri.parse(str);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    HunterDynamicData hunterDynamicData = new HunterDynamicData(str2, null, null, null, null, null, mapMutableMapOf, null, 958);
                    if (!C150700b8.LIZ) {
                        hunterCachePool = this.l;
                    }
                    hunterContainerView.LIZ(uri, hunterDynamicData, new HunterConfig(null, null, null, hunterCachePool, false, null, null, 119), this.r);
                } else {
                    this.n.setVisibility(8);
                    HorizonStruct horizonStruct3 = this.g;
                    if ((horizonStruct3 instanceof CommonHorizonStruct) && (commonHorizonStruct = (CommonHorizonStruct) horizonStruct3) != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null && (imageExtraStruct = urlStruct.imageExtra) != null && (list = imageExtraStruct.backupUrlList) != null) {
                        str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                    } else {
                        str3 = null;
                    }
                    LIZJ(str3);
                    LJ(0, null);
                }
            } else {
                LJ(1, null);
            }
        }
        EventCenter.registerJsEventSubscriber("localLife.getLeftBottomHeight", (C1677490te4) this.s.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1FpM] */
    public HorizonLynxViewHolder(HunterCachePool cachePool, View itemView, CommonHorizonParams params) {
        super(itemView, params);
        Intrinsics.checkNotNullParameter(cachePool, "cachePool");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(params, "params");
        this.l = cachePool;
        this.n = (HunterContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kwb);
        this.o = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lgk);
        this.p = -1L;
        this.q = new LynxScalePresenter(this.j);
        this.r = new IHunterAbility() { // from class: X.1FpM
            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IAnnieXLifeCycle getAnnieXLifecycle() {
                return null;
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onDestroy() {
                IHunterAbility.DefaultImpls.onDestroy(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onJSRuntimeReady() {
                IHunterAbility.DefaultImpls.onJSRuntimeReady(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final String getAbilityId() {
                return IHunterAbility.DefaultImpls.getAbilityId(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletLifeCycle getBulletLifecycle() {
                return IHunterAbility.DefaultImpls.getBulletLifecycle(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final IBulletPerfClient getBulletPerfClient() {
                return IHunterAbility.DefaultImpls.getBulletPerfClient(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final List<View> getChildViews() {
                return IHunterAbility.DefaultImpls.getChildViews(this);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBind(HunterContext hunterContext) {
                IHunterAbility.DefaultImpls.onHunterBind(this, hunterContext);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindEnd(HunterBindParams hunterBindParams) {
                IHunterAbility.DefaultImpls.onHunterBindEnd(this, hunterBindParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterBindStart(HunterBindParams hunterBindParams) {
                IHunterAbility.DefaultImpls.onHunterBindStart(this, hunterBindParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewEnd(HunterCreateViewParams hunterCreateViewParams) {
                IHunterAbility.DefaultImpls.onHunterCreateViewEnd(this, hunterCreateViewParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterCreateViewStart(HunterCreateViewParams hunterCreateViewParams) {
                IHunterAbility.DefaultImpls.onHunterCreateViewStart(this, hunterCreateViewParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadEnd(HunterLoadParams hunterLoadParams) {
                IHunterAbility.DefaultImpls.onHunterLoadEnd(this, hunterLoadParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterLoadStart(HunterLoadParams hunterLoadParams) {
                IHunterAbility.DefaultImpls.onHunterLoadStart(this, hunterLoadParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void onHunterProcessContextProviderFactory(ContextProviderFactory contextProviderFactory) {
                IHunterAbility.DefaultImpls.onHunterProcessContextProviderFactory(this, contextProviderFactory);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessEnd(HunterProcessParams hunterProcessParams) {
                IHunterAbility.DefaultImpls.onHunterProcessEnd(this, hunterProcessParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessStart(HunterProcessParams hunterProcessParams) {
                IHunterAbility.DefaultImpls.onHunterProcessStart(this, hunterProcessParams);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessTemplateData(LynxInitDataWrapper lynxInitDataWrapper) {
                IHunterAbility.DefaultImpls.onHunterProcessTemplateData(this, lynxInitDataWrapper);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onHunterProcessUri(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.onHunterProcessUri(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final void processRawSchema(IHunterUri iHunterUri) {
                IHunterAbility.DefaultImpls.processRawSchema(this, iHunterUri);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            @Deprecated(message = "废弃，不建议使用")
            public final void LLIZ(Bundle bundle) {
                Intrinsics.checkNotNullParameter(bundle, "bundle");
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterAbility
            public final boolean matchRules(HunterContext hunterContext) {
                return IHunterAbility.DefaultImpls.matchRules(this, hunterContext);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadSuccess(String str) {
                IHunterAbility.DefaultImpls.onLoadSuccess(this, str);
                this.a.n.setVisibility(0);
                HorizonLynxViewHolder horizonLynxViewHolder = this.a;
                horizonLynxViewHolder.f10406m = 2;
                horizonLynxViewHolder.LJ(1, null);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadFail(Throwable th) {
                String message;
                CommonHorizonStruct commonHorizonStruct;
                ImageUrlStruct urlStruct;
                ImageExtraStruct imageExtraStruct;
                List<String> list;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lynx load fail, msg: ");
                String str = null;
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                Logger.i("LynxItemViewHolder", StringBuilderCache.release(sb));
                this.a.n.setVisibility(8);
                HorizonLynxViewHolder horizonLynxViewHolder = this.a;
                HorizonStruct horizonStruct = horizonLynxViewHolder.g;
                if ((horizonStruct instanceof CommonHorizonStruct) && (commonHorizonStruct = (CommonHorizonStruct) horizonStruct) != null && (urlStruct = commonHorizonStruct.getUrlStruct()) != null && (imageExtraStruct = urlStruct.imageExtra) != null && (list = imageExtraStruct.backupUrlList) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                }
                horizonLynxViewHolder.LIZJ(str);
                HorizonLynxViewHolder horizonLynxViewHolder2 = this.a;
                horizonLynxViewHolder2.f10406m = 3;
                horizonLynxViewHolder2.LJ(0, th);
            }
        };
        this.s = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS558S0200000_33(this, params, 39));
    }
}
