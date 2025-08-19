package com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder;

import X.AbstractC1662280tFX;
import X.C1349370l6q;
import X.C1661240tDr;
import X.C1677480te3;
import X.C21629519e6;
import X.C2322821FpN;
import Y.ACListenerS43S0100000_6;
import Y.ATListenerS639S0100000_33;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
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
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.viewholder.LynxItemViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesContext;
import com.ss.android.ugc.aweme.utils.Logger;
import com.ss.ugc.aweme.ImageExtraStruct;
import com.ss.ugc.aweme.ImageUrlStruct;
import com.ss.ugc.aweme.PhotoModel;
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
public final class LynxItemViewHolder extends AbstractC1662280tFX {
    public final HunterCachePool k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public PhotoModel f9440m;
    public final HunterContainerView n;
    public final SmartImageView o;
    public long p;
    public final C2322821FpN q;
    public final Lazy r;

    @Override // X.AbstractC1662280tFX
    public final void LJI(boolean z) {
        this.j = false;
        EventCenter.unregisterJsEventSubscriber("localLife.getLeftBottomHeight", (C1677480te3) this.r.getValue());
        if (z) {
            this.n.destroy();
            this.l = 0;
        } else {
            this.n.LJIILL();
        }
    }

    public final void LJII(String str) {
        if (str == null) {
            this.o.setVisibility(8);
            return;
        }
        this.o.setVisibility(0);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
        lightenImageRequestBuilderLoad.into(this.o);
        lightenImageRequestBuilderLoad.display();
    }

