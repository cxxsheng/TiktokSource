package com.ss.android.ugc.aweme.commercialize.search;

import X.C0YG3;
import X.C0YO0;
import X.C0YO2;
import X.C0YO4;
import X.C0YO6;
import X.C0YOR;
import X.C0YOV;
import X.C0YOX;
import X.C0YUD;
import X.C1033110csk;
import X.C1554350qRS;
import X.C1554520qRj;
import X.C1678580tfp;
import X.C193I;
import X.C19818112Zc;
import X.C1IUN;
import X.C21400218iD;
import X.C21403418ij;
import X.C215113190i;
import X.C832220We1;
import X.C874790YDi;
import X.C875460YFx;
import X.C877300YMz;
import X.C877330YNc;
import X.C877410YNk;
import X.C877500YNt;
import X.C877570YOa;
import X.C877600YOd;
import X.C877640YOh;
import X.C877740YOr;
import X.C879260YUn;
import X.C879300YUr;
import X.C890720YqB;
import X.C960403iR;
import X.InterfaceC869450Xwy;
import Y.ACListenerS13S0201000_21;
import Y.ACListenerS34S0200000_21;
import Y.AObjectS159S0100000_21;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.android.rifle.Rifle;
import com.bytedance.ies.android.rifle.container.ContainerActivityStrategy;
import com.bytedance.ies.android.rifle.loader.RifleLoaderBuilder;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.converter.BaseImageUrlModel;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.StyleTemplate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.hybrid.api.AdHybridServiceProvider;
import com.ss.android.ugc.aweme.ad.hybrid.api.IAdHybridService;
import com.ss.android.ugc.aweme.ad.search.AdTextProgressButton;
import com.ss.android.ugc.aweme.ad.search.SearchAdItemView;
import com.ss.android.ugc.aweme.ad.search.experiment.SearchAdVideoBrandExperiment;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commercialize.ad.AdRatingView;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.model.AdSearchOutflowStyleInfo;
import com.ss.android.ugc.aweme.commercialize.model.ComponentDisplayControl;
import com.ss.android.ugc.aweme.commercialize.model.SearchData;
import com.ss.android.ugc.aweme.commercialize.model.SearchKVModel;
import com.ss.android.ugc.aweme.commercialize.model.SearchOutflowAppInfoStyle;
import com.ss.android.ugc.aweme.commercialize.model.feed.model.AdLynxContainerModel;
import com.ss.android.ugc.aweme.commercialize.search.CommercialFlowFeedDelegateV2;
import com.ss.android.ugc.aweme.commercialize.search.SearchAdChallengeView;
import com.ss.android.ugc.aweme.commercialize.search.element.component.SearchAdBottomBarElement;
import com.ss.android.ugc.aweme.commercialize.search.element.component.SearchAdBrandVideo3dElement;
import com.ss.android.ugc.aweme.commercialize.search.element.component.SearchAdFeedbackElement;
import com.ss.android.ugc.aweme.commercialize.search.element.component.SearchAdMaskElement;
import com.ss.android.ugc.aweme.commercialize.search.service.CommercialFlowFeedService;
import com.ss.android.ugc.aweme.commercialize.search.service.SearchViewCheckShowService;
import com.ss.android.ugc.aweme.commercialize.search.util.SearchAdPerfMeasureUtilsKt;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdBottomBarManager;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdLynxShoppingView;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchAdLynxView;
import com.ss.android.ugc.aweme.commercialize.search.view.SearchPrecisionAdLynxView;
import com.ss.android.ugc.aweme.commercialize.search.view.bottombar.SearchAdBottomBar;
import com.ss.android.ugc.aweme.commercialize.service.AdCommonClickExtraParamsService;
import com.ss.android.ugc.aweme.commercialize.service.AdRouterTaskFactoryServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.IAdCommonClickExtraParamsService;
import com.ss.android.ugc.aweme.commercialize.service.IAdRouterTaskFactoryService;
import com.ss.android.ugc.aweme.commercialize.utils.AdOpenUtilsService;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel;
import com.ss.android.ugc.aweme.feed.model.PkgInfos;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.MentionTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS295S0300000_21;
import kotlin.jvm.internal.ALambdaS546S0200000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes15.dex */
public final class CommercialFlowFeedDelegateV2 implements InterfaceC869450Xwy {
    public final Context LIZ;
    public final View LIZIZ;
    public final ICommercializeFlowFeedCallback LIZJ;
    public final C960403iR LIZLLL;
    public final C0YOX LJ;
    public final C0YO6 LJFF;
    public final List<C877570YOa> LJI;
    public final SearchAdMaskElement LJII;
    public final SearchAdBottomBarElement LJIIIIZZ;
    public final C877500YNt LJIIIZ;
    public ImageView LJIIJ;
    public Aweme LJIIJJI;
    public Job LJIIL;
    public View LJIILIIL;

    @Override // X.InterfaceC869450Xwy
    public final void getLog() {
    }

    @Override // X.InterfaceC867580Xtx
    public final void LIZJ() {
        LJIILLIIL(AFLambdaS379S0000000_21.get$arr$(10));
    }

    @Override // X.InterfaceC867880XuR
    public final void onResume() {
        LJIILLIIL(AFLambdaS379S0000000_21.get$arr$(9));
    }

    @Override // X.InterfaceC869450Xwy
    public final void onViewRecycled() {
        LJIILLIIL(AFLambdaS379S0000000_21.get$arr$(11));
    }

    @Override // X.InterfaceC867580Xtx
    public final void LIZ() {
        QmiHandler.removeCallbacksAndMessages2(this.LJFF.LIZIZ, null);
        LJIILLIIL(AFLambdaS379S0000000_21.get$arr$(5));
    }

    @Override // X.InterfaceC869450Xwy
    public final boolean LJIILJJIL() {
        C879260YUn c879260YUn = (C879260YUn) this.LJII.LJFF.getValue();
        if (c879260YUn != null) {
            return c879260YUn.x;
        }
        return false;
    }

