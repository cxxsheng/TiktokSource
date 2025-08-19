package kotlin.jvm.internal;

import X.AbstractC1531060ppt;
import X.C1526730piu;
import X.C1530670ppG;
import X.C1530940pph;
import X.C1531070ppu;
import X.C1534920pw7;
import X.C1535710pxO;
import X.C1551970qNc;
import X.C1573230qvu;
import X.C1574420qxp;
import X.InterfaceC1565110qio;
import X.InterfaceC21510018zv;
import X.ViewOnAttachStateChangeListenerC2343001Ggp;
import X.ViewOnAttachStateChangeListenerC2343011Ggq;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.anniex.ability.XBridgeHelper;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.preload.PaidOpenSchemaWithDataAbility;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.pollyfill.FetchTask;
import com.bytedance.forest.pollyfill.TTNetDepender;
import com.bytedance.forest.postprocessor.ForestPostProcessor;
import com.bytedance.forest.postprocessor.ProcessableData;
import com.bytedance.forest.utils.ResourcePool;
import com.bytedance.forest.utils.io.ForestConcurrentBuffer;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.lynx.LynxKitView;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.lynx.LynxBDXBridge;
import com.lynx.tasm.TemplateData;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ad.feed.lynx.FeedLynxAdLightFeedbackComponent;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdFullScreenCardComponent;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdFullScreenCardComponent$transformModel$1;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdLynxCardManager;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdMixCardComponent;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdMixCardComponent$transformModel$1;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.AdMixCardComponent$transformModel$2;
import com.ss.android.ugc.aweme.commercialize.feed.lynxcard.BaseLynxCardComponent;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.live.dsl.shelf.LiveLocalLifeShelfDSLEngine;
import com.ss.android.ugc.aweme.payment.feedrefresh.base.TicketEntrance;
import com.ss.android.ugc.aweme.payment.feedrefresh.preload.EntBillPreloadViewModel;
import com.ss.android.ugc.aweme.payment.feedrefresh.preload.IAPEntBillOpenWithDataComponent;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.io.InputStream;
import java.lang.ref.Reference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* loaded from: classes26.dex */
public class ALambdaS305S0300000_31 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS305S0300000_31(C1573230qvu c1573230qvu, Fragment fragment, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = c1573230qvu;
        this.l1 = fragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS305S0300000_31(PaidOpenSchemaWithDataAbility paidOpenSchemaWithDataAbility, Uri uri, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = paidOpenSchemaWithDataAbility;
        this.l1 = uri;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS305S0300000_31(TTNetDepender tTNetDepender, AbstractC1531060ppt abstractC1531060ppt, FetchTask fetchTask, int i) {
        super(0);
        this.$t = i;
        this.l2 = tTNetDepender;
        this.l1 = abstractC1531060ppt;
        this.l0 = fetchTask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS305S0300000_31(ForestConcurrentBuffer forestConcurrentBuffer, InputStream inputStream, Ref.ObjectRef objectRef, int i) {
        super(0);
        this.$t = i;
        this.l2 = forestConcurrentBuffer;
        this.l1 = inputStream;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS305S0300000_31(TempoView tempoView, TempoView tempoView2, Map<String, StretchNode> map, Ref.IntRef intRef) {
        super(0);
        this.$t = intRef;
        this.l2 = tempoView;
        this.l1 = tempoView2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS305S0300000_31(AdFullScreenCardComponent adFullScreenCardComponent, Fragment fragment, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = adFullScreenCardComponent;
        this.l1 = fragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS305S0300000_31(BaseLynxCardComponent baseLynxCardComponent, Fragment fragment, View view, int i) {
        super(0);
        this.$t = i;
        this.l2 = baseLynxCardComponent;
        this.l1 = fragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS305S0300000_31(IAPEntBillOpenWithDataComponent iAPEntBillOpenWithDataComponent, Uri uri, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l2 = iAPEntBillOpenWithDataComponent;
        this.l1 = uri;
        this.l0 = bundle;
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        XBridgeHelper.LIZJ((LynxBDXBridge) aLambdaS305S0300000_31.l0, (AnnieXLynxView) aLambdaS305S0300000_31.l2, (AnnieXLynxModel) aLambdaS305S0300000_31.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("another same request is executing, waiting for ");
        sb.append(((AbstractC1531060ppt) aLambdaS305S0300000_31.l1).LIZJ);
        sb.append(" finish");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        ((IBulletLifeCycle) aLambdaS305S0300000_31.l0).onKitViewCreate((Uri) aLambdaS305S0300000_31.l1, (LynxKitView) aLambdaS305S0300000_31.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        PaidOpenSchemaWithDataAbility paidOpenSchemaWithDataAbility = (PaidOpenSchemaWithDataAbility) aLambdaS305S0300000_31.l2;
        paidOpenSchemaWithDataAbility.e = Annie.LJIILJJIL(paidOpenSchemaWithDataAbility.a.getPaidScopeDataProvider().getActivityContext(), (Uri) aLambdaS305S0300000_31.l1, ((PaidOpenSchemaWithDataAbility) aLambdaS305S0300000_31.l2).i, (Bundle) aLambdaS305S0300000_31.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((TempoView) aLambdaS305S0300000_31.l2).getUrl());
        sb.append(":视图树缓存命中");
        sb.append(((Map) aLambdaS305S0300000_31.l1).size() - ((Ref.IntRef) aLambdaS305S0300000_31.l0).element);
        sb.append('/');
        sb.append(((Map) aLambdaS305S0300000_31.l1).size());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        AdFullScreenCardComponent adFullScreenCardComponent = (AdFullScreenCardComponent) aLambdaS305S0300000_31.l2;
        Fragment fragment = (Fragment) aLambdaS305S0300000_31.l1;
        View view = (View) aLambdaS305S0300000_31.l0;
        adFullScreenCardComponent.getClass();
        return AdLynxCardManager.LJIILL(adFullScreenCardComponent.a.getAweme(), fragment, view, 23, "icon", null, false, adFullScreenCardComponent.LJJLIIIJJIZ(), adFullScreenCardComponent.H, 0, new AdFullScreenCardComponent$transformModel$1(adFullScreenCardComponent), new ALambdaS915S0100000_31(view, 142), adFullScreenCardComponent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        BaseLynxCardComponent baseLynxCardComponent = (BaseLynxCardComponent) aLambdaS305S0300000_31.l2;
        Fragment fragment = (Fragment) aLambdaS305S0300000_31.l1;
        View containerView = (View) aLambdaS305S0300000_31.l0;
        AdMixCardComponent adMixCardComponent = (AdMixCardComponent) baseLynxCardComponent;
        adMixCardComponent.getClass();
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        return AdLynxCardManager.LJIILL(adMixCardComponent.LJJLIIIJLJLI(), fragment, containerView, 13, "support_area", null, adMixCardComponent.LJJLJ(), adMixCardComponent.LJJLIIIJJIZ(), null, adMixCardComponent.a.LJII(), new AdMixCardComponent$transformModel$1(adMixCardComponent), new AdMixCardComponent$transformModel$2(adMixCardComponent), adMixCardComponent);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        C1573230qvu c1573230qvu = (C1573230qvu) aLambdaS305S0300000_31.l2;
        Fragment fragment = (Fragment) aLambdaS305S0300000_31.l1;
        View view = (View) aLambdaS305S0300000_31.l0;
        return AdLynxCardManager.LJIILL(c1573230qvu.a.getAweme(), fragment, view, 15, "timer_card", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("trigger_method", "turn")), false, c1573230qvu.LJJLIIIJJIZ(), null, 0, null, new ALambdaS915S0100000_31(view, 143), c1573230qvu);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS305S0300000_31 aLambdaS305S0300000_31) throws JSONException {
        ViewOnAttachStateChangeListenerC2343001Ggp viewOnAttachStateChangeListenerC2343001Ggp;
        Reference reference = (Reference) ((LinkedHashMap) ((LiveLocalLifeShelfDSLEngine) aLambdaS305S0300000_31.l2).LJIILIIL).get(((HashMap) aLambdaS305S0300000_31.l0).get("card_ref_key"));
        if (reference != null && (viewOnAttachStateChangeListenerC2343001Ggp = (ViewOnAttachStateChangeListenerC2343001Ggp) reference.get()) != null) {
            viewOnAttachStateChangeListenerC2343001Ggp.l2((Map) aLambdaS305S0300000_31.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("error occur in onPostProcess cause by ");
        sb.append(((Throwable) aLambdaS305S0300000_31.l1).getMessage());
        sb.append(" for ");
        sb.append(((ProcessableData) aLambdaS305S0300000_31.l0).LIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((ResourcePool) aLambdaS305S0300000_31.l2).LIZIZ);
        sb.append("]update from [");
        sb.append((C1530940pph) aLambdaS305S0300000_31.l1);
        sb.append("] to [");
        sb.append((C1530940pph) aLambdaS305S0300000_31.l0);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((ResourcePool) aLambdaS305S0300000_31.l2).LIZIZ);
        sb.append("]replacement reference mismatch, except [");
        sb.append((C1530940pph) aLambdaS305S0300000_31.l0);
        sb.append("] but received [");
        sb.append((C1530940pph) aLambdaS305S0300000_31.l1);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        ((InterfaceC21510018zv) aLambdaS305S0300000_31.l2).onEvent(new C1574420qxp(false));
        ((LokiComponentContextHolder) aLambdaS305S0300000_31.l0).LJ.LJIIIIZZ().LJFF((InterfaceC21510018zv) aLambdaS305S0300000_31.l2);
        ((InterfaceC1565110qio) aLambdaS305S0300000_31.l1).onSuccess("success");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS305S0300000_31 aLambdaS305S0300000_31) throws JSONException {
        ViewOnAttachStateChangeListenerC2343011Ggq viewOnAttachStateChangeListenerC2343011Ggq;
        Reference reference = (Reference) ((LinkedHashMap) ((com.bytedance.locallife.live.dsl.shelf.LiveLocalLifeShelfDSLEngine) aLambdaS305S0300000_31.l2).LJIILIIL).get(((HashMap) aLambdaS305S0300000_31.l0).get("card_ref_key"));
        if (reference != null && (viewOnAttachStateChangeListenerC2343011Ggq = (ViewOnAttachStateChangeListenerC2343011Ggq) reference.get()) != null) {
            viewOnAttachStateChangeListenerC2343011Ggq.l2((Map) aLambdaS305S0300000_31.l1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        Long adId;
        String creativeIdStr;
        BulletContainerView bulletContainerView = (BulletContainerView) aLambdaS305S0300000_31.l1;
        String templateUrl = ((AdLynxContainerModel) aLambdaS305S0300000_31.l0).getTemplateUrl();
        Intrinsics.checkNotNull(templateUrl);
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf("ad_commerce");
        Bundle bundle = ((FeedLynxAdLightFeedbackComponent) aLambdaS305S0300000_31.l2).D;
        Context context = ((BulletContainerView) aLambdaS305S0300000_31.l1).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Uri uriLIZIZ = BulletUriBuilder.LIZIZ(templateUrl, listListOf, bundle, new C1526730piu(context));
        Bundle bundle2 = ((FeedLynxAdLightFeedbackComponent) aLambdaS305S0300000_31.l2).D;
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        FeedLynxAdLightFeedbackComponent feedLynxAdLightFeedbackComponent = (FeedLynxAdLightFeedbackComponent) aLambdaS305S0300000_31.l2;
        AdLynxContainerModel adLynxContainerModel = (AdLynxContainerModel) aLambdaS305S0300000_31.l0;
        AwemeRawAd awemeRawAdLJJLIIIJLLLLLLLZ = feedLynxAdLightFeedbackComponent.LJJLIIIJLLLLLLLZ();
        String logExtra = null;
        if (awemeRawAdLJJLIIIJLLLLLLLZ != null) {
            adId = awemeRawAdLJJLIIIJLLLLLLLZ.getAdId();
        } else {
            adId = null;
        }
        String strValueOf = String.valueOf(adId);
        AwemeRawAd awemeRawAdLJJLIIIJLLLLLLLZ2 = feedLynxAdLightFeedbackComponent.LJJLIIIJLLLLLLLZ();
        if (awemeRawAdLJJLIIIJLLLLLLLZ2 != null) {
            creativeIdStr = awemeRawAdLJJLIIIJLLLLLLLZ2.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        String lynxRawData = adLynxContainerModel.getLynxRawData();
        AwemeRawAd awemeRawAdLJJLIIIJLLLLLLLZ3 = feedLynxAdLightFeedbackComponent.LJJLIIIJLLLLLLLZ();
        if (awemeRawAdLJJLIIIJLLLLLLLZ3 != null) {
            logExtra = awemeRawAdLJJLIIIJLLLLLLLZ3.getLogExtra();
        }
        contextProviderFactory.registerHolder(C1551970qNc.class, new C1551970qNc(strValueOf, creativeIdStr, lynxRawData, logExtra));
        bulletContainerView.loadUri(uriLIZIZ, bundle2, contextProviderFactory, (FeedLynxAdLightFeedbackComponent) aLambdaS305S0300000_31.l2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        VideoItemParams videoItemParams;
        String json;
        FragmentActivity nullableActivity = ((IAPEntBillOpenWithDataComponent) aLambdaS305S0300000_31.l2).getNullableActivity();
        if (nullableActivity != null) {
            IAPEntBillOpenWithDataComponent iAPEntBillOpenWithDataComponent = (IAPEntBillOpenWithDataComponent) aLambdaS305S0300000_31.l2;
            Uri uri = (Uri) aLambdaS305S0300000_31.l1;
            Bundle bundle = (Bundle) aLambdaS305S0300000_31.l0;
            if (iAPEntBillOpenWithDataComponent.LJJZ()) {
                ALog.i(iAPEntBillOpenWithDataComponent.LJL(), "receive openAnnieXCardFlow ,start useStandardAnnie open");
                String string = uri.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                String strReplace$default = StringsKt__StringsJVMKt.replace$default(string, "webcast_lynxview", "lynxview_popup", false, 4, (Object) null);
                Application application = nullableActivity.getApplication();
                String strLIZIZ = null;
                if (application != null) {
                    C1534920pw7 c1534920pw7 = new C1534920pw7();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    EntBillPreloadViewModel entBillPreloadViewModel = (EntBillPreloadViewModel) iAPEntBillOpenWithDataComponent.k.getValue();
                    if (entBillPreloadViewModel != null) {
                        Aweme currentAweme = iAPEntBillOpenWithDataComponent.getCurrentAweme();
                        TicketEntrance ticketEntrance = TicketEntrance.AUTO_SHOW;
                        IFeedViewHolder currentViewHolderP = iAPEntBillOpenWithDataComponent.a.getCurrentViewHolderP();
                        if (currentViewHolderP != null) {
                            videoItemParams = currentViewHolderP.getVideoItemParams();
                        } else {
                            videoItemParams = null;
                        }
                        Map mapYk1 = entBillPreloadViewModel.Yk1(currentAweme, ticketEntrance, videoItemParams);
                        if (mapYk1 != null) {
                            String strLJL = iAPEntBillOpenWithDataComponent.LJL();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onReceiveOpenFlow start find preload data for aid=");
                            Aweme currentAweme2 = iAPEntBillOpenWithDataComponent.getCurrentAweme();
                            if (currentAweme2 != null) {
                                strLIZIZ = currentAweme2.getAid();
                            }
                            sb.append(strLIZIZ);
                            sb.append(", useStandardAnnie = ");
                            sb.append(iAPEntBillOpenWithDataComponent.LJJZ());
                            ALog.i(strLJL, StringBuilderCache.release(sb));
                            Object obj = mapYk1.get("client_data_status_msg");
                            if (obj == null) {
                                obj = "no_status_msg";
                            }
                            try {
                                json = GsonUtil.toJson(mapYk1);
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pay.feedrefresh.pre1.IAPEntBillOpenWithDataComponent$onReceiveOpenFlow$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                                String strLJL2 = iAPEntBillOpenWithDataComponent.LJL();
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onReceiveOpenFlow update Json error,");
                                sb2.append(e);
                                ALog.e(strLJL2, StringBuilderCache.release(sb2));
                                json = "";
                            }
                            Intrinsics.checkNotNull(json);
                            if (json.length() > 0) {
                                c1534920pw7.LIZJ = TemplateData.fromString(json);
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                ALog.i(iAPEntBillOpenWithDataComponent.LJL(), "onReceiveOpenFlow update Json data Compleeeeeeeeeeeeete, clientDataStatusMsg = " + obj + ", cost = " + (jCurrentTimeMillis2 - jCurrentTimeMillis));
                            }
                            if (mapYk1.isEmpty() || !mapYk1.containsKey("client_data_status") || Intrinsics.areEqual(mapYk1.get("client_data_status"), "0")) {
                                ALog.i(iAPEntBillOpenWithDataComponent.LJL(), "onReceiveOpenFlow update Json data, but clientDataStatus 0, clientDataStatusMsg = " + obj);
                            }
                        }
                    }
                    AnnieX annieX = AnnieX.INSTANCE;
                    Uri uri2 = Uri.parse(strReplace$default);
                    Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                    annieX.getClass();
                    strLIZIZ = AnnieX.LIZIZ(application, "liveSaaS", uri2, c1534920pw7);
                }
                AnnieX annieX2 = AnnieX.INSTANCE;
                ALambdaS25S2200000_31 aLambdaS25S2200000_31 = new ALambdaS25S2200000_31(strReplace$default, strLIZIZ, nullableActivity, iAPEntBillOpenWithDataComponent, 5);
                annieX2.getClass();
                C1535710pxO c1535710pxOLIZ = AnnieX.LIZ(aLambdaS25S2200000_31);
                c1535710pxOLIZ.LIZLLL("annie_x_dialog");
                iAPEntBillOpenWithDataComponent.r = c1535710pxOLIZ;
            } else {
                iAPEntBillOpenWithDataComponent.q = Annie.LJIILJJIL(nullableActivity, uri, iAPEntBillOpenWithDataComponent.s, bundle);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS305S0300000_31 aLambdaS305S0300000_31) {
        CountDownLatch countDownLatch;
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int i = ((InputStream) aLambdaS305S0300000_31.l1).read(bArr);
                if (i < 0) {
                    break;
                }
                C1530670ppG c1530670ppG = ((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).g.LJI;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ready to write:[buffer:");
                sb.append(bArr);
                sb.append(", size:");
                sb.append(i);
                sb.append(']');
                C1530670ppG.LIZ(c1530670ppG, 3, "Concurrent", StringBuilderCache.release(sb), false, null, null, 56);
                C1531070ppu c1531070ppu = ((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).b;
                if (c1531070ppu == null) {
                    Intrinsics.throwNpe();
                }
                c1531070ppu.write(bArr, 0, i);
                CountDownLatch countDownLatch2 = (CountDownLatch) ((Ref.ObjectRef) aLambdaS305S0300000_31.l0).element;
                if (countDownLatch2 != null && countDownLatch2.getCount() == 1) {
                    C1530670ppG c1530670ppG2 = ((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).g.LJI;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("release firstReadLock by read ");
                    sb2.append(i);
                    C1530670ppG.LIZ(c1530670ppG2, 4, "Concurrent", StringBuilderCache.release(sb2), true, null, null, 48);
                }
                CountDownLatch countDownLatch3 = (CountDownLatch) ((Ref.ObjectRef) aLambdaS305S0300000_31.l0).element;
                if (countDownLatch3 != null) {
                    countDownLatch3.countDown();
                }
            }
            ((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).LIZ();
            if (!((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).d.compareAndSet(true, false)) {
                C1530670ppG c1530670ppG3 = ((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).g.LJI;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("incorrect state of inFulFilling:");
                sb3.append(((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).d.get());
                C1530670ppG.LIZ(c1530670ppG3, 5, "Concurrent", StringBuilderCache.release(sb3), false, null, null, 56);
                ((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).d.set(false);
            }
            countDownLatch = (CountDownLatch) ((Ref.ObjectRef) aLambdaS305S0300000_31.l0).element;
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.for2.ut.io.ForestConcurrentBuffer$tryLoadToMemory$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C1530670ppG c1530670ppG4 = ((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).g.LJI;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("read from ");
                sb4.append((InputStream) aLambdaS305S0300000_31.l1);
                sb4.append(" failed, cause by ");
                sb4.append(th.getMessage());
                C1530670ppG.LIZ(c1530670ppG4, 6, "Concurrent", StringBuilderCache.release(sb4), true, th, null, 32);
                ((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).e = th;
                ((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).close(true);
                if (!((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).d.compareAndSet(true, false)) {
                    C1530670ppG c1530670ppG5 = ((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).g.LJI;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("incorrect state of inFulFilling:");
                    sb5.append(((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).d.get());
                    C1530670ppG.LIZ(c1530670ppG5, 5, "Concurrent", StringBuilderCache.release(sb5), false, null, null, 56);
                    ((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).d.set(false);
                }
                countDownLatch = (CountDownLatch) ((Ref.ObjectRef) aLambdaS305S0300000_31.l0).element;
                if (countDownLatch != null) {
                }
            } catch (Throwable th2) {
                if (!((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).d.compareAndSet(true, false)) {
                    C1530670ppG c1530670ppG6 = ((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).g.LJI;
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("incorrect state of inFulFilling:");
                    sb6.append(((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).d.get());
                    C1530670ppG.LIZ(c1530670ppG6, 5, "Concurrent", StringBuilderCache.release(sb6), false, null, null, 56);
                    ((ForestConcurrentBuffer) aLambdaS305S0300000_31.l2).d.set(false);
                }
                CountDownLatch countDownLatch4 = (CountDownLatch) ((Ref.ObjectRef) aLambdaS305S0300000_31.l0).element;
                if (countDownLatch4 != null) {
                    countDownLatch4.countDown();
                }
                throw th2;
            }
        }
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS305S0300000_31(LynxBDXBridge lynxBDXBridge, AnnieXLynxView annieXLynxView, AnnieXLynxModel annieXLynxModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = lynxBDXBridge;
        this.l2 = annieXLynxView;
        this.l1 = annieXLynxModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS305S0300000_31(BulletContainerView bulletContainerView, AdLynxContainerModel adLynxContainerModel, FeedLynxAdLightFeedbackComponent feedLynxAdLightFeedbackComponent, int i) {
        super(0);
        this.$t = i;
        this.l1 = bulletContainerView;
        this.l0 = adLynxContainerModel;
        this.l2 = feedLynxAdLightFeedbackComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS305S0300000_31(IBulletLifeCycle iBulletLifeCycle, Uri uri, LynxKitView lynxKitView, int i) {
        super(0);
        this.$t = i;
        this.l0 = iBulletLifeCycle;
        this.l1 = uri;
        this.l2 = lynxKitView;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS305S0300000_31(com.bytedance.forest.utils.ResourcePool r3, X.C1530940pph r4, X.C1530940pph r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 4 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l2 = r3
            r1.l0 = r4
            r1.l1 = r5
            r0 = 0
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l2 = r3
            r1.l1 = r4
            r1.l0 = r5
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS305S0300000_31.<init>(com.bytedance.forest.utils.ResourcePool, X.0pph, X.0pph, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS305S0300000_31(InterfaceC21510018zv interfaceC21510018zv, LokiComponentContextHolder lokiComponentContextHolder, InterfaceC1565110qio interfaceC1565110qio, int i) {
        super(0);
        this.$t = i;
        this.l2 = interfaceC21510018zv;
        this.l0 = lokiComponentContextHolder;
        this.l1 = interfaceC1565110qio;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS305S0300000_31(LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine, LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine2, HashMap<String, Object> map, Map<String, ? extends Object> map2) {
        super(0);
        this.$t = map2;
        this.l2 = liveLocalLifeShelfDSLEngine;
        this.l0 = liveLocalLifeShelfDSLEngine2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS305S0300000_31(com.bytedance.locallife.live.dsl.shelf.LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine, com.bytedance.locallife.live.dsl.shelf.LiveLocalLifeShelfDSLEngine liveLocalLifeShelfDSLEngine2, HashMap<String, Object> map, Map<String, ? extends Object> map2) {
        super(0);
        this.$t = map2;
        this.l2 = liveLocalLifeShelfDSLEngine;
        this.l0 = liveLocalLifeShelfDSLEngine2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS305S0300000_31(Throwable th, ForestPostProcessor forestPostProcessor, ProcessableData processableData, int i) {
        super(0);
        this.$t = i;
        this.l1 = th;
        this.l2 = forestPostProcessor;
        this.l0 = processableData;
    }
}