    public final void LJIIIIZZ(int i, Throwable th) {
        String message;
        List<ImageUrlStruct> list;
        if (this.p < 0) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.p;
        this.p = -1L;
        HorizonImageLoadParams horizonImageLoadParams = new HorizonImageLoadParams();
        C1661240tDr c1661240tDr = this.e;
        horizonImageLoadParams.LIZ = c1661240tDr.LIZ;
        horizonImageLoadParams.LIZIZ = c1661240tDr.LIZJ.getEnterFrom();
        horizonImageLoadParams.LJFF = jCurrentTimeMillis;
        horizonImageLoadParams.LIZJ = i;
        int size = 0;
        horizonImageLoadParams.LIZLLL = 0;
        String aid = null;
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        horizonImageLoadParams.LJII = message;
        horizonImageLoadParams.LJ = this.h;
        Aweme aweme = this.e.LIZLLL;
        if (aweme != null && (list = aweme.images) != null) {
            size = list.size();
        }
        horizonImageLoadParams.LJIIJJI = size;
        Aweme aweme2 = this.e.LIZLLL;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        }
        horizonImageLoadParams.LJIIL = aid;
        horizonImageLoadParams.LJIL = C1349370l6q.LIZJ();
        horizonImageLoadParams.LJJ = 2;
        if (i == 0) {
            HorizonImageLoadListener horizonImageLoadListener = this.e.LJII;
            if (horizonImageLoadListener != null) {
                horizonImageLoadListener.onFailed(horizonImageLoadParams);
                return;
            }
            return;
        }
        HorizonImageLoadListener horizonImageLoadListener2 = this.e.LJII;
        if (horizonImageLoadListener2 == null) {
            return;
        }
        horizonImageLoadListener2.onCompleted(horizonImageLoadParams);
    }

    @Override // X.AbstractC1662280tFX
    public final void LIZLLL(PhotoModel photoModel, int i) {
        String str;
        String str2;
        String str3;
        ImageUrlStruct urlStruct;
        ImageExtraStruct imageExtraStruct;
        List<String> list;
        String str4;
        ImageUrlStruct urlStruct2;
        ImageExtraStruct imageExtraStruct2;
        ImageUrlStruct urlStruct3;
        ImageExtraStruct imageExtraStruct3;
        this.j = true;
        this.l = 0;
        this.f9440m = photoModel;
        this.h = i;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.d, new ATListenerS639S0100000_33(this, 3));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.d, new View.OnLongClickListener() { // from class: X.0B9J
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, C0B9J.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(C0B9J c0b9j, View view) {
                boolean zOnLongClick;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",3,");
                        sb.append(c0b9j.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.ui.pho3.vie.LynxItemViewHolder$bind$2", "com_ss_android_ugc_aweme_discover_mixfeed_ui_photosview_viewholder_LynxItemViewHolder$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                View.OnLongClickListener onLongClickListener = c0b9j.a.e.LJFF;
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, new ACListenerS43S0100000_6(this, 435));
        this.p = System.currentTimeMillis();
        int i2 = this.l;
        if (i2 != 1) {
            Map mapMutableMapOf = null;
            if (i2 != 2) {
                PhotoModel photoModel2 = this.f9440m;
                if (photoModel2 != null && (urlStruct3 = photoModel2.getUrlStruct()) != null && (imageExtraStruct3 = urlStruct3.imageExtra) != null) {
                    str = imageExtraStruct3.cardSchema;
                } else {
                    str = null;
                }
                PhotoModel photoModel3 = this.f9440m;
                if (photoModel3 != null && (urlStruct2 = photoModel3.getUrlStruct()) != null && (imageExtraStruct2 = urlStruct2.imageExtra) != null) {
                    str2 = imageExtraStruct2.cardData;
                } else {
                    str2 = null;
                }
                if (str != null && str2 != null) {
                    this.n.setVisibility(0);
                    this.o.setVisibility(8);
                    this.l = 1;
                    this.e.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("tryLoadLynx, ");
                    sb.append((String) null);
                    sb.append(", ");
                    this.e.getClass();
                    sb.append((String) null);
                    sb.append('}');
                    StringBuilderCache.release(sb);
                    IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
                    if (C21629519e6.LJJIJIIJIL(this.e.LIZLLL)) {
                        Pair[] pairArr = new Pair[1];
                        if (iPoiDCardServiceLJIJ != null && iPoiDCardServiceLJIJ.LIZ(this.e.LIZLLL)) {
                            str4 = ProfileManager.VERSION;
                        } else {
                            str4 = "0";
                        }
                        pairArr[0] = TuplesKt.to("poi_device_samecity", str4);
                        mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
                    }
                    HunterContainerView hunterContainerView = this.n;
                    Uri uri = Uri.parse(str);
                    Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                    hunterContainerView.LIZ(uri, new HunterDynamicData(str2, null, null, null, null, null, mapMutableMapOf, null, 958), new HunterConfig(null, null, null, this.k, false, null, null, 119), this.q);
                } else {
                    this.n.setVisibility(8);
                    PhotoModel photoModel4 = this.f9440m;
                    if (photoModel4 != null && (urlStruct = photoModel4.getUrlStruct()) != null && (imageExtraStruct = urlStruct.imageExtra) != null && (list = imageExtraStruct.backupUrlList) != null) {
                        str3 = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                    } else {
                        str3 = null;
                    }
                    LJII(str3);
                    LJIIIIZZ(0, null);
                }
            } else {
                LJIIIIZZ(1, null);
            }
        }
        EventCenter.registerJsEventSubscriber("localLife.getLeftBottomHeight", (C1677480te3) this.r.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.1FpN] */
    public LynxItemViewHolder(HunterCachePool cachePool, View view, C1661240tDr params, ISlidesContext slidesContext) {
        super(view, params, slidesContext);
        Intrinsics.checkNotNullParameter(cachePool, "cachePool");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(slidesContext, "slidesContext");
        this.k = cachePool;
        this.n = (HunterContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.kwb);
        this.o = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lgk);
        this.p = -1L;
        this.q = new IHunterAbility() { // from class: X.1FpN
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
                LynxItemViewHolder lynxItemViewHolder = this.a;
                lynxItemViewHolder.l = 2;
                lynxItemViewHolder.LJIIIIZZ(1, null);
            }

            @Override // com.bytedance.ies.hunter.ability.IHunterLifecycle
            public final void onLoadFail(Throwable th) {
                String message;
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
                LynxItemViewHolder lynxItemViewHolder = this.a;
                PhotoModel photoModel = lynxItemViewHolder.f9440m;
                if (photoModel != null && (urlStruct = photoModel.getUrlStruct()) != null && (imageExtraStruct = urlStruct.imageExtra) != null && (list = imageExtraStruct.backupUrlList) != null) {
                    str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) list);
                }
                lynxItemViewHolder.LJII(str);
                LynxItemViewHolder lynxItemViewHolder2 = this.a;
                lynxItemViewHolder2.l = 3;
                lynxItemViewHolder2.LJIIIIZZ(0, th);
            }
        };
        this.r = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS558S0200000_33(this, params, 13));
    }
}