    @Override // X.InterfaceC869450Xwy
    public final void LJI() {
        AwemeRawAd awemeRawAdLIZIZ;
        User author;
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        Aweme aweme = this.LJIIJJI;
        String uid = null;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "otherclick", null);
        c19818112ZcLJ.LIZLLL("share_sign", "refer");
        Aweme aweme2 = this.LJIIJJI;
        if (aweme2 != null && (author = aweme2.getAuthor()) != null) {
            uid = author.getUid();
        }
        c19818112ZcLJ.LIZJ(uid, "author_id");
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // X.InterfaceC869450Xwy
    public final void LJII() {
        AwemeRawAd awemeRawAdLIZIZ;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ2;
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        Aweme aweme = this.LJIIJJI;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "music_click", null);
        Aweme aweme2 = this.LJIIJJI;
        if (aweme2 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // X.InterfaceC869450Xwy
    public final void LJIIL() {
        AwemeRawAd awemeRawAdLIZIZ;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ2;
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        Aweme aweme = this.LJIIJJI;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "challenge_click", null);
        Aweme aweme2 = this.LJIIJJI;
        if (aweme2 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
        c19818112ZcLJ.LJIIIZ();
    }

    public final boolean LJIJI() {
        String aid;
        if (C193I.LJIIJJI(this.LIZJ.getEventType())) {
            Aweme aweme = this.LJIIJJI;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (TextUtils.equals(aid, C874790YDi.LIZ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC867580Xtx
    public final void LIZLLL() {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2 = null;
        QmiHandler.removeCallbacksAndMessages2(this.LJFF.LIZIZ, null);
        Aweme aweme = this.LJIIJJI;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (C193I.LJI(awemeRawAdLIZIZ)) {
            Aweme aweme2 = this.LJIIJJI;
            if (aweme2 != null) {
                awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
            }
            C1033110csk c1033110csk = new C1033110csk();
            c1033110csk.LIZ = awemeRawAdLIZIZ2;
            c1033110csk.LIZIZ = UGCMonitor.TYPE_VIDEO;
            C21400218iD.LIZIZ().onV1AdEvent("result_ad", "uniplay", c1033110csk.LIZ(), awemeRawAdLIZIZ2);
        }
        LJIILLIIL(AFLambdaS379S0000000_21.get$arr$(8));
    }

    @Override // X.InterfaceC869450Xwy
    public final void LJFF() {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        Aweme aweme = this.LJIIJJI;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "otherclick", null);
        c19818112ZcLJ.LIZLLL("comment_sign", "refer");
        c19818112ZcLJ.LIZJ(Long.valueOf(C877410YNk.LIZJ(this.LJIIJJI)), "comment_count");
        c19818112ZcLJ.LJIIIZ();
        Aweme aweme2 = this.LJIIJJI;
        if (aweme2 != null) {
            awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
        } else {
            awemeRawAdLIZIZ2 = null;
        }
        if (C877410YNk.LJIILIIL(awemeRawAdLIZIZ2)) {
            IAdLogService iAdLogServiceLIZIZ2 = C21400218iD.LIZIZ();
            Aweme aweme3 = this.LJIIJJI;
            if (aweme3 != null) {
                awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3);
            } else {
                awemeRawAdLIZIZ3 = null;
            }
            C19818112Zc c19818112ZcLJ2 = iAdLogServiceLIZIZ2.LJ("result_ad", awemeRawAdLIZIZ3, "comment_click", null);
            c19818112ZcLJ2.LIZLLL(UGCMonitor.EVENT_COMMENT, "refer");
            c19818112ZcLJ2.LJIIIZ();
        }
    }

    @Override // X.InterfaceC867580Xtx
    public final void onPlayCompleted() {
        AwemeRawAd awemeRawAdLIZIZ;
        long videoLength;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ2;
        Video video;
        Video video2;
        QmiHandler.removeCallbacksAndMessages2(this.LJFF.LIZIZ, null);
        LJIILLIIL(AFLambdaS379S0000000_21.get$arr$(6));
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        Aweme aweme = this.LJIIJJI;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "over", null);
        Aweme aweme2 = this.LJIIJJI;
        long videoLength2 = 0;
        if (aweme2 != null && (video2 = aweme2.getVideo()) != null) {
            videoLength = video2.getVideoLength();
        } else {
            videoLength = 0;
        }
        c19818112ZcLJ.LIZLLL(Long.valueOf(videoLength), "video_length");
        Aweme aweme3 = this.LJIIJJI;
        if (aweme3 != null && (video = aweme3.getVideo()) != null) {
            videoLength2 = video.getVideoLength();
        }
        c19818112ZcLJ.LIZLLL(Long.valueOf(videoLength2), "duration");
        c19818112ZcLJ.LIZJ(Integer.valueOf(this.LIZJ.LJJIJIIJI() + 1), "play_order");
        Aweme aweme4 = this.LJIIJJI;
        if (aweme4 == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
        c19818112ZcLJ.LJIIIZ();
    }

    @Override // X.InterfaceC867580Xtx
    public final void onRenderFirstFrame() {
        AwemeRawAd awemeRawAdLIZIZ;
        long videoLength;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        Video video;
        LJIILLIIL(AFLambdaS379S0000000_21.get$arr$(7));
        if (C193I.LJFF(this.LJIIJJI)) {
            IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
            Aweme aweme = this.LJIIJJI;
            AwemeRawAd awemeRawAdLIZIZ4 = null;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "play", null);
            Aweme aweme2 = this.LJIIJJI;
            if (aweme2 != null && (video = aweme2.getVideo()) != null) {
                videoLength = video.getVideoLength();
            } else {
                videoLength = 0;
            }
            c19818112ZcLJ.LIZLLL(Long.valueOf(videoLength), "video_length");
            c19818112ZcLJ.LIZJ(1, "play_order");
            Aweme aweme3 = this.LJIIJJI;
            if (aweme3 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3)) == null || (creativeIdStr = awemeRawAdLIZIZ3.getCreativeIdStr()) == null) {
                creativeIdStr = "";
            }
            c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
            Aweme aweme4 = this.LJIIJJI;
            if (aweme4 != null) {
                awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme4);
            }
            if (C193I.LJI(awemeRawAdLIZIZ4)) {
                c19818112ZcLJ.LIZJ(1, "is_uniplay");
            }
            c19818112ZcLJ.LJIIIZ();
            Aweme aweme5 = this.LJIIJJI;
            if (aweme5 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme5)) != null) {
                C875460YFx.LIZIZ(awemeRawAdLIZIZ2);
            }
        }
    }

    @Subscribe
    public final void onDetailPlayComplete(C877600YOd event) {
        Intrinsics.checkNotNullParameter(event, "event");
        QmiHandler.removeCallbacksAndMessages2(this.LJFF.LIZIZ, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIILLIIL(Function1<? super C877570YOa, Unit> function1) {
        Iterator<T> it = this.LJI.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    @Override // X.InterfaceC867880XuR
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        SearchAdPerfMeasureUtilsKt.LIZJ("CommercialFlowFeedDelegateV2:onViewDetachedFromWindow", new ALambdaS546S0200000_21(this, v, 16));
    }

    @Override // X.InterfaceC869450Xwy
    public final void setTheme(int i) {
        C877330YNc c877330YNc;
        SearchAdBottomBar searchAdBottomBar;
        SearchAdBottomBarManager searchAdBottomBarManagerLJIJJ = this.LJIIIIZZ.LJIJJ();
        if (searchAdBottomBarManagerLJIJJ != null && (searchAdBottomBar = searchAdBottomBarManagerLJIJJ.LJ) != null) {
            searchAdBottomBar.setTheme(i);
        }
        C877500YNt c877500YNt = this.LJIIIZ;
        if (c877500YNt != null) {
            RecyclerView recyclerView = c877500YNt.LJ;
            RecyclerView.Adapter adapter = null;
            if (recyclerView != null) {
                adapter = recyclerView.getAdapter();
            }
            if ((adapter instanceof C877330YNc) && (c877330YNc = (C877330YNc) adapter) != null) {
                c877330YNc.c = i;
                c877330YNc.notifyDataSetChanged();
            }
        }
    }

    public final void LJIJ(String str) {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        Aweme aweme = this.LJIIJJI;
        if (aweme == null || (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeIdStr = awemeRawAdLIZIZ4.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        Map mapLIZ = C21403418ij.LIZ(creativeIdStr);
        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
        Aweme aweme2 = this.LJIIJJI;
        String creativeIdStr2 = null;
        if (aweme2 != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
        } else {
            awemeRawAdLIZIZ = null;
        }
        C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ, "click", null);
        c19818112ZcLJ.LIZ(mapLIZ);
        c19818112ZcLJ.LIZLLL(str, "refer");
        C0YG3 c0yg3LLLLLZL = C1IUN.LIZJ.LLLLLZL();
        if (c0yg3LLLLLZL != null) {
            Aweme aweme3 = this.LJIIJJI;
            if (aweme3 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null) {
                creativeIdStr2 = awemeRawAdLIZIZ3.getCreativeIdStr();
            }
            Map<String, Object> adExtraData = c0yg3LLLLLZL.getAdExtraData(creativeIdStr2);
            if (adExtraData != null) {
                c19818112ZcLJ.LIZ(adExtraData);
            }
        }
        c19818112ZcLJ.LJIIIZ();
        Aweme aweme4 = this.LJIIJJI;
        if (aweme4 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null) {
            C875460YFx.LIZ(awemeRawAdLIZIZ2);
        }
    }

    @Override // X.InterfaceC869450Xwy
    public final void LJIIJJI(String str) {
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ3;
        AwemeRawAd awemeRawAdLIZIZ4;
        AwemeRawAd awemeRawAdLIZIZ5;
        if (!C193I.LJFF(this.LJIIJJI)) {
            return;
        }
        Aweme aweme = this.LJIIJJI;
        if (aweme != null) {
            awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        } else {
            awemeRawAdLIZIZ = null;
        }
        if (!C877410YNk.LJIILIIL(awemeRawAdLIZIZ)) {
            Aweme aweme2 = this.LJIIJJI;
            if (aweme2 != null) {
                awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme2);
            } else {
                awemeRawAdLIZIZ4 = null;
            }
            if (!C877410YNk.LJIJI(awemeRawAdLIZIZ4, this.LIZJ.getEventType())) {
                IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
                Aweme aweme3 = this.LJIIJJI;
                if (aweme3 != null) {
                    awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme3);
                } else {
                    awemeRawAdLIZIZ5 = null;
                }
                C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ5, "click_source", null);
                c19818112ZcLJ.LIZLLL(MiPushMessage.KEY_TITLE, "refer");
                c19818112ZcLJ.LJIIIZ();
                LJIJ(MiPushMessage.KEY_TITLE);
                LJIIZILJ(MiPushMessage.KEY_TITLE, str);
                C1678580tfp.LIZIZ(this.LJIIJJI, "click");
                return;
            }
        }
        IAdLogService iAdLogServiceLIZIZ2 = C21400218iD.LIZIZ();
        Aweme aweme4 = this.LJIIJJI;
        if (aweme4 != null) {
            awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme4);
        } else {
            awemeRawAdLIZIZ2 = null;
        }
        C19818112Zc c19818112ZcLJ2 = iAdLogServiceLIZIZ2.LJ("result_ad", awemeRawAdLIZIZ2, "otherclick", null);
        c19818112ZcLJ2.LIZLLL(MiPushMessage.KEY_TITLE, "refer");
        Aweme aweme5 = this.LJIIJJI;
        if (aweme5 == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme5)) == null || (creativeIdStr = awemeRawAdLIZIZ3.getCreativeIdStr()) == null) {
            creativeIdStr = "";
        }
        c19818112ZcLJ2.LIZ(C21403418ij.LIZ(creativeIdStr));
        c19818112ZcLJ2.LJIIIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c2  */
    @Override // X.InterfaceC869450Xwy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIIZ(java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 346
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.search.CommercialFlowFeedDelegateV2.LJIIIZ(java.lang.String):boolean");
    }

    @Override // X.InterfaceC867880XuR
    public final void LIZIZ(View v, Aweme aweme) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SearchAdPerfMeasureUtilsKt.LIZJ("CommercialFlowFeedDelegateV2:onViewAttachedToWindow", new ALambdaS295S0300000_21(this, aweme, v, 4));
    }

    @Override // X.InterfaceC869450Xwy
    public final void LJ(Aweme aweme, C0YOR c0yor) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        SearchAdPerfMeasureUtilsKt.LIZJ("CommercialFlowFeedDelegateV2:bindAd", new ALambdaS295S0300000_21(this, aweme, c0yor, 3));
    }

    @Override // X.InterfaceC869450Xwy
    public final void LJIIIIZZ(final AwemeRawAd awemeRawAd, final boolean z) {
        ((LinkedHashMap) C832220We1.LIZ).clear();
        SearchAdPerfMeasureUtilsKt.LIZJ("CommercialFlowFeedDelegateV2:bindAdTag", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.search.CommercialFlowFeedDelegateV2$bindAdTag$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:60:0x00c7  */
            /* JADX WARN: Type inference failed for: r2v15 */
            /* JADX WARN: Type inference failed for: r2v16 */
            /* JADX WARN: Type inference failed for: r2v7 */
            @Override // kotlin.jvm.functions.Function0
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ kotlin.Unit invoke() {
                /*
                    Method dump skipped, instructions count: 582
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commercialize.search.CommercialFlowFeedDelegateV2$bindAdTag$1.invoke():java.lang.Object");
            }
        });
    }

    public final void LJIILL(ViewGroup viewGroup, AwemeRawAd awemeRawAd) {
        if (viewGroup instanceof FrameLayout) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            C877300YMz c877300YMz = new C877300YMz(this.LIZ);
            viewGroup.addView(c877300YMz, new FrameLayout.LayoutParams(-1, -2));
            c877300YMz.LIZ(awemeRawAd);
        }
    }

    @Override // X.InterfaceC869450Xwy
    public final void LJIILIIL(FrameLayout frameLayout, Aweme aweme) {
        User author;
        AwemeRawAd awemeRawAdLIZIZ;
        ImageView imageView = this.LJIIJ;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (aweme != null && (author = aweme.getAuthor()) != null && author.isAdFake() && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && awemeRawAdLIZIZ.getAdAvatarLinkTagStyle() == 1) {
            if (this.LJIIJ == null) {
                ImageView imageView2 = new ImageView(this.LIZ);
                this.LJIIJ = imageView2;
                imageView2.setImageDrawable(ContextCompat.getDrawable(this.LIZ, R.drawable.__res_0x7f081f5c));
                if (frameLayout != null) {
                    frameLayout.setClipChildren(false);
                }
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 8388693;
                if (frameLayout != null) {
                    frameLayout.addView(this.LJIIJ, layoutParams);
                }
            }
            ImageView imageView3 = this.LJIIJ;
            if (imageView3 != null) {
                imageView3.setVisibility(0);
                return;
            }
            return;
        }
        ImageView imageView4 = this.LJIIJ;
        if (imageView4 == null) {
            return;
        }
        imageView4.setVisibility(8);
    }

    public final void LJIIZILJ(String str, String str2) {
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ;
        AwemeRawAd awemeRawAdLIZIZ2;
        if (C193I.LJFF(this.LJIIJJI) && this.LIZ != null && (aweme = this.LJIIJJI) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null) {
            Aweme aweme2 = this.LJIIJJI;
            if (aweme2 != null && (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ2.getAdStyleType() == 11) {
                C879300YUr.LIZIZ.LJIILLIIL(this.LJIIJJI);
            }
            C21400218iD.LIZJ();
            C1554350qRS c1554350qRS = C1554350qRS.LIZ;
            Aweme aweme3 = this.LJIIJJI;
            Intrinsics.checkNotNull(aweme3);
            C1554520qRj c1554520qRjLIZ = c1554350qRS.LIZ(aweme3, str, "result_ad");
            if (awemeRawAdLIZIZ.getWeChatMiniAppInfo() != null) {
                c1554520qRjLIZ.LIZ.LJI = 0;
            }
            if (str2 == null) {
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(this.LIZIZ);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                str2 = btmSDK.createJumpSourceBtmToken("c310721.d34519", pageFinderVia, null);
            }
            AdOpenUtilsService.LIZ().LJIILLIIL(c1554520qRjLIZ.LIZJ.LIZ, str2, this.LJIIJJI, c1554520qRjLIZ);
            C879300YUr c879300YUr = C879300YUr.LIZIZ;
            Context context = this.LIZ;
            Aweme aweme4 = this.LJIIJJI;
            Intrinsics.checkNotNull(aweme4);
            c879300YUr.LJIIJJI(context, c1554520qRjLIZ, aweme4);
        }
    }

    @Override // X.InterfaceC869450Xwy
    public final void LJIIJ(Aweme aweme, LinearLayout linearLayout) {
        String nickname;
        UrlModel avatarMedium;
        List<String> urlList;
        if (linearLayout != null) {
            String buttonText = null;
            if (aweme != null && aweme.getAuthor() != null) {
                this.LJIILIIL = linearLayout;
                SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._1g_res_0x7f0a049f);
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._1h_res_0x7f0a04a0);
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._1e_res_0x7f0a049d);
                TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(linearLayout, R.id._1d_res_0x7f0a049c);
                User author = aweme.getAuthor();
                if (author != null && (avatarMedium = author.getAvatarMedium()) != null && (urlList = avatarMedium.getUrlList()) != null && !urlList.isEmpty()) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new BaseImageUrlModel(avatarMedium.getUrlList()));
                    lightenImageRequestBuilderLoad.into(smartImageView);
                    CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
                    builderNewBuilder.cornersRadius(UIUtils.dip2Px(this.LIZ, 6.0f));
                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(smartImageView.getContext(), R.color.__res_0x7f06002d);
                    float fDp2px = UnitUtils.dp2px(0.5d);
                    builderNewBuilder.LIZJ = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                    builderNewBuilder.LIZIZ = fDp2px;
                    lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
                    lightenImageRequestBuilderLoad.display();
                }
                if (textView != null) {
                    User author2 = aweme.getAuthor();
                    if (author2 != null) {
                        nickname = author2.getNickname();
                    } else {
                        nickname = null;
                    }
                    textView.setText(nickname);
                }
                if (textView2 != null) {
                    textView2.setText(aweme.getDesc());
                }
                if (textView3 != null) {
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    if (awemeRawAdLIZIZ != null) {
                        buttonText = awemeRawAdLIZIZ.getButtonText();
                    }
                    textView3.setText(buttonText);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS34S0200000_21(aweme, this, 10));
            }
        }
    }

    @Override // X.InterfaceC867580Xtx
    public final void onPlayProgressChange(final String str, final long j, final long j2) {
        AwemeRawAd awemeRawAdLIZIZ;
        String aid;
        if (C193I.LJFF(this.LJIIJJI)) {
            C890720YqB c890720YqBLJIIJJI = CommercialFlowFeedService.LIZ().LJIIJJI();
            String creativeIdStr = null;
            if (c890720YqBLJIIJJI != null) {
                Aweme aweme = this.LJIIJJI;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                c890720YqBLJIIJJI.LJII((int) j2, j, aid);
            }
            IAdCommonClickExtraParamsService iAdCommonClickExtraParamsServiceLJ = AdCommonClickExtraParamsService.LJ();
            Aweme aweme2 = this.LJIIJJI;
            if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            }
            iAdCommonClickExtraParamsServiceLJ.LIZIZ(j, creativeIdStr);
        }
        LJIILLIIL(new Function1<C877570YOa, Unit>() { // from class: com.ss.android.ugc.aweme.commercialize.search.CommercialFlowFeedDelegateV2.onPlayProgressChange.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C877570YOa c877570YOa) {
                C877570YOa it = c877570YOa;
                Intrinsics.checkNotNullParameter(it, "it");
                it.onPlayProgressChange(str, j, j2);
                return Unit.INSTANCE;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public CommercialFlowFeedDelegateV2(Context context, View itemView, ICommercializeFlowFeedCallback callback) {
        LifecycleOwner lifecycleOwner;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = context;
        this.LIZIZ = itemView;
        this.LIZJ = callback;
        C0YO6 c0yo6 = new C0YO6(callback);
        this.LJFF = c0yo6;
        SearchViewCheckShowService.LJI().LIZLLL(itemView, new Runnable() { // from class: X.0YNy
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AwemeRawAd awemeRawAdLIZIZ;
                SearchData searchAdData;
                ComponentDisplayControl componentDisplayControl;
                AwemeRawAd awemeRawAdLIZIZ2;
                AwemeRawAd awemeRawAdLIZIZ3;
                AwemeRawAd awemeRawAdLIZIZ4;
                final AwemeRawAd awemeRawAdLIZIZ5;
                final CommercialFlowFeedDelegateV2 commercialFlowFeedDelegateV2 = this.a;
                Aweme aweme = commercialFlowFeedDelegateV2.LJIIJJI;
                if (aweme != null && aweme.isAd()) {
                    Aweme aweme2 = commercialFlowFeedDelegateV2.LJIIJJI;
                    if (aweme2 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme2)) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(commercialFlowFeedDelegateV2.LIZIZ.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0YNz
                            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                            public final void onGlobalLayout() {
                                AwemeRawAd ad = awemeRawAdLIZIZ5;
                                Intrinsics.checkNotNullParameter(ad, "ad");
                                Map<AwemeRawAd, HashMap<String, String>> map = C832220We1.LIZ;
                                if (map.containsKey(ad)) {
                                    HashMap map2 = (HashMap) ((LinkedHashMap) map).get(ad);
                                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", ad, "ad_icon_show", null);
                                    c19818112ZcLJ.LIZ(map2);
                                    c19818112ZcLJ.LJIIIZ();
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(commercialFlowFeedDelegateV2.LIZIZ.getViewTreeObserver(), this);
                            }
                        });
                    }
                    Aweme aweme3 = commercialFlowFeedDelegateV2.LJIIJJI;
                    if ((aweme3 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme3)) != null && awemeRawAdLIZIZ4.getAdStyleType() == 23) || commercialFlowFeedDelegateV2.LJIJI()) {
                        return;
                    }
                    commercialFlowFeedDelegateV2.LIZJ.LIZIZ();
                    Aweme aweme4 = commercialFlowFeedDelegateV2.LJIIJJI;
                    if (aweme4 != null && (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null) {
                        C875460YFx.LIZJ(awemeRawAdLIZIZ3);
                    }
                    Aweme aweme5 = commercialFlowFeedDelegateV2.LJIIJJI;
                    if (aweme5 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme5)) == null || (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) == null || (componentDisplayControl = searchAdData.getComponentDisplayControl()) == null || !Intrinsics.areEqual(componentDisplayControl.isStrongUserStyle(), Boolean.TRUE) || commercialFlowFeedDelegateV2.LJIILIIL == null) {
                        return;
                    }
                    IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
                    Aweme aweme6 = commercialFlowFeedDelegateV2.LJIIJJI;
                    if (aweme6 != null) {
                        awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme6);
                    } else {
                        awemeRawAdLIZIZ2 = null;
                    }
                    C19818112Zc c19818112ZcOnAdEventWithRefer = iAdLogServiceLIZIZ.onAdEventWithRefer("result_ad", "othershow", awemeRawAdLIZIZ2, "bt_structure_button");
                    c19818112ZcOnAdEventWithRefer.LIZJ(4, "button_type");
                    c19818112ZcOnAdEventWithRefer.LJIIIZ();
                }
            }
        });
        if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null) {
            C960403iR c960403iR = new C960403iR(lifecycleOwner);
            this.LIZLLL = c960403iR;
            c960403iR.LIZ("ad_tag_click", new AObjectS159S0100000_21(this, 134));
        }
        final C0YOX c0yox = new C0YOX(itemView, this.LIZLLL, c0yo6, callback);
        this.LJ = c0yox;
        SearchAdMaskElement searchAdMaskElement = new SearchAdMaskElement(c0yox);
        this.LJII = searchAdMaskElement;
        SearchAdBottomBarElement searchAdBottomBarElement = new SearchAdBottomBarElement(c0yox);
        this.LJIIIIZZ = searchAdBottomBarElement;
        List<C877570YOa> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C215113190i(c0yox), searchAdMaskElement, new C877570YOa(c0yox) { // from class: X.0YNn
            public DmtTextView LJ;
            public SmartAvatarImageView LJFF;
            public DmtTextView LJI;
            public View LJII;
            public View LJIIIIZZ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c0yox);
                Intrinsics.checkNotNullParameter(c0yox, "searchAdElementParam");
            }

            @Override // X.C877570YOa
            public final void LJIILL(Aweme aweme) {
                SearchData searchAdData;
                SearchData searchAdData2;
                UrlModel similarRecommendTopIconLight;
                SmartAvatarImageView smartAvatarImageView;
                DmtTextView dmtTextView;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                this.LIZJ = aweme;
                View view = this.LJII;
                if (view != null) {
                    view.setVisibility(8);
                }
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZJ);
                DmtTextView dmtTextView2 = null;
                if (awemeRawAdLIZIZ != null && (searchAdData2 = awemeRawAdLIZIZ.getSearchAdData()) != null && searchAdData2.getSimilarRecommendTopIconDark() != null && searchAdData2.getSimilarRecommendTopIconLight() != null && searchAdData2.getSimilarRecommendTopText() != null) {
                    if (this.LJII == null) {
                        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZLLL, R.id.y_c_res_0x7f0aa4d5);
                        viewStub.setLayoutResource(R.layout.__res_0x7f0d060f);
                        View viewInflate = viewStub.inflate();
                        this.LJII = viewInflate;
                        if (viewInflate != null) {
                            smartAvatarImageView = (SmartAvatarImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.k1m);
                        } else {
                            smartAvatarImageView = null;
                        }
                        this.LJFF = smartAvatarImageView;
                        View view2 = this.LJII;
                        if (view2 != null) {
                            dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._0di_res_0x7f0aabf2);
                        } else {
                            dmtTextView = null;
                        }
                        this.LJ = dmtTextView;
                    }
                    View view3 = this.LJII;
                    if (view3 != null) {
                        view3.setVisibility(0);
                    }
                    if (TiktokSkinHelper.isNightMode()) {
                        similarRecommendTopIconLight = searchAdData2.getSimilarRecommendTopIconDark();
                    } else {
                        similarRecommendTopIconLight = searchAdData2.getSimilarRecommendTopIconLight();
                    }
                    if (similarRecommendTopIconLight != null) {
                        FrescoHelper.LIZJ(this.LJFF, similarRecommendTopIconLight);
                    }
                    AwemeTextLabelModel similarRecommendTopText = searchAdData2.getSimilarRecommendTopText();
                    if (similarRecommendTopText != null) {
                        LJIJJ(this.LJ, similarRecommendTopText);
                    }
                }
                DmtTextView dmtTextView3 = this.LJI;
                if (dmtTextView3 != null) {
                    dmtTextView3.setVisibility(8);
                }
                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LIZJ);
                if (awemeRawAdLIZIZ2 != null && (searchAdData = awemeRawAdLIZIZ2.getSearchAdData()) != null && searchAdData.getSimilarRecommendVideoText() != null) {
                    if (this.LJI == null) {
                        ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZLLL, R.id.za2);
                        viewStub2.setLayoutResource(R.layout.__res_0x7f0d0610);
                        View viewInflate2 = viewStub2.inflate();
                        this.LJIIIIZZ = viewInflate2;
                        if (viewInflate2 != null) {
                            dmtTextView2 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate2, R.id._0dj_res_0x7f0aabf3);
                        }
                        this.LJI = dmtTextView2;
                    }
                    View view4 = this.LJIIIIZZ;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    AwemeTextLabelModel similarRecommendVideoText = searchAdData.getSimilarRecommendVideoText();
                    if (similarRecommendVideoText != null) {
                        LJIJJ(this.LJI, similarRecommendVideoText);
                    }
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:14:0x0026  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJIJJ(com.bytedance.ies.dmt.ui.widget.DmtTextView r4, com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel r5) {
                /*
                    r3 = this;
                    if (r4 != 0) goto L3
                    return
                L3:
                    X.12Kj r0 = X.C19779812Kj.LIZ
                    X.0quA r0 = r0.LIZ()
                    if (r0 == 0) goto L61
                    boolean r2 = r0.isNightMode()
                    if (r2 != 0) goto L62
                    java.lang.String r1 = r5.getWhiteTextColor()
                L15:
                    boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r1)
                    if (r0 == 0) goto L24
                    if (r1 == 0) goto L24
                    int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r1)
                    r4.setTextColor(r0)
                L24:
                    if (r2 == 0) goto L5c
                    java.lang.String r1 = r5.getBgColor()
                L2a:
                    boolean r0 = com.ss.android.ugc.aweme.utils.StringUtilsKt.isNonNullOrEmpty(r1)
                    if (r0 == 0) goto L54
                    if (r1 == 0) goto L54
                    android.graphics.drawable.GradientDrawable r2 = new android.graphics.drawable.GradientDrawable
                    r2.<init>()
                    r0 = 0
                    r2.setShape(r0)
                    int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r1)
                    r2.setColor(r0)
                    android.view.View r0 = r3.LIZLLL
                    android.content.Context r1 = r0.getContext()
                    r0 = 1082130432(0x40800000, float:4.0)
                    float r0 = com.bytedance.common.utility.UIUtils.dip2Px(r1, r0)
                    r2.setCornerRadius(r0)
                    r4.setBackground(r2)
                L54:
                    java.lang.String r0 = r5.getLabelName()
                    r4.setText(r0)
                    return
                L5c:
                    java.lang.String r1 = r5.getWhiteBgColor()
                    goto L2a
                L61:
                    r2 = 1
                L62:
                    java.lang.String r1 = r5.getTextColor()
                    goto L15
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C877440YNn.LJIJJ(com.bytedance.ies.dmt.ui.widget.DmtTextView, com.ss.android.ugc.aweme.feed.model.AwemeTextLabelModel):void");
            }
        }, searchAdBottomBarElement, new C877570YOa(c0yox) { // from class: X.0Z0b
            @Override // X.C877570YOa, X.InterfaceC867580Xtx
            public final void LIZLLL() {
                Activity activity;
                C21403518ik c21403518ik = C21403518ik.LIZ;
                AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
                c21403518ik.getClass();
                if (C21403518ik.LIZLLL(awemeRawAdLJIILLIIL)) {
                    Context contextLJIIZILJ = LJIIZILJ();
                    if ((contextLJIIZILJ instanceof Activity) && (activity = (Activity) contextLJIIZILJ) != null) {
                        C879300YUr c879300YUr = C879300YUr.LIZIZ;
                        Aweme aweme = this.LIZJ;
                        Intrinsics.checkNotNull(aweme);
                        c879300YUr.LJI(activity, aweme);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c0yox);
                Intrinsics.checkNotNullParameter(c0yox, "searchAdElementParam");
            }

            @Override // X.C877570YOa, X.InterfaceC867880XuR
            public final void onViewDetachedFromWindow(View v) {
                Activity activity;
                Intrinsics.checkNotNullParameter(v, "v");
                C21403518ik c21403518ik = C21403518ik.LIZ;
                AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
                c21403518ik.getClass();
                if (C21403518ik.LIZLLL(awemeRawAdLJIILLIIL)) {
                    Context contextLJIIZILJ = LJIIZILJ();
                    if ((contextLJIIZILJ instanceof Activity) && (activity = (Activity) contextLJIIZILJ) != null) {
                        C879300YUr.LIZIZ.LJIILIIL(activity);
                    }
                }
            }

            @Override // X.C877570YOa
            public final void LJIILL(Aweme aweme) {
                Aweme aweme2;
                AwemeRawAd awemeRawAdLIZIZ;
                String webUrl;
                IAdHybridService iAdHybridServiceLIZ;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                this.LIZJ = aweme;
                final Context contextLJIIZILJ = LJIIZILJ();
                if (contextLJIIZILJ != null && (aweme2 = this.LIZJ) != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && awemeRawAdLIZIZ.getPreloadWeb() == 7 && (webUrl = awemeRawAdLIZIZ.getWebUrl()) != null && webUrl.length() > 0 && (iAdHybridServiceLIZ = AdHybridServiceProvider.LIZ()) != null) {
                    C1553870qQg c1553870qQgLIZIZ = iAdHybridServiceLIZ.LIZIZ(aweme2);
                    c1553870qQgLIZIZ.LIZ(5);
                    Bundle bundleLIZIZ = c1553870qQgLIZIZ.LIZIZ();
                    RifleLoaderBuilder rifleLoaderBuilderWith = Rifle.Companion.with(webUrl, new ContainerActivityStrategy() { // from class: X.0Z0c
                        @Override // com.bytedance.ies.android.rifle.container.ILoadContainerStrategy
                        public final Context getContext() {
                            return contextLJIIZILJ;
                        }
                    });
                    rifleLoaderBuilderWith.params(bundleLIZIZ);
                    rifleLoaderBuilderWith.LJJIIJZLJL = "lp_search";
                    iAdHybridServiceLIZ.LJI(rifleLoaderBuilderWith);
                    iAdHybridServiceLIZ.LJII();
                    C1545480qD9.LIZ.LIZIZ(rifleLoaderBuilderWith);
                }
            }
        }, new C0YOV(c0yox), new C877740YOr(c0yox), new C877570YOa(c0yox) { // from class: X.0YOe
            public SearchAdLynxShoppingView LJ;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c0yox);
                Intrinsics.checkNotNullParameter(c0yox, "searchAdElementParam");
            }

            @Override // X.C877570YOa
            public final void LJIILL(Aweme aweme) {
                String buttonTips;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                this.LIZJ = aweme;
                SearchAdLynxShoppingView searchAdLynxShoppingView = this.LJ;
                if (searchAdLynxShoppingView != null) {
                    searchAdLynxShoppingView.setVisibility(8);
                }
                AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
                if (awemeRawAdLJIILLIIL != null && awemeRawAdLJIILLIIL.getOutFlowButtonStyle() == 4) {
                    if (this.LJ == null) {
                        this.LJ = (SearchAdLynxShoppingView) C0YNY.LIZ(R.id.y_6_res_0x7f0aa51d, R.layout.__res_0x7f0d119b, this.LIZLLL);
                    }
                    SearchAdLynxShoppingView searchAdLynxShoppingView2 = this.LJ;
                    if (searchAdLynxShoppingView2 != null) {
                        searchAdLynxShoppingView2.setVisibility(0);
                    }
                    SearchAdLynxShoppingView searchAdLynxShoppingView3 = this.LJ;
                    if (searchAdLynxShoppingView3 != null) {
                        searchAdLynxShoppingView3.c = AwemeRawAdExtensions.LIZIZ(aweme);
                        SearchAdLynxView searchAdLynxView = searchAdLynxShoppingView3.a;
                        if (searchAdLynxView != null) {
                            searchAdLynxView.LJJI(aweme, CollectionsKt__CollectionsJVMKt.listOf(104));
                        }
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                        String buttonTips2 = null;
                        if (awemeRawAdLIZIZ != null) {
                            buttonTips = awemeRawAdLIZIZ.getButtonTips();
                        } else {
                            buttonTips = null;
                        }
                        if (!TextUtils.isEmpty(buttonTips)) {
                            DmtTextView dmtTextView = searchAdLynxShoppingView3.b;
                            if (dmtTextView != null) {
                                AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                                if (awemeRawAdLIZIZ2 != null) {
                                    buttonTips2 = awemeRawAdLIZIZ2.getButtonTips();
                                }
                                dmtTextView.setText(buttonTips2);
                                return;
                            }
                            return;
                        }
                        DmtTextView dmtTextView2 = searchAdLynxShoppingView3.b;
                        if (dmtTextView2 == null) {
                            return;
                        }
                        dmtTextView2.setText(R.string.__res_0x7f1177de);
                    }
                }
            }
        }, new C877570YOa(c0yox) { // from class: X.0YO7
            public SearchPrecisionAdLynxView LJ;
            public SearchPrecisionAdLynxView LJFF;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c0yox);
                Intrinsics.checkNotNullParameter(c0yox, "searchAdElementParam");
            }

            @Override // X.C877570YOa
            public final void LJIILL(Aweme aweme) {
                boolean z;
                boolean z2;
                List<AdLynxContainerModel> adLynxContainerModel;
                List<AdLynxContainerModel> adLynxContainerModel2;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                this.LIZJ = aweme;
                SearchPrecisionAdLynxView searchPrecisionAdLynxView = this.LJFF;
                if (searchPrecisionAdLynxView != null) {
                    searchPrecisionAdLynxView.setVisibility(8);
                }
                SearchPrecisionAdLynxView searchPrecisionAdLynxView2 = this.LJ;
                if (searchPrecisionAdLynxView2 != null) {
                    searchPrecisionAdLynxView2.setVisibility(8);
                }
                AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
                if (awemeRawAdLJIILLIIL != null && awemeRawAdLJIILLIIL.getAdStyleType() == 16) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && awemeRawAdLJIILLIIL != null && (adLynxContainerModel2 = awemeRawAdLJIILLIIL.getAdLynxContainerModel()) != null) {
                    for (AdLynxContainerModel adLynxContainerModel3 : adLynxContainerModel2) {
                        if (adLynxContainerModel3.getLynxType() == 6 && !TextUtils.isEmpty(adLynxContainerModel3.getTemplateUrl())) {
                            z2 = true;
                            break;
                        }
                    }
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    if (this.LJ == null) {
                        this.LJ = (SearchPrecisionAdLynxView) C0YNY.LIZ(R.id.zap, R.layout.__res_0x7f0d119f, this.LIZLLL);
                    }
                    SearchPrecisionAdLynxView searchPrecisionAdLynxView3 = this.LJ;
                    if (searchPrecisionAdLynxView3 != null) {
                        searchPrecisionAdLynxView3.setVisibility(0);
                    }
                    LJIJJ(this.LJ, 6, true);
                }
                AwemeRawAd awemeRawAdLJIILLIIL2 = LJIILLIIL();
                if (awemeRawAdLJIILLIIL2 != null && awemeRawAdLJIILLIIL2.getAdStyleType() == 16 && 1 != 0 && awemeRawAdLJIILLIIL2 != null && (adLynxContainerModel = awemeRawAdLJIILLIIL2.getAdLynxContainerModel()) != null) {
                    for (AdLynxContainerModel adLynxContainerModel4 : adLynxContainerModel) {
                        if (adLynxContainerModel4.getLynxType() == 7 && !TextUtils.isEmpty(adLynxContainerModel4.getTemplateUrl())) {
                            if (this.LJFF == null) {
                                this.LJFF = (SearchPrecisionAdLynxView) C0YNY.LIZ(R.id.zao, R.layout.__res_0x7f0d119f, this.LIZLLL);
                            }
                            LJIJJ(this.LJFF, 7, false);
                            return;
                        }
                    }
                }
            }

            public final void LJIJJ(final SearchPrecisionAdLynxView searchPrecisionAdLynxView, int i, final boolean z) {
                if (searchPrecisionAdLynxView != null) {
                    SearchAdLynxView lynxView = searchPrecisionAdLynxView.getLynxView();
                    if (lynxView != null) {
                        lynxView.setCallback(new InterfaceC894340Yw1() { // from class: X.0YO8
                            @Override // X.InterfaceC894340Yw1
                            public final Unit loadSuccess() {
                                SearchPrecisionAdLynxView searchPrecisionAdLynxView2 = searchPrecisionAdLynxView;
                                if (searchPrecisionAdLynxView2 != null) {
                                    searchPrecisionAdLynxView2.setVisibility(0);
                                }
                                return Unit.INSTANCE;
                            }

                            @Override // X.InterfaceC894340Yw1
                            public final Unit LIZIZ() {
                                if (z) {
                                    C0YO7 c0yo7 = this;
                                    c0yo7.getClass();
                                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", c0yo7.LJIILLIIL(), "othershow_fail", null);
                                    c19818112ZcLJ.LIZLLL("bt_structure_button", "refer");
                                    c19818112ZcLJ.LJIIIZ();
                                }
                                return Unit.INSTANCE;
                            }

                            @Override // X.InterfaceC894340Yw1
                            public final Unit LIZ(Throwable e) {
                                Intrinsics.checkNotNullParameter(e, "e");
                                return null;
                            }
                        });
                    }
                    Aweme aweme = this.LIZJ;
                    if (aweme != null) {
                        AwemeRawAdExtensions.LIZIZ(aweme);
                    }
                    SearchAdLynxView searchAdLynxView = searchPrecisionAdLynxView.a;
                    if (searchAdLynxView != null) {
                        searchAdLynxView.LJJI(aweme, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(i)));
                    }
                }
            }
        }, new C0YUD(c0yox), new C0YO4(c0yox), new C0YO0(c0yox), new C877570YOa(c0yox) { // from class: X.0YUK
            public SearchAdItemView LJ;

            @Override // X.C877570YOa, X.InterfaceC867880XuR
            public final void onResume() {
                SearchAdItemView searchAdItemView = this.LJ;
                if (searchAdItemView != null) {
                    searchAdItemView.onResume();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c0yox);
                Intrinsics.checkNotNullParameter(c0yox, "searchAdElementParam");
            }

            @Override // X.C877570YOa
            public final void LJIILL(final Aweme aweme) throws Resources.NotFoundException {
                boolean z;
                String nickname;
                float appLike;
                boolean z2;
                boolean z3;
                boolean z4;
                boolean z5;
                PkgInfos pkgInfos;
                AwemeRawAd awemeRawAd;
                SearchOutflowAppInfoStyle searchOutflowAppInfoStyle;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                this.LIZJ = aweme;
                SearchAdItemView searchAdItemView = this.LJ;
                if (searchAdItemView != null) {
                    searchAdItemView.setVisibility(8);
                }
                AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
                if (awemeRawAdLJIILLIIL != null && awemeRawAdLJIILLIIL.getAdStyleType() == 23) {
                    if (this.LJ == null) {
                        this.LJ = (SearchAdItemView) C0YNY.LIZ(R.id.y_9, R.layout.__res_0x7f0d0608, this.LIZLLL);
                    }
                    SearchAdItemView searchAdItemView2 = this.LJ;
                    if (searchAdItemView2 != null) {
                        searchAdItemView2.setVisibility(0);
                    }
                    SearchAdItemView searchAdItemView3 = this.LJ;
                    if (searchAdItemView3 != null) {
                        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ != null) {
                            searchAdItemView3.b = awemeRawAdLIZIZ;
                        }
                        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (awemeRawAdLIZIZ2 != null) {
                            UrlModel imageUrl = awemeRawAdLIZIZ2.getImageUrl();
                            if (imageUrl != null) {
                                FrescoHelper.LJIIJJI(imageUrl, (RemoteImageView) searchAdItemView3.LIZ(R.id.a00));
                            }
                            String appName = awemeRawAdLIZIZ2.getAppName();
                            if (appName != null && appName.length() != 0) {
                                z = false;
                            } else {
                                z = true;
                            }
                            if (!z) {
                                ((TextView) searchAdItemView3.LIZ(R.id.a02)).setText(awemeRawAdLIZIZ2.getAppName());
                            } else {
                                User author = aweme.getAuthor();
                                if (author != null && (nickname = author.getNickname()) != null) {
                                    ((TextView) searchAdItemView3.LIZ(R.id.a02)).setText(nickname);
                                }
                            }
                            try {
                                appLike = awemeRawAdLIZIZ2.getAppLike();
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.sea.sea438", "biv", "java/lang/Exception", ProfileManager.VERSION);
                                appLike = 0.0f;
                            }
                            String appInstall = awemeRawAdLIZIZ2.getAppInstall();
                            if (appInstall != null && appInstall.length() != 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (z2) {
                                searchAdItemView3.LIZ(R.id.a03).setVisibility(8);
                            } else {
                                ((TextView) searchAdItemView3.LIZ(R.id.a03)).setText(awemeRawAdLIZIZ2.getAppInstall());
                                searchAdItemView3.LIZ(R.id.a03).setVisibility(0);
                            }
                            if (appLike > 0.0f) {
                                ((AdRatingView) searchAdItemView3.LIZ(R.id.vez)).setRatingProgress(appLike);
                                searchAdItemView3.LIZ(R.id.vez).setVisibility(0);
                                ViewGroup.LayoutParams layoutParams = searchAdItemView3.LIZ(R.id.vez).getLayoutParams();
                                layoutParams.height = ((AdRatingView) searchAdItemView3.LIZ(R.id.vez)).getRatingUnImage().getIntrinsicHeight();
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(searchAdItemView3.LIZ(R.id.vez), layoutParams);
                            } else {
                                searchAdItemView3.LIZ(R.id.vez).setVisibility(8);
                            }
                            String appInstall2 = awemeRawAdLIZIZ2.getAppInstall();
                            if (appInstall2 != null && appInstall2.length() != 0) {
                                z3 = false;
                            } else {
                                z3 = true;
                            }
                            if (!z3 && appLike > 0.0f) {
                                searchAdItemView3.LIZ(R.id.vex).setVisibility(0);
                                if (((ViewGroup) searchAdItemView3.LIZ(R.id.vey)).getChildCount() >= 2) {
                                    if ((((UIUtils.getScreenWidth(searchAdItemView3.getContext()) - ((int) UIUtils.dip2Px(searchAdItemView3.getContext(), 199.0f))) - ((TextView) searchAdItemView3.LIZ(R.id.a03)).getPaint().measureText(((DmtTextView) searchAdItemView3.LIZ(R.id.a03)).getText().toString())) - ((int) UIUtils.dip2Px(searchAdItemView3.getContext(), 17.0f))) - ((int) UIUtils.dip2Px(searchAdItemView3.getContext(), 2.0f)) < ((AdRatingView) searchAdItemView3.LIZ(R.id.vez)).getWrapContentWidth()) {
                                        searchAdItemView3.LIZ(R.id.vez).setVisibility(8);
                                        searchAdItemView3.LIZ(R.id.vex).setVisibility(8);
                                    }
                                }
                            } else {
                                searchAdItemView3.LIZ(R.id.vex).setVisibility(8);
                            }
                            String appInstall3 = awemeRawAdLIZIZ2.getAppInstall();
                            if (appInstall3 != null && appInstall3.length() != 0) {
                                z4 = false;
                            } else {
                                z4 = true;
                            }
                            if (z4 && appLike <= 0.0f) {
                                ((TextView) searchAdItemView3.LIZ(R.id.a0z)).setMaxLines(2);
                                searchAdItemView3.LIZ(R.id.vey).setVisibility(8);
                            } else {
                                ((TextView) searchAdItemView3.LIZ(R.id.a0z)).setMaxLines(1);
                                searchAdItemView3.LIZ(R.id.vey).setVisibility(0);
                            }
                            String title = awemeRawAdLIZIZ2.getTitle();
                            if (title == null) {
                                title = "";
                            }
                            if (title.length() == 0) {
                                searchAdItemView3.LIZ(R.id.a0z).setVisibility(8);
                            } else {
                                searchAdItemView3.LIZ(R.id.a0z).setVisibility(0);
                                TextView tv = (TextView) searchAdItemView3.LIZ(R.id.a0z);
                                Intrinsics.checkNotNullParameter(tv, "tv");
                                try {
                                    tv.setText(title);
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ad.sea.sea250", "setesaf1", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                }
                            }
                            String buttonText = awemeRawAdLIZIZ2.getButtonText();
                            if (buttonText != null && buttonText.length() != 0) {
                                z5 = false;
                            } else {
                                z5 = true;
                            }
                            if (!z5) {
                                ((AdTextProgressButton) searchAdItemView3.LIZ(R.id.u2c)).setIdleText(buttonText);
                            } else {
                                AdTextProgressButton adTextProgressButton = (AdTextProgressButton) searchAdItemView3.LIZ(R.id.u2c);
                                String string = searchAdItemView3.getContext().getResources().getString(R.string.__res_0x7f114ddf);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                adTextProgressButton.setIdleText(string);
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchAdItemView3.LIZ(R.id.a00), searchAdItemView3);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchAdItemView3.LIZ(R.id.a02), searchAdItemView3);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchAdItemView3.LIZ(R.id.a0z), searchAdItemView3);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchAdItemView3.LIZ(R.id.vey), searchAdItemView3);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchAdItemView3.LIZ(R.id.u2c), searchAdItemView3);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(searchAdItemView3.LIZ(R.id.gdf), searchAdItemView3);
                            searchAdItemView3.LIZJ();
                            searchAdItemView3.LIZIZ();
                            AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme);
                            if (awemeRawAdLIZIZ3 != null) {
                                pkgInfos = awemeRawAdLIZIZ3.getPkgInfos();
                            } else {
                                pkgInfos = null;
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(searchAdItemView3, R.id.a0__res_0x7f0a0ad9);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                if (pkgInfos != null && (awemeRawAd = searchAdItemView3.getAwemeRawAd()) != null && (searchOutflowAppInfoStyle = awemeRawAd.getSearchOutflowAppInfoStyle()) != null && searchOutflowAppInfoStyle.getShowStyle() == 1) {
                                    SearchViewCheckShowService.LJI().LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new Runnable() { // from class: X.0YSK
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", AwemeRawAdExtensions.LIZIZ(aweme), "othershow", null);
                                            c19818112ZcLJ.LIZLLL("download_compliance", "refer");
                                            c19818112ZcLJ.LJIIIZ();
                                        }
                                    });
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setPadding(0, 0, 0, (int) UIUtils.dip2Px(searchAdItemView3.getContext(), 12.0f));
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(searchAdItemView3.getContext().getResources(), R.color.BGPrimary));
                                    int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(searchAdItemView3.getContext().getResources(), R.color.__res_0x7f060198);
                                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, R.id._2wn_res_0x7f0abb9c);
                                    textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
                                    Context context2 = searchAdItemView3.getContext();
                                    if (context2 != null) {
                                        textView.setText(C0YUO.LIZ(context2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor, searchAdItemView3.getAwemeRawAd(), pkgInfos, false, 48));
                                    }
                                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                                    return;
                                }
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                            }
                        }
                    }
                }
            }
        }, new SearchAdFeedbackElement(c0yox), new C877570YOa(c0yox) { // from class: X.0YOm
            public LinearLayout LJ;
            public InterfaceC215114190j LJFF;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(c0yox);
                Intrinsics.checkNotNullParameter(c0yox, "searchAdElementParam");
            }

            @Override // X.C877570YOa
            public final void LJIILL(Aweme aweme) {
                boolean z;
                SearchData searchAdData;
                List<SearchKVModel> kvAbstractList;
                InterfaceC21506818zP interfaceC21506818zPLIZLLL;
                InterfaceC877700YOn interfaceC877700YOnLJIIJ;
                AwemeRawAd awemeRawAdLIZIZ;
                StyleTemplate styleTemplate;
                Map<String, ComponentData> componentDataMap;
                ComponentData componentData;
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                this.LIZJ = aweme;
                this.LJFF = this.LIZ.LJFF;
                if (LJIIZILJ() != null) {
                    LinearLayout linearLayout = this.LJ;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                    Aweme aweme2 = this.LIZJ;
                    if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (styleTemplate = awemeRawAdLIZIZ.styleTemplate) != null && (componentDataMap = styleTemplate.getComponentDataMap()) != null && (componentData = componentDataMap.get("2797")) != null && componentData.getMannorEnable()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z && this.LJFF != null) {
                        if (this.LJ == null) {
                            this.LJ = (LinearLayout) C0YNY.LIZ(R.id.y__, R.layout.__res_0x7f0d0609, this.LIZLLL);
                        }
                        InterfaceC215114190j interfaceC215114190j = this.LJFF;
                        if (interfaceC215114190j != null && (interfaceC21506818zPLIZLLL = interfaceC215114190j.LIZLLL("2797")) != null && (interfaceC877700YOnLJIIJ = interfaceC21506818zPLIZLLL.LJIIJ()) != null) {
                            View viewRealView = interfaceC877700YOnLJIIJ.realView();
                            if ((viewRealView instanceof ViewGroup) && ((ViewGroup) viewRealView).getChildCount() != 0) {
                                LinearLayout linearLayout2 = this.LJ;
                                if (linearLayout2 != null) {
                                    linearLayout2.setVisibility(0);
                                }
                                LinearLayout linearLayout3 = this.LJ;
                                if (linearLayout3 != null) {
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout3);
                                }
                            }
                            LinearLayout linearLayout4 = this.LJ;
                            if (linearLayout4 != null) {
                                linearLayout4.addView(viewRealView);
                            }
                            interfaceC877700YOnLJIIJ.sendEvent("mannor.onViewShow", null);
                            return;
                        }
                        return;
                    }
                    AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LIZJ);
                    if (awemeRawAdLIZIZ2 == null || (searchAdData = awemeRawAdLIZIZ2.getSearchAdData()) == null || (kvAbstractList = searchAdData.getKvAbstractList()) == null || kvAbstractList.isEmpty()) {
                        return;
                    }
                    if (this.LJ == null) {
                        this.LJ = (LinearLayout) C0YNY.LIZ(R.id.y__, R.layout.__res_0x7f0d0609, this.LIZLLL);
                    }
                    LinearLayout linearLayout5 = this.LJ;
                    if (linearLayout5 != null) {
                        linearLayout5.setVisibility(0);
                    }
                    LinearLayout linearLayout6 = this.LJ;
                    if (linearLayout6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout6);
                    }
                    List<SearchKVModel> kvAbstractList2 = searchAdData.getKvAbstractList();
                    if (kvAbstractList2 == null) {
                        return;
                    }
                    int i = 0;
                    for (Object obj : kvAbstractList2) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        SearchKVModel searchKVModel = (SearchKVModel) obj;
                        LinearLayout linearLayout7 = this.LJ;
                        if (linearLayout7 != null) {
                            DmtTextView dmtTextView = new DmtTextView(LJIIZILJ());
                            Drawable drawable = ContextCompat.getDrawable(dmtTextView.getContext(), R.drawable.__res_0x7f080be5);
                            if (drawable != null) {
                                drawable.setBounds(0, 0, drawable.getMinimumWidth(), drawable.getMinimumHeight());
                            }
                            dmtTextView.setCompoundDrawables(drawable, null, null, null);
                            dmtTextView.setCompoundDrawablePadding((int) UIUtils.dip2Px(dmtTextView.getContext(), 5.0f));
                            dmtTextView.setPadding(0, (int) UIUtils.dip2Px(dmtTextView.getContext(), 2.0f), 0, 0);
                            dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextPrimary));
                            dmtTextView.setTextSize(15.0f);
                            dmtTextView.setText(searchKVModel.LIZ());
                            dmtTextView.setSingleLine(true);
                            dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS13S0201000_21(this, dmtTextView, i, 1));
                            linearLayout7.addView(dmtTextView);
                        }
                        i = i2;
                    }
                }
            }

            @Override // X.C877570YOa, X.InterfaceC867880XuR
            public final void LIZIZ(View v, Aweme aweme) {
                SearchData searchAdData;
                List<SearchKVModel> kvAbstractList;
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(aweme, "aweme");
                super.LIZIZ(v, aweme);
                AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                if (awemeRawAdLIZIZ != null && (searchAdData = awemeRawAdLIZIZ.getSearchAdData()) != null && (kvAbstractList = searchAdData.getKvAbstractList()) != null && !kvAbstractList.isEmpty()) {
                    C19818112Zc c19818112ZcLJ = C21400218iD.LIZIZ().LJ("result_ad", AwemeRawAdExtensions.LIZIZ(aweme), "othershow", null);
                    c19818112ZcLJ.LIZLLL("card", "refer");
                    c19818112ZcLJ.LJIIIZ();
                }
            }
        }, new C0YO2(c0yox));
        this.LJI = listMutableListOf;
        if (((Boolean) SearchAdVideoBrandExperiment.LIZ.getValue()).booleanValue()) {
            C877500YNt c877500YNt = new C877500YNt(c0yox);
            this.LJIIIZ = c877500YNt;
            listMutableListOf.add(new C877570YOa(c0yox) { // from class: X.0YNq
                public MentionTextView LJ;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c0yox);
                    Intrinsics.checkNotNullParameter(c0yox, "searchAdElementParam");
                }

                @Override // X.C877570YOa
                public final void LJIILL(Aweme aweme) {
                    String title;
                    AdSearchOutflowStyleInfo adSearchOutflowStyleInfo;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    this.LIZJ = aweme;
                    MentionTextView mentionTextView = this.LJ;
                    if (mentionTextView != null) {
                        mentionTextView.setVisibility(8);
                    }
                    if (!C879230YUk.LJI(AwemeRawAdExtensions.LIZIZ(aweme)) && !C877410YNk.LJIILLIIL(AwemeRawAdExtensions.LIZIZ(aweme))) {
                        return;
                    }
                    AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                    String brandWordColor = null;
                    if (awemeRawAdLIZIZ != null && awemeRawAdLIZIZ.getAdSearchOutflowStyleInfo() != null) {
                        final AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme);
                        if (this.LJ == null) {
                            MentionTextView mentionTextView2 = (MentionTextView) C0YNY.LIZ(R.id.y_5_res_0x7f0aa4f3, R.layout.__res_0x7f0d0607, this.LIZLLL);
                            this.LJ = mentionTextView2;
                            if (mentionTextView2 != null) {
                                ViewGroup.LayoutParams layoutParams = mentionTextView2.getLayoutParams();
                                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                marginLayoutParams.topMargin = (int) UIUtils.dip2Px(this.LIZLLL.getContext(), 12.0f);
                                marginLayoutParams.bottomMargin = (int) UIUtils.dip2Px(this.LIZLLL.getContext(), 4.0f);
                            }
                        }
                        if (awemeRawAdLIZIZ2 == null || (adSearchOutflowStyleInfo = awemeRawAdLIZIZ2.getAdSearchOutflowStyleInfo()) == null || (title = adSearchOutflowStyleInfo.getTitle()) == null) {
                            title = "";
                        }
                        SpannableString spannableString = new SpannableString(title);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0YNr
                            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                            public final void updateDrawState(TextPaint ds) {
                                Intrinsics.checkNotNullParameter(ds, "ds");
                            }

                            @Override // android.text.style.ClickableSpan
                            public final void onClick(View widget) {
                                AwemeRawAd awemeRawAdLIZIZ3;
                                String creativeIdStr;
                                String microAppUrl;
                                AwemeRawAd awemeRawAdLIZIZ4;
                                C1554530qRk c1554530qRk;
                                AwemeRawAd awemeRawAdLIZIZ5;
                                AwemeRawAd awemeRawAdLIZIZ6;
                                Intrinsics.checkNotNullParameter(widget, "widget");
                                if (!NoDoubleClickUtils.isDoubleClick(widget) && !C877410YNk.LJIILLIIL(awemeRawAdLIZIZ2)) {
                                    C877470YNq c877470YNq = this;
                                    c877470YNq.getClass();
                                    if (C193I.LJFF(c877470YNq.LIZJ)) {
                                        EventBusWrapper.post(new C870250XyG("click_head"));
                                        IAdLogService iAdLogServiceLIZIZ = C21400218iD.LIZIZ();
                                        Aweme aweme2 = c877470YNq.LIZJ;
                                        C1554520qRj c1554520qRjLIZ = null;
                                        if (aweme2 != null) {
                                            awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme2);
                                        } else {
                                            awemeRawAdLIZIZ3 = null;
                                        }
                                        C19818112Zc c19818112ZcLJ = iAdLogServiceLIZIZ.LJ("result_ad", awemeRawAdLIZIZ3, "click", null);
                                        c19818112ZcLJ.LIZLLL(MiPushMessage.KEY_TITLE, "refer");
                                        Aweme aweme3 = c877470YNq.LIZJ;
                                        if (aweme3 == null || (awemeRawAdLIZIZ6 = AwemeRawAdExtensions.LIZIZ(aweme3)) == null || (creativeIdStr = awemeRawAdLIZIZ6.getCreativeIdStr()) == null) {
                                            creativeIdStr = "";
                                        }
                                        c19818112ZcLJ.LIZ(C21403418ij.LIZ(creativeIdStr));
                                        c19818112ZcLJ.LJIIIZ();
                                        Aweme aweme4 = c877470YNq.LIZJ;
                                        if (aweme4 != null && (awemeRawAdLIZIZ5 = AwemeRawAdExtensions.LIZIZ(aweme4)) != null) {
                                            microAppUrl = awemeRawAdLIZIZ5.getMicroAppUrl();
                                        } else {
                                            microAppUrl = null;
                                        }
                                        String strLIZ = C1678590tfq.LIZ(microAppUrl);
                                        Aweme aweme5 = c877470YNq.LIZJ;
                                        if (aweme5 != null) {
                                            c1554520qRjLIZ = C1550910qLu.LIZ(aweme5, MiPushMessage.KEY_TITLE);
                                        }
                                        if (strLIZ != null && c1554520qRjLIZ != null && (c1554530qRk = c1554520qRjLIZ.LIZLLL) != null) {
                                            c1554530qRk.LIZ = strLIZ;
                                        }
                                        C1678590tfq.LIZJ(strLIZ, "click");
                                        if (c877470YNq.LJIIZILJ() != null) {
                                            if (c1554520qRjLIZ != null) {
                                                IAdRouterTaskFactoryService iAdRouterTaskFactoryServiceLIZLLL = C21400218iD.LIZLLL();
                                                Context context2 = c877470YNq.LIZLLL.getContext();
                                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                                ((AdRouterTaskFactoryServiceImpl) iAdRouterTaskFactoryServiceLIZLLL).LJIIJJI(c1554520qRjLIZ, context2).execute();
                                            }
                                            Aweme aweme6 = c877470YNq.LIZJ;
                                            if (aweme6 != null && (awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme6)) != null) {
                                                C875460YFx.LIZ(awemeRawAdLIZIZ4);
                                            }
                                        }
                                    }
                                }
                            }
                        }, 0, title.length(), 17);
                        MentionTextView mentionTextView3 = this.LJ;
                        if (mentionTextView3 != null) {
                            if (awemeRawAdLIZIZ2 != null) {
                                brandWordColor = awemeRawAdLIZIZ2.getBrandWordColor();
                            }
                            if (TextUtils.isEmpty(brandWordColor)) {
                                mentionTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mentionTextView3.getResources(), R.color.__res_0x7f0601ad));
                            } else {
                                mentionTextView3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(brandWordColor));
                            }
                            mentionTextView3.setSingleLine();
                            mentionTextView3.setEllipsize(TextUtils.TruncateAt.END);
                            mentionTextView3.setText(spannableString);
                            mentionTextView3.setTextSize(17.0f);
                            mentionTextView3.setTypeface(Typeface.defaultFromStyle(1));
                            mentionTextView3.setVisibility(0);
                            mentionTextView3.setMovementMethod(LinkMovementMethod.getInstance());
                            mentionTextView3.setHighlightColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mentionTextView3.getResources(), R.color.SDQuaternary));
                            return;
                        }
                        return;
                    }
                    MentionTextView mentionTextView4 = this.LJ;
                    if (mentionTextView4 == null) {
                        return;
                    }
                    mentionTextView4.setVisibility(8);
                }

                @Override // X.C877570YOa, X.InterfaceC867880XuR
                public final void LIZIZ(View v, Aweme aweme) {
                    String microAppUrl;
                    Intrinsics.checkNotNullParameter(v, "v");
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    if (!C879230YUk.LJI(AwemeRawAdExtensions.LIZIZ(aweme)) && !C877410YNk.LJIILLIIL(AwemeRawAdExtensions.LIZIZ(aweme))) {
                        return;
                    }
                    AwemeRawAd awemeRawAdLJIILLIIL = LJIILLIIL();
                    if (awemeRawAdLJIILLIIL != null) {
                        microAppUrl = awemeRawAdLJIILLIIL.getMicroAppUrl();
                    } else {
                        microAppUrl = null;
                    }
                    C1678590tfq.LIZJ(microAppUrl, "show");
                }
            });
            listMutableListOf.add(c877500YNt);
            listMutableListOf.add(new C877570YOa(c0yox) { // from class: X.0YNv
                public SearchAdChallengeView LJ;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(c0yox);
                    Intrinsics.checkNotNullParameter(c0yox, "searchAdElementParam");
                }

                @Override // X.C877570YOa
                public final void LJIILL(Aweme aweme) {
                    C0YOX c0yox2;
                    C0YOR c0yor;
                    List<Challenge> listLJI;
                    C0YOR c0yor2;
                    List<Challenge> listLJI2;
                    AwemeRawAd awemeRawAdLJIILLIIL;
                    SearchAdChallengeView searchAdChallengeView;
                    LinearLayout.LayoutParams layoutParams;
                    AwemeRawAd awemeRawAdLIZIZ;
                    AdSearchOutflowStyleInfo adSearchOutflowStyleInfo;
                    Intrinsics.checkNotNullParameter(aweme, "aweme");
                    this.LIZJ = aweme;
                    SearchAdChallengeView searchAdChallengeView2 = this.LJ;
                    if (searchAdChallengeView2 != null) {
                        searchAdChallengeView2.setVisibility(8);
                    }
                    if (!C879230YUk.LJI(AwemeRawAdExtensions.LIZIZ(aweme)) && !C877410YNk.LJIILLIIL(AwemeRawAdExtensions.LIZIZ(aweme))) {
                        return;
                    }
                    Aweme aweme2 = this.LIZJ;
                    ViewGroup.LayoutParams layoutParams2 = null;
                    if ((aweme2 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) == null || (adSearchOutflowStyleInfo = awemeRawAdLIZIZ.getAdSearchOutflowStyleInfo()) == null || adSearchOutflowStyleInfo.getProductInfos() == null) && (c0yox2 = this.LIZ) != null && (c0yor = c0yox2.LJ) != null && (listLJI = c0yor.LJI()) != null && !listLJI.isEmpty()) {
                        if (this.LJ == null) {
                            SearchAdChallengeView searchAdChallengeView3 = (SearchAdChallengeView) C0YNY.LIZ(R.id.y_l_res_0x7f0aa4de, R.layout.__res_0x7f0d3117, this.LIZLLL);
                            this.LJ = searchAdChallengeView3;
                            if (searchAdChallengeView3 != null) {
                                layoutParams2 = searchAdChallengeView3.getLayoutParams();
                            }
                            if ((layoutParams2 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams2) != null) {
                                layoutParams.topMargin = 0;
                                layoutParams.bottomMargin = 0;
                            }
                            this.LJ = (SearchAdChallengeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZLLL, R.id.dal);
                        }
                        SearchAdChallengeView searchAdChallengeView4 = this.LJ;
                        if (searchAdChallengeView4 != null) {
                            searchAdChallengeView4.setVisibility(0);
                        }
                        C0YOX c0yox3 = this.LIZ;
                        if (c0yox3 != null && (c0yor2 = c0yox3.LJ) != null && (listLJI2 = c0yor2.LJI()) != null && (awemeRawAdLJIILLIIL = LJIILLIIL()) != null && (searchAdChallengeView = this.LJ) != null) {
                            searchAdChallengeView.LIZ(awemeRawAdLJIILLIIL, listLJI2);
                        }
                    }
                }
            });
            listMutableListOf.add(new SearchAdBrandVideo3dElement(c0yox));
            listMutableListOf.add(new C877640YOh(c0yox));
        }
    }
}
