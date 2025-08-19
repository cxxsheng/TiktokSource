package com.ss.android.ugc.aweme.playlet.lynx_payment;

import X.C1348700l5l;
import X.C242600px;
import X.C892540Yt7;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS144S0100000_4;
import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.ThreadStrategyForRendering;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.playlet.lynx_payment.SeriesPaymentAnniexPresenter;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import com.ss.ugc.aweme.SeriesStatsStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes28.dex */
public final class SeriesPaymentAnniexPresenter extends C1348700l5l {
    public ViewGroup A;
    public FrameLayout B;
    public AnnieXLynxModel C;
    public final Aweme u;
    public AnnieXLynxView v;
    public final String w;
    public FrameLayout x;
    public View y;
    public Uri z;

    @Override // X.C1348700l5l
    public final void LJJIZ() {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS864S0100000_33(this, 944));
    }

    public final void LJJJIL() {
        boolean z;
        ViewGroup viewGroup;
        String string = this.z.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && this.C != null) {
            AnnieXLynxModel annieXLynxModel = this.C;
            if (annieXLynxModel != null) {
                ALog.i("SeriesPaymentAnniexPresenter", "initAnnieView start");
                try {
                    if (this.v == null) {
                        this.v = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, getQContext().context(), annieXLynxModel);
                    }
                    AnnieXLynxView annieXLynxView = this.v;
                    if (annieXLynxView != null) {
                        annieXLynxView.markOpenTime(annieXLynxModel, Long.valueOf(System.currentTimeMillis()));
                    }
                    AnnieXLynxView annieXLynxView2 = this.v;
                    if (annieXLynxView2 != null) {
                        annieXLynxView2.load(annieXLynxModel, new ContextProviderFactory(), new C892540Yt7(AFLambdaS391S0000000_33.get$arr$(229), (SeriesPaymentAnniexPresenter$initAnnieView$1$2) new Function2<Uri, Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.playlet.lynx_payment.SeriesPaymentAnniexPresenter$initAnnieView$1$2
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Uri uri, Throwable th) {
                                Uri uri2 = uri;
                                Throwable e = th;
                                Intrinsics.checkNotNullParameter(uri2, "uri");
                                Intrinsics.checkNotNullParameter(e, "e");
                                System.currentTimeMillis();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("onLoadFailFun");
                                sb.append(e);
                                ALog.e("SeriesPaymentAnniexPresenter", StringBuilderCache.release(sb));
                                return Unit.INSTANCE;
                            }
                        }));
                    }
                    try {
                        if (this.A == null) {
                            ALog.e("SeriesPaymentAnniexPresenter", "initAnnieView, annieContainer is null");
                            return;
                        }
                        AnnieXLynxView annieXLynxView3 = this.v;
                        ViewParent parent = null;
                        if (annieXLynxView3 != null) {
                            parent = annieXLynxView3.getParent();
                        }
                        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.v);
                        }
                        ViewGroup viewGroup2 = this.A;
                        if (viewGroup2 != null) {
                            viewGroup2.addView(this.v, -1, -1);
                        }
                        ViewGroup viewGroup3 = this.A;
                        if (viewGroup3 != null) {
                            viewGroup3.requestLayout();
                        }
                        AnnieXLynxView annieXLynxView4 = this.v;
                        if (annieXLynxView4 != null) {
                            annieXLynxView4.onShow();
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.lynx_payment.SeriesPaymentAnniexPresenter", "inannv", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("initAnnieView, addView error: ");
                        sb.append(e.getMessage());
                        ALog.e("SeriesPaymentAnniexPresenter", StringBuilderCache.release(sb));
                        return;
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pla2.lynx_payment.SeriesPaymentAnniexPresenter", "inannv", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("initAnnieView, createLynxView error: ");
                    sb2.append(e2.getMessage());
                    ALog.e("SeriesPaymentAnniexPresenter", StringBuilderCache.release(sb2));
                    return;
                }
            }
            return;
        }
        ALog.e("SeriesPaymentAnniexPresenter", "initAnnieView, currentUri is empty or model is null");
    }

    public final void LJJJJ() {
        Context context;
        String str;
        Long lValueOf;
        Long lValueOf2;
        FeedCardTemplateInfo feedCardTemplateInfo;
        SeriesStructV2 seriesStructV2;
        SeriesStatsStruct seriesStatsStruct;
        SeriesStructV2 seriesStructV22;
        SeriesStatsStruct seriesStatsStruct2;
        SeriesStructV2 seriesStructV23;
        UrlModel urlModel;
        List<String> urlList;
        String string = this.z.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (string.length() == 0) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processAnnieModel, currentUri: ");
        sb.append(this.z);
        ALog.i("SeriesPaymentAnniexPresenter", StringBuilderCache.release(sb));
        ViewGroup viewGroup = this.A;
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            AnnieX.INSTANCE.ensureLynxInitialized(context);
            AnnieXLynxModelBuilder annieXLynxModelBuilder = new AnnieXLynxModelBuilder("default_bid", new LinkedHashMap(), new LynxViewBuilderParams(false, ThreadStrategyForRendering.ALL_ON_UI, null, null, 0, 0, 1.0f, false, false, null, true, -1, -1, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.emptyMap(), null, false, true, false, false, null, false, 1.0f), false);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Aweme aweme = this.u;
            String str2 = null;
            if (aweme != null && (seriesStructV23 = aweme.seriesInfo) != null && (urlModel = seriesStructV23.coverUrl) != null && (urlList = urlModel.getUrlList()) != null) {
                str = urlList.get(0);
            } else {
                str = null;
            }
            linkedHashMap.put("previous_cover_url", str);
            Aweme aweme2 = this.u;
            if (aweme2 != null && (seriesStructV22 = aweme2.seriesInfo) != null && (seriesStatsStruct2 = seriesStructV22.stats) != null) {
                lValueOf = Long.valueOf(seriesStatsStruct2.updatedToEpisode);
            } else {
                lValueOf = null;
            }
            Aweme aweme3 = this.u;
            if (aweme3 != null && (seriesStructV2 = aweme3.seriesInfo) != null && (seriesStatsStruct = seriesStructV2.stats) != null) {
                lValueOf2 = Long.valueOf(seriesStatsStruct.totalEpisode);
            } else {
                lValueOf2 = null;
            }
            linkedHashMap.put("is_previous_episode_total_updated", Integer.valueOf(Intrinsics.areEqual(lValueOf, lValueOf2) ? 1 : 0));
            FeedEventCardInfo feedEventCardInfo = this.h.feedEventCardInfo;
            if (feedEventCardInfo != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null) {
                str2 = feedCardTemplateInfo.serverData;
            }
            linkedHashMap.put("server_data", str2);
            linkedHashMap.put("from_group_id", MobTrackerChain.Companion.LJI(this.g.getEventType(), "from_group_id"));
            TemplateData templateDataFromMap = TemplateData.fromMap(linkedHashMap);
            Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "fromMap(...)");
            this.C = annieXLynxModelBuilder.build(this.z, true, templateDataFromMap, null, "playlet");
        }
    }

    public SeriesPaymentAnniexPresenter(Aweme aweme) {
        this.u = aweme;
        String str = C242600px.LIZ;
        this.w = C242600px.LIZ;
        Uri uri = Uri.parse("");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        this.z = uri;
    }

    @Override // X.C1348700l5l
    public final void LJJIJLIJ(Fragment fragment) {
        if (fragment == null) {
            return;
        }
        ((FeedItemFragmentVM) ViewModelProviders.of(fragment).get(FeedItemFragmentVM.class)).b.observe(fragment, new AObjectS144S0100000_4(this, 255));
    }

    @Override // X.C1348700l5l
    public final void LJJIL(View view, VideoItemParams videoItemParams) {
        ViewGroup viewGroup;
        if (view instanceof ViewGroup) {
            viewGroup = (ViewGroup) view;
        } else {
            viewGroup = null;
        }
        this.A = viewGroup;
        FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0u8A
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                FrameLayout frameLayout;
                final SeriesPaymentAnniexPresenter seriesPaymentAnniexPresenter = this.a;
                ViewGroup viewGroup2 = seriesPaymentAnniexPresenter.A;
                if (viewGroup2 != null) {
                    frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.azw);
                } else {
                    frameLayout = null;
                }
                seriesPaymentAnniexPresenter.B = frameLayout;
                seriesPaymentAnniexPresenter.x = frameLayout;
                seriesPaymentAnniexPresenter.y = seriesPaymentAnniexPresenter.getQuery().LJIIJ(R.id.ijc).LJJIJL();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(seriesPaymentAnniexPresenter.getQContext().getUiManager().rootView(), R.id.ig__res_0x7f0a3aac);
                View view2 = seriesPaymentAnniexPresenter.y;
                if (view2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(seriesPaymentAnniexPresenter, 3353));
                }
                Uri uri = Uri.parse(new C1440650nU4(seriesPaymentAnniexPresenter.w).LJ());
                String host = uri.getHost();
                if (host != null && StringsKt__StringsKt.contains$default((CharSequence) host, (CharSequence) "_redirect", false, 2, (Object) null)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" processUrl(");
                    sb.append(uri);
                    sb.append(") start short url redirect");
                    ALog.i("SeriesPaymentAnniexPresenter", StringBuilderCache.release(sb));
                    AnnieX annieX = AnnieX.INSTANCE;
                    Context applicationContext = seriesPaymentAnniexPresenter.getView().getContext().getApplicationContext();
                    Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
                    annieX.getClass();
                    AnnieX.LJFF((Application) applicationContext).redirect(seriesPaymentAnniexPresenter.w, new IAnnieXRedirectProcessor.RedirectCallback() { // from class: X.0u8B
                        @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                        public final void onFail(int i, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                        }

                        @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
                        public final void onSuccess(String finalSchema) throws JSONException {
                            Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                            SeriesPaymentAnniexPresenter seriesPaymentAnniexPresenter2 = seriesPaymentAnniexPresenter;
                            seriesPaymentAnniexPresenter2.getClass();
                            Uri uri2 = Uri.parse(new C1440650nU4(C1697090u9g.LJJIFFI(finalSchema, "playlet", null, null, 60)).LJ());
                            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                            seriesPaymentAnniexPresenter2.z = uri2;
                            seriesPaymentAnniexPresenter.LJJJJ();
                            seriesPaymentAnniexPresenter.LJJJIL();
                            AnnieXLynxView annieXLynxView = seriesPaymentAnniexPresenter.v;
                            if (annieXLynxView != null) {
                                annieXLynxView.onShow();
                            }
                        }
                    });
                    return;
                }
                Uri uri2 = Uri.parse(new C1440650nU4(seriesPaymentAnniexPresenter.w).LJ());
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                seriesPaymentAnniexPresenter.z = uri2;
                seriesPaymentAnniexPresenter.LJJJJ();
                seriesPaymentAnniexPresenter.LJJJIL();
                AnnieXLynxView annieXLynxView = seriesPaymentAnniexPresenter.v;
                if (annieXLynxView == null) {
                    return;
                }
                annieXLynxView.onShow();
            }
        });
    }

    public final void LJJJJI(boolean z, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setViewsState show=");
        sb.append(false);
        sb.append(",source=");
        sb.append(str);
        ALog.i("SeriesPaymentAnniexPresenter", StringBuilderCache.release(sb));
        View view = this.y;
        if (view != null) {
            ViewExtentionKt.LIZIZ(view, false);
        }
    }
}
