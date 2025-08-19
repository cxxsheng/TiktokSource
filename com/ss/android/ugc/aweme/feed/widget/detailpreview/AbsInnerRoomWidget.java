package com.ss.android.ugc.aweme.feed.widget.detailpreview;

import X.C0G0D;
import X.C0ZO6;
import X.C0ZVG;
import X.C13HE;
import X.C193I;
import X.C19810812Wh;
import X.C19810912Wi;
import X.C1994307ko;
import X.C1EWD;
import X.C21400218iD;
import X.C21403418ij;
import X.C281670AuA;
import X.C282550Ava;
import X.C562730LvQ;
import X.C776450URc;
import X.C778450UYu;
import X.C920120ZwV;
import X.C922340a05;
import X.C922380a09;
import X.C922390a0A;
import X.C923080a1H;
import X.C923110a1K;
import X.C923120a1L;
import X.C923130a1M;
import X.C923140a1N;
import X.C923150a1O;
import X.C927100a7l;
import X.C927270a82;
import X.C927310a86;
import X.C927320a87;
import X.C927380a8D;
import X.C927390a8E;
import X.C927400a8F;
import X.C927410a8G;
import X.C927620a8b;
import X.C928740aAP;
import X.InterfaceC1616790s4A;
import X.InterfaceC1640410sgG;
import X.InterfaceC925600a5L;
import X.InterfaceC927350a8A;
import Y.AConsumerS106S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.distribution.LiveExternalScene;
import com.bytedance.android.livesdkapi.distribution.LiveExternalType;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.paramtransfer.produce.RoomParamsProduceManager;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ad.settings.SearchAdParamsInterceptEnable;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commercialize.feed.AdReRankFeedMode;
import com.ss.android.ugc.aweme.commercialize.feed.IAdGapInfoLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.commercialize.service.SendTrackServiceImpl;
import com.ss.android.ugc.aweme.commercialize.util.AdGapInfoLogUtils;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolderProducerParams;
import com.ss.android.ugc.aweme.feed.event.DeleteAwemeEvent;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.ClientAdsStrategy;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.viewholder.DetailPreviewLiveViewHolder;
import com.ss.android.ugc.aweme.live.ILive;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.combine.roomenter.enterparam.EntranceTag;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.live_ad.ab.HotsoonRSingleRowAdEventAB;
import com.ss.android.ugc.aweme.live_ad.ab.HotsoonRSingleRowDelayClickExperiment;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.pendant.IPendantFactory;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public abstract class AbsInnerRoomWidget extends VHWidget {
    public C927310a86 D;
    public C281670AuA E;
    public RemoteImageView o;
    public Aweme p;
    public Room q;

    /* renamed from: t, reason: collision with root package name */
    public long f10183t;
    public boolean u;
    public Disposable v;
    public Disposable w;
    public boolean x;
    public C0ZVG y;
    public Bundle z;
    public final Lazy r = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 722));
    public final JSONObject s = new JSONObject();
    public boolean A = true;
    public String B = "";
    public final Lazy C = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 482));

    @Subscribe
    public final void onDeleteAwemeEvent(DeleteAwemeEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final int zh() {
        return R.id.o6f;
    }

    public final String Di() throws NumberFormatException {
        long j;
        String idStr;
        int iHashCode = Eh().hashCode();
        Room room = this.q;
        if (room != null && (idStr = room.getIdStr()) != null) {
            j = Long.parseLong(idStr);
        } else {
            j = 0;
        }
        return C922340a05.LIZLLL(iHashCode, j);
    }

    public final boolean Ii() {
        AwemeRawAd awemeRawAdLIZIZ;
        Aweme aweme = this.p;
        if (aweme == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || awemeRawAdLIZIZ.getAdStyleType() != 8) {
            return false;
        }
        return true;
    }

    public final boolean Ki() throws NumberFormatException {
        String strDi = Di();
        C927310a86 c927310a86 = this.D;
        if (c927310a86 == null || !c927310a86.LJJJJLI(strDi)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        C281670AuA c281670AuA;
        C927310a86 c927310a86;
        InterfaceC927350a8A interfaceC927350a8A;
        if (C927380a8D.LIZIZ() && (c281670AuA = this.E) != null && (c927310a86 = this.D) != null && (interfaceC927350a8A = c927310a86.LIZIZ) != null) {
            interfaceC927350a8A.LJJJLZIJ(c281670AuA);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void Zh() {
        C281670AuA c281670AuA;
        C927310a86 c927310a86;
        InterfaceC927350a8A interfaceC927350a8A;
        if (C927380a8D.LIZIZ() && (c281670AuA = this.E) != null && (c927310a86 = this.D) != null && (interfaceC927350a8A = c927310a86.LIZIZ) != null) {
            interfaceC927350a8A.LJJJLL(c281670AuA);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        C927310a86 c927310a86 = this.D;
        if (c927310a86 != null) {
            c927310a86.release();
        }
        this.D = null;
    }

    public final boolean Hi() {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        Aweme aweme = this.p;
        if (aweme != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ3.getAdStyleType() == 10) {
            return true;
        }
        Aweme aweme2 = this.p;
        if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ2.getAdStyleType() == 21) {
            return true;
        }
        Aweme aweme3 = this.p;
        if (aweme3 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && awemeRawAdLIZIZ.getAdStyleType() == 26) {
            return true;
        }
        return false;
    }

    public final boolean Li() {
        Aweme aweme = this.p;
        if (aweme != null && aweme.isAd()) {
            if (Ii() || Hi() || Intrinsics.areEqual(this.B, "search_order_center_tab_shop") || Intrinsics.areEqual(this.B, "ecom_search_except_search_order_center_shop")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void yi() {
        Activity activity;
        Activity activity2;
        Context context = this.context;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && !activity.isFinishing()) {
            Ni("lifecycleCallback, finishActivity ");
            Context context2 = this.context;
            if ((context2 instanceof Activity) && (activity2 = (Activity) context2) != null) {
                activity2.finish();
            }
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void hi() throws JSONException {
        super.hi();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewHolderUnSelected,  ");
        sb.append(hashCode());
        Ni(StringBuilderCache.release(sb));
        if (Li() && this.u) {
            vi(this, "break", null, System.currentTimeMillis() - this.f10183t, this.s, 2);
        }
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.w;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        wi(0, "onViewHolderUnSelect");
        this.z = null;
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void ti() throws NumberFormatException {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unBind ");
        sb.append(hashCode());
        Ni(StringBuilderCache.release(sb));
        EventBusWrapper.unregister(this);
        C927310a86 c927310a86 = this.D;
        if (c927310a86 != null) {
            String uniqueKey = Di();
            C927390a8E c927390a8E = C927380a8D.LIZ;
            if (c927390a8E != null && c927390a8E.LJII() && c927390a8E != null && c927390a8E.LJI()) {
                z = true;
            } else {
                z = false;
            }
            Intrinsics.checkNotNullParameter(uniqueKey, "uniqueKey");
            InterfaceC927350a8A interfaceC927350a8A = c927310a86.LIZIZ;
            if (interfaceC927350a8A != null) {
                interfaceC927350a8A.LJJJJZI(uniqueKey, z);
            }
        }
        this.z = null;
        this.E = null;
        if (!C927380a8D.LIZJ()) {
            this.D = null;
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            }
        }
        wi(0, "unBind");
    }

    public final String zi() {
        C562730LvQ c562730LvQ = C1994307ko.b;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        c562730LvQ.getClass();
        FeedParam feedParamLIZ = C562730LvQ.LIZ(context);
        if (feedParamLIZ.isHotSpot() && !Intrinsics.areEqual(feedParamLIZ.getEventType(), "trending_page") && !Intrinsics.areEqual(feedParamLIZ.getEventType(), "trending_detail_subpage")) {
            VHPreviewContext vHPreviewContextEh = Eh();
            vHPreviewContextEh.getClass();
            vHPreviewContextEh.v1 = "draw";
        }
        if (TextUtils.equals(feedParamLIZ.getNearbyInnerPageSearchType(), "from_nearby_inner_page")) {
            VHPreviewContext vHPreviewContextEh2 = Eh();
            vHPreviewContextEh2.getClass();
            vHPreviewContextEh2.v1 = "draw";
        }
        if (!TextUtils.equals(Eh().v1, "click")) {
            return "draw";
        }
        return Eh().v1;
    }

    public final void xi() {
        boolean z;
        boolean z2;
        boolean z3;
        C920120ZwV c920120ZwV;
        if (!LiveOuterService.LLLLLLIL().LIZIZ()) {
            return;
        }
        int iHashCode = this.context.hashCode();
        C778450UYu c778450UYu = new C778450UYu(LiveExternalScene.SCENE_PREVIEW_DETAIL, LiveExternalType.Single);
        C776450URc liveExternalConfig = (C776450URc) this.C.getValue();
        Intrinsics.checkNotNullParameter(liveExternalConfig, "liveExternalConfig");
        c778450UYu.LIZ.LIZJ = liveExternalConfig;
        C927390a8E c927390a8E = C927380a8D.LIZ;
        boolean z4 = false;
        if (c927390a8E != null && c927390a8E.LJII() && c927390a8E != null && c927390a8E.LIZIZ()) {
            z = true;
        } else {
            z = false;
        }
        c778450UYu.LIZ.LIZLLL = z;
        if (C927380a8D.LIZJ() && C927380a8D.LIZ() && c927390a8E != null && c927390a8E.LJ()) {
            z2 = true;
        } else {
            z2 = false;
        }
        c778450UYu.LIZ.LJ = z2;
        if (C927380a8D.LIZJ() && C927380a8D.LIZ() && c927390a8E != null && c927390a8E.LJ()) {
            z3 = true;
        } else {
            z3 = false;
        }
        c778450UYu.LIZ.LJFF = z3;
        if (C927380a8D.LIZJ() && C927380a8D.LIZ() && c927390a8E != null && c927390a8E.LIZ()) {
            z4 = true;
        }
        if (z4) {
            C282550Ava c282550Ava = c778450UYu.LIZ;
            c282550Ava.getClass();
            c282550Ava.LJI = "p1";
        } else {
            C282550Ava c282550Ava2 = c778450UYu.LIZ;
            c282550Ava2.getClass();
            c282550Ava2.LJI = "all";
        }
        this.D = C927320a87.LIZ(iHashCode, c778450UYu);
        VHPreviewContext vHPreviewContextEh = Eh();
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            c920120ZwV.C2 = this.D;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x020e  */
    @Override // com.bytedance.livesdk.preview.base.VHWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void gi() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.detailpreview.AbsInnerRoomWidget.gi():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0332 A[PHI: r0
      0x0332: PHI (r0v62 java.lang.String) = (r0v61 java.lang.String), (r0v66 java.lang.String) binds: [B:129:0x0319, B:127:0x0313] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:159:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x03e6  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x03f4  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x043e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.os.Bundle sx() {
        /*
            Method dump skipped, instructions count: 1123
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.detailpreview.AbsInnerRoomWidget.sx():android.os.Bundle");
    }

    public final FragmentManager Ci(FragmentActivity fragmentActivity) {
        Fragment fragment;
        FragmentManager fragmentManager;
        if (Intrinsics.areEqual(this.B, "immersive_product_flow_page")) {
            VideoViewHolderProducerParams videoViewHolderProducerParams = (VideoViewHolderProducerParams) this.r.getValue();
            if (videoViewHolderProducerParams == null || (fragment = videoViewHolderProducerParams.LJ) == null || (fragmentManager = fragment.getFragmentManager()) == null) {
                FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                return supportFragmentManager;
            }
            return fragmentManager;
        }
        FragmentManager supportFragmentManager2 = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNull(supportFragmentManager2);
        return supportFragmentManager2;
    }

    public final void Ni(String str) {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", holder roomId = ");
        Room room = this.q;
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        C1EWD.LIZJ(4, "AbsInnerRoomWidget", StringBuilderCache.release(sb));
    }

    public final void Mi(boolean z) {
        String creativeIdStr;
        List<String> urlList;
        Long creativeId;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        UrlModel clickTrackUrlList;
        AwemeRawAd awemeRawAdLIZIZ4;
        Aweme aweme = this.p;
        if (aweme == null || (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeIdStr = awemeRawAdLIZIZ4.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        C21403418ij.LIZJ(creativeIdStr, this.s);
        vi(this, "click", UGCMonitor.TYPE_VIDEO, 0L, this.s, 4);
        ISendTrackService iSendTrackServiceLJIIIIZZ = C21400218iD.LJIIIIZZ();
        Aweme aweme2 = this.p;
        String logExtra = null;
        if (aweme2 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (clickTrackUrlList = awemeRawAdLIZIZ3.getClickTrackUrlList()) != null) {
            urlList = clickTrackUrlList.getUrlList();
        } else {
            urlList = null;
        }
        Aweme aweme3 = this.p;
        if (aweme3 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
            creativeId = awemeRawAdLIZIZ2.getCreativeId();
        } else {
            creativeId = null;
        }
        Aweme aweme4 = this.p;
        if (aweme4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) != null) {
            logExtra = awemeRawAdLIZIZ.getLogExtra();
        }
        ((SendTrackServiceImpl) iSendTrackServiceLJIIIIZZ).track("click", urlList, creativeId, logExtra);
        if (z) {
            vi(this, "live_click_source", null, 0L, this.s, 6);
        } else {
            vi(this, "live_click_source", UGCMonitor.TYPE_VIDEO, 0L, this.s, 4);
        }
    }

    public final String Ai(FeedParam feedParam) {
        Long lValueOf;
        AwemeRawAd awemeRawAdLIZIZ;
        AdEventData adEventData;
        String strLJJIIJ = this.B;
        if (TextUtils.equals(strLJJIIJ, "challenge")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("live_");
            sb.append(strLJJIIJ);
            strLJJIIJ = StringBuilderCache.release(sb);
        }
        if (TextUtils.equals(strLJJIIJ, "homepage_video_hotsoon")) {
            strLJJIIJ = "homepage_hot";
        }
        if (Li()) {
            Aweme aweme = this.p;
            if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (adEventData = awemeRawAdLIZIZ.getAdEventData()) != null) {
                lValueOf = Long.valueOf(adEventData.getDocId());
            } else {
                lValueOf = null;
            }
            if (C0G0D.LJII(lValueOf) > 0) {
                SearchAdParamsInterceptEnable.LIZ.getClass();
                if (SearchAdParamsInterceptEnable.LIZ() && C193I.LJIIJJI(this.B)) {
                    if (strLJJIIJ == null) {
                        return "";
                    }
                    return strLJJIIJ;
                }
            }
            if (Ii()) {
                return "ad_feedslive_search";
            }
            return "ad_link_search";
        }
        if (LiveAdSupportService.LJIJ().LIZ(this.p) && !TextUtils.equals(this.B, "homepage_video_hotsoon")) {
            strLJJIIJ = CommonAdDataBaseUtils.LJJIIJ(this.p, this.B);
        }
        if (feedParam != null && feedParam.isCommerceHybridPage()) {
            return "order_center";
        }
        return strLJJIIJ;
    }

    public final void Gi(Bundle bundle) {
        Lazy lazy = ServiceCache.LIZ;
        InterfaceC925600a5L interfaceC925600a5L = (InterfaceC925600a5L) ServiceCache.LIZIZ(InterfaceC925600a5L.class);
        if (interfaceC925600a5L != null && ((Boolean) interfaceC925600a5L.getLiveSettingValue("live_room_params_transfer", Boolean.TRUE)).booleanValue()) {
            HashSet hashSet = new HashSet();
            if (Intrinsics.areEqual(zi(), "click")) {
                hashSet.add(EntranceTag.TAG_DETAIL_SEARCH_CLICK);
            } else if (Intrinsics.areEqual(zi(), "draw")) {
                hashSet.add(EntranceTag.TAG_DETAIL_SEARCH_DRAW);
            }
            Object obj = this.p;
            if (obj == null) {
                obj = this.q;
            }
            RoomParamsProduceManager roomParamsProduceManager = new RoomParamsProduceManager();
            roomParamsProduceManager.addRoomParamsProducers(CollectionsKt__CollectionsKt.mutableListOf(new C923110a1K(obj), new C922390a0A(obj), new C923120a1L(obj), new C923130a1M(obj), new C922380a09(obj), new C923080a1H(obj), new C923150a1O(obj), new C923140a1N(obj)));
            Function2<Set<?>, Bundle, Unit> onPutRoomParams = roomParamsProduceManager.getOnPutRoomParams();
            if (onPutRoomParams != null) {
                onPutRoomParams.invoke(hashSet, bundle);
            }
        }
    }

    public final void stopRoom(String from) {
        boolean zLIZ;
        Aweme aweme;
        String aid;
        IPendantFactory iPendantFactoryLJII;
        IVideoPendant iVideoPendantLIZIZ;
        InterfaceC1640410sgG liveGiftPlayControllerManager;
        Intrinsics.checkNotNullParameter(from, "from");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailPreviewLive, InnerRoomWidget : stopRoom ");
        sb.append(Ki());
        sb.append("   from : ");
        sb.append(from);
        sb.append("      containerView.visibility = ");
        sb.append(this.containerView.getVisibility());
        Ni(StringBuilderCache.release(sb));
        if (!Ki()) {
            return;
        }
        this.z = null;
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null && (liveGiftPlayControllerManager = liveService.getLiveGiftPlayControllerManager()) != null) {
            liveGiftPlayControllerManager.release(this.context.hashCode());
        }
        if (AppContextManager.INSTANCE.isDouyinLite() && (aweme = this.p) != null && (aid = aweme.getAid()) != null && (iPendantFactoryLJII = PendantFactoryImpl.LJII()) != null && (iVideoPendantLIZIZ = iPendantFactoryLJII.LIZIZ()) != null) {
            iVideoPendantLIZIZ.onStopPlayLive(aid);
        }
        EventBusWrapper.post(new C927100a7l(false));
        C927400a8F c927400a8F = C927410a8G.LIZ;
        if (c927400a8F != null) {
            zLIZ = c927400a8F.LIZ();
        } else {
            zLIZ = false;
        }
        C927310a86 c927310a86 = this.D;
        if (c927310a86 != null) {
            c927310a86.LJJJJZ(zLIZ);
        }
        VideoViewHolderProducerParams videoViewHolderProducerParams = (VideoViewHolderProducerParams) this.r.getValue();
        if (videoViewHolderProducerParams != null && videoViewHolderProducerParams.LJIIIZ == C927620a8b.LIZLLL) {
            DetailFeedManager detailFeedManager = DetailFeedManager.LIZ;
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            detailFeedManager.getClass();
            if (DetailFeedManager.LIZIZ(context)) {
                C928740aAP.LIZ = -1L;
            }
        }
    }

    public final void Oi(Bundle bundle) throws JSONException {
        String idStr;
        C927310a86 c927310a86;
        InterfaceC1640410sgG liveGiftPlayControllerManager;
        ILiveOuterService iLiveOuterServiceLLLLLLIL;
        ILive live;
        ILivePlayerService iLivePlayerServiceLivePlayerService;
        ILivePlayerClient clientWithIdentifier;
        int iIntValue;
        Aweme aweme;
        Long lValueOf;
        String ownerUserIdString;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        if (this.D == null) {
            xi();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailPreviewLive, InnerRoomWidget : startRoom   ");
        sb.append(Ki());
        sb.append("  containerView.visibility = ");
        sb.append(this.containerView.getVisibility());
        Ni(StringBuilderCache.release(sb));
        if (Ki()) {
            return;
        }
        if (TextUtils.equals(zi(), "draw")) {
            Integer num = Eh().n;
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            if (AppContextManager.INSTANCE.isHotsoon() && ((Boolean) HotsoonRSingleRowAdEventAB.LIZ.getValue()).booleanValue() && (aweme = this.p) != null && aweme.isAd() && AwemeRawAdExtensions.LIZIZ(aweme) != null) {
                JSONObject jSONObject = new JSONObject();
                Room room = this.q;
                if (room != null) {
                    lValueOf = Long.valueOf(room.getRoomId());
                } else {
                    lValueOf = null;
                }
                jSONObject.put("room_id", lValueOf);
                Room room2 = this.q;
                if (room2 != null) {
                    ownerUserIdString = room2.getOwnerUserIdString();
                } else {
                    ownerUserIdString = null;
                }
                jSONObject.put("anchor_id", ownerUserIdString);
                vi(this, "show", null, 0L, jSONObject, 6);
                ui(aweme, iIntValue);
                this.v = Observable.timer(((Number) HotsoonRSingleRowDelayClickExperiment.LIZ.getValue()).intValue(), TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS495S0200000_22(this, jSONObject, 100), 141));
            }
        }
        if (C927380a8D.LIZ()) {
            C281670AuA c281670AuA = this.E;
            if (c281670AuA != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putString("live.intent.extra.ENTER_TYPE", zi());
                Gi(bundle2);
                if (TextUtils.equals(zi(), "draw")) {
                    bundle2.putLong("live.intent.extra.EXTRA_USER_ACTION_ENTER_ROOM_START_TIME", System.currentTimeMillis());
                }
                Room room3 = this.q;
                if (room3 != null && (iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL()) != null && (live = iLiveOuterServiceLLLLLLIL.getLive()) != null && (iLivePlayerServiceLivePlayerService = live.livePlayerService()) != null && (clientWithIdentifier = iLivePlayerServiceLivePlayerService.getClientWithIdentifier(String.valueOf(room3.getId()))) != null && clientWithIdentifier.getStopBarrier() && clientWithIdentifier.isPlaying()) {
                    ArgumentsBuilder.buildCustomizeAudioRoomArgs(room3, bundle2);
                }
                sx().putAll(bundle2);
                c281670AuA.LJIIIIZZ = bundle2;
            }
        } else {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            Context context2 = this.context;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager fragmentManagerCi = Ci((FragmentActivity) context2);
            ViewGroup viewGroup = this.containerView;
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.widget.FrameLayout");
            FrameLayout frameLayout = (FrameLayout) viewGroup;
            Room room4 = this.q;
            if (room4 == null || (idStr = room4.getIdStr()) == null) {
                idStr = "";
            }
            C281670AuA c281670AuA2 = new C281670AuA(context, fragmentManagerCi, frameLayout, idStr, Di(), sx(), new C927270a82(this));
            c281670AuA2.LJII = this.q;
            this.E = c281670AuA2;
        }
        this.containerView.setVisibility(0);
        Lazy lazy = ServiceCache.LIZ;
        ILiveService liveService = ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getLiveService();
        if (liveService != null && (liveGiftPlayControllerManager = liveService.getLiveGiftPlayControllerManager()) != null) {
            int iHashCode = this.context.hashCode();
            Object obj = this.context;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            liveGiftPlayControllerManager.LIZIZ(iHashCode, (LifecycleOwner) obj);
        }
        C281670AuA c281670AuA3 = this.E;
        if (c281670AuA3 != null && (c927310a86 = this.D) != null) {
            c927310a86.LJJJJLL(c281670AuA3);
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public void Qh(Room room) {
        String str;
        Aweme aweme;
        String idStr;
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        InterfaceC927350a8A interfaceC927350a8A;
        String idStr2;
        C920120ZwV c920120ZwV;
        VideoViewHolderProducerParams videoViewHolderProducerParams = (VideoViewHolderProducerParams) this.r.getValue();
        RemoteImageView remoteImageView = null;
        if (videoViewHolderProducerParams != null) {
            str = videoViewHolderProducerParams.LJIIIIZZ;
        } else {
            str = null;
        }
        this.B = str;
        VHPreviewContext vHPreviewContextEh = Eh();
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        } else {
            aweme = null;
        }
        this.p = aweme;
        if (aweme != null) {
            this.q = AwemeUtilsKt.LIZ(aweme);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onBind roomId = ");
        Room room2 = this.q;
        String str2 = "";
        if (room2 == null || (idStr = room2.getIdStr()) == null) {
            idStr = "";
        }
        sb.append(idStr);
        sb.append(", hashCode = ");
        sb.append(hashCode());
        Ni(StringBuilderCache.release(sb));
        this.y = (C0ZVG) Nh(C0ZVG.class);
        ViewGroup viewGroup = this.containerView;
        viewGroup.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(viewGroup, "com.ss.android.ugc.aweme.feed.widget.detailpreview.AbsInnerRoomWidget.onBind()");
        this.A = DetailPreviewLiveViewHolder.u;
        EventBusWrapper.register(this);
        xi();
        if (C927380a8D.LIZ()) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            Context context2 = this.context;
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager fragmentManagerCi = Ci((FragmentActivity) context2);
            ViewGroup viewGroup2 = this.containerView;
            Intrinsics.checkNotNull(viewGroup2, "null cannot be cast to non-null type android.widget.FrameLayout");
            FrameLayout frameLayout = (FrameLayout) viewGroup2;
            Room room3 = this.q;
            if (room3 != null && (idStr2 = room3.getIdStr()) != null) {
                str2 = idStr2;
            }
            C281670AuA c281670AuA = new C281670AuA(context, fragmentManagerCi, frameLayout, str2, Di(), sx(), new C927270a82(this));
            c281670AuA.LJII = this.q;
            this.E = c281670AuA;
            C927310a86 c927310a86 = this.D;
            if (c927310a86 != null && (interfaceC927350a8A = c927310a86.LIZIZ) != null) {
                interfaceC927350a8A.LJJJZ(c281670AuA);
            }
        }
        View view = this.i;
        if (view != null) {
            remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v_5_res_0x7f0a9223);
        }
        this.o = remoteImageView;
        C927400a8F c927400a8F = C927410a8G.LIZ;
        if ((c927400a8F == null || !c927400a8F.LJ()) && !C927380a8D.LIZIZ()) {
            Room room4 = this.q;
            if (room4 != null) {
                final ImageModel cover = room4.getCover();
                final ImageModel imageModel = room4.background;
                RemoteImageView remoteImageView2 = this.o;
                if (remoteImageView2 != null) {
                    TimonTransmit.android_view_View_post(remoteImageView2, new Runnable() { // from class: X.0BPj
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RemoteImageView remoteImageView3 = this.a.o;
                            if (remoteImageView3 != null) {
                                ImageModel imageModel2 = imageModel;
                                ImageModel imageModel3 = cover;
                                if (imageModel2 != null) {
                                    UrlModel urlModel = new UrlModel();
                                    urlModel.setUrlList(imageModel2.getUrls());
                                    urlModel.setUri(imageModel2.getUri());
                                    FrescoHelper.LJIIJJI(urlModel, remoteImageView3);
                                    return;
                                }
                                if (imageModel3 != null) {
                                    float screenWidth = UIUtils.getScreenWidth(r3.context) / UIUtils.getScreenHeight(r3.context);
                                    UrlModel urlModel2 = new UrlModel();
                                    urlModel2.setUrlList(imageModel3.getUrls());
                                    urlModel2.setUri(imageModel3.getUri());
                                    FrescoHelper.LIZLLL(remoteImageView3, urlModel2, remoteImageView3.getWidth(), remoteImageView3.getHeight(), new C1776360wDX(screenWidth));
                                }
                            }
                        }
                    });
                }
            }
            C0ZVG c0zvg = this.y;
            if (c0zvg != null && (interfaceC1616790s4ABl1 = c0zvg.bl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS906S0100000_22(this, 490), 141))) != null) {
                autoDispose(disposableSubscribe);
                return;
            }
            return;
        }
        RemoteImageView remoteImageView3 = this.o;
        if (remoteImageView3 == null) {
            return;
        }
        remoteImageView3.setVisibility(8);
    }

    public final void wi(int i, String source) {
        RemoteImageView remoteImageView;
        Intrinsics.checkNotNullParameter(source, "source");
        C927400a8F c927400a8F = C927410a8G.LIZ;
        if ((c927400a8F == null || !c927400a8F.LJ()) && !C927380a8D.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("changeCoverStatus, visibility ");
            sb.append(i);
            sb.append(", source: ");
            sb.append(source);
            sb.append(' ');
            Ni(StringBuilderCache.release(sb));
            RemoteImageView remoteImageView2 = this.o;
            if ((remoteImageView2 != null && remoteImageView2.getVisibility() == i) || (remoteImageView = this.o) == null) {
                return;
            }
            remoteImageView.setVisibility(i);
        }
    }

    public static void ui(Aweme aweme, int i) {
        AwemeRawAd awemeRawAdLIZIZ;
        long jLongValue;
        Object objCreateFailure;
        int iIntValue;
        Integer originalItemGap;
        if (aweme == null || !aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null || !awemeRawAdLIZIZ.isFirstShow) {
            return;
        }
        Long adId = awemeRawAdLIZIZ.getAdId();
        if (adId != null) {
            jLongValue = adId.longValue();
        } else {
            jLongValue = 0;
        }
        String creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
        String str = "";
        if (creativeIdStr == null) {
            creativeIdStr = "";
        }
        try {
            String str2 = aweme.extraInfo;
            if (str2 == null) {
                str2 = "";
            }
            objCreateFailure = new JSONObject(str2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.w.detailpreview.AbsInnerRoomWidget", "adgapil", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String strOptString = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        JSONObject jSONObject = (JSONObject) objCreateFailure;
        if (jSONObject != null) {
            strOptString = jSONObject.optString("item_pitaya_param");
        }
        IAdGapInfoLogService iAdGapInfoLogServiceLIZJ = AdGapInfoLogUtils.LIZJ();
        String aid = aweme.getAid();
        if (aid != null) {
            str = aid;
        }
        String strValueOf = String.valueOf(jLongValue);
        String logExtra = awemeRawAdLIZIZ.getLogExtra();
        boolean zIsHardAd = awemeRawAdLIZIZ.isHardAd();
        int awemeType = aweme.getAwemeType();
        ClientAdsStrategy clientAdsStrategy = awemeRawAdLIZIZ.clientAdsStrategy;
        if (clientAdsStrategy != null && (originalItemGap = clientAdsStrategy.getOriginalItemGap()) != null) {
            iIntValue = originalItemGap.intValue();
        } else {
            iIntValue = 0;
        }
        iAdGapInfoLogServiceLIZJ.LIZIZ(new C13HE(str, strValueOf, creativeIdStr, logExtra, zIsHardAd ? 1 : 0, awemeType, iIntValue, aweme.getPullType(), aweme.getRequestId(), AwemeExtensionsKt.LIZLLL(aweme).getType(), i, System.currentTimeMillis(), strOptString), awemeRawAdLIZIZ.getRit(), Integer.valueOf(AdReRankFeedMode.VIDEO_IN_FEED.getMode()));
        awemeRawAdLIZIZ.isFirstShow = false;
    }

    public static void vi(AbsInnerRoomWidget absInnerRoomWidget, String str, String str2, long j, JSONObject jSONObject, int i) throws JSONException {
        int i2;
        boolean z;
        if ((i & 2) != 0) {
            str2 = null;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        if ((i & 8) != 0) {
            jSONObject = null;
        }
        Aweme aweme = absInnerRoomWidget.p;
        int searchPosition = -1;
        if (aweme != null) {
            i2 = aweme.originSearchPosition;
            searchPosition = aweme.getSearchPosition();
        } else {
            i2 = -1;
        }
        if (jSONObject != null) {
            jSONObject.put("init_pos", i2);
            jSONObject.put("show_pos", searchPosition);
            if (searchPosition != i2) {
                z = true;
            } else {
                z = false;
            }
            jSONObject.put("success_pitaya_re_rank", z);
        }
        C19810812Wh c19810812WhLIZ = C19810912Wi.LIZ();
        c19810812WhLIZ.LJ(absInnerRoomWidget.p);
        c19810812WhLIZ.LIZ = "draw_ad";
        c19810812WhLIZ.LIZIZ = str;
        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
            c19810812WhLIZ.LJIIIZ(str2);
        }
        if (j != 0) {
            c19810812WhLIZ.LIZLLL(j);
        }
        if (jSONObject != null) {
            c19810812WhLIZ.LIZIZ(jSONObject);
        }
        c19810812WhLIZ.LJIIJ(absInnerRoomWidget.context);
    }
}
