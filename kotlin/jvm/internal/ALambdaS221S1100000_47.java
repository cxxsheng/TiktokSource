package kotlin.jvm.internal;

import X.C0Z8X;
import X.C1BVV;
import X.C1F2C;
import X.C2217731BkG;
import X.C2218011Bki;
import X.C2218071Bko;
import X.C2218281Bl9;
import X.C2218291BlA;
import X.C2218641Blj;
import X.C2222271Bra;
import X.C2222931Bse;
import X.C853520XTn;
import X.InterfaceC2213031Bcg;
import X.InterfaceC2222301Brd;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.accessibility.AccessibilityEvent;
import android.webkit.WebView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.bst.impl.boundview.BSTNodeCreatorManager$searchPipeline$1;
import com.bytedance.android.live.broadcast.liveprocast.ByteCastSinkWrapper;
import com.bytedance.bdp.app.miniapp.reader.domain.ReaderClient;
import com.bytedance.bdp.app.miniapp.reader.domain.compose.PageFactory;
import com.bytedance.bdp.app.miniapp.reader.host.ReaderDataStorageService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.utility.android.ClipboardCompat;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.lynx.webview.glue.IWebViewExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.business.route.RecommendMiniGameServiceImpl;
import com.minigame.merge.miniapp.net.cookie.MiniAppCookieStore;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.SearchSynthesisBulletActivity;
import com.ss.android.ugc.aweme.bullet.VideoTranscodeHelper;
import com.ss.android.ugc.aweme.bullet.VideoTranscodeTiming;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeBlackList$Video;
import com.ss.android.ugc.aweme.bullet.transcode.TranscodeScc;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeSccOptimize;
import com.ss.android.ugc.aweme.bullet.transcode.ab.TranscodeSccOptimizeNotHideShowPage;
import com.ss.android.ugc.aweme.bullet.transcode.ab.VideoTranscodeUseNativePlayer;
import com.ss.android.ugc.aweme.bullet.transcode.mob.TranscodeMoreOptionsItemClickEvent;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.awemeuser.AwemeUserCardEvents;
import com.tt.miniapp.component.awemeuser.AwemeUserCardView;
import com.tt.miniapp.component.awemeuser.LivePreviewAwemeUserCardView;
import com.tt.miniapp.component.nativeview.livepreview.event.LivePreviewEvents;
import com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public class ALambdaS221S1100000_47 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS221S1100000_47(C2217731BkG c2217731BkG, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2217731BkG;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS221S1100000_47(ReaderClient readerClient, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = readerClient;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS221S1100000_47(SearchSynthesisBulletActivity searchSynthesisBulletActivity, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchSynthesisBulletActivity;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS221S1100000_47(MFTopTabComponent mFTopTabComponent, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = mFTopTabComponent;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS221S1100000_47(ALambdaS269S0300000_47 aLambdaS269S0300000_47, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = aLambdaS269S0300000_47;
        this.s0 = str;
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
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        return new MiniAppCookieStore((Context) aLambdaS221S1100000_47.l1, aLambdaS221S1100000_47.s0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        ((RecommendMiniGameServiceImpl) aLambdaS221S1100000_47.l1).destroyRecommendGame(aLambdaS221S1100000_47.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        ((RecommendMiniGameServiceImpl) aLambdaS221S1100000_47.l1).hideRecommendGame(aLambdaS221S1100000_47.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        if (!VideoTranscodeHelper.LJIIJJI((VideoTranscodeHelper) aLambdaS221S1100000_47.l1, aLambdaS221S1100000_47.s0, 1, null, 4, 4)) {
            ((VideoTranscodeHelper) aLambdaS221S1100000_47.l1).LJIIL();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        C2222271Bra c2222271Bra = ((ReaderClient) aLambdaS221S1100000_47.l1).LIZ;
        if (c2222271Bra != null) {
            String contentId = aLambdaS221S1100000_47.s0;
            Intrinsics.checkNotNullParameter(contentId, "contentId");
            InterfaceC2222301Brd interfaceC2222301Brd = c2222271Bra.d;
            if (interfaceC2222301Brd != null) {
                interfaceC2222301Brd.LJ(contentId);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        BdpLogger.i("ReaderClient", "renderChapter: render layout");
        C2222271Bra c2222271Bra = ((ReaderClient) aLambdaS221S1100000_47.l1).LIZ;
        if (c2222271Bra != null) {
            c2222271Bra.LIZIZ(aLambdaS221S1100000_47.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        if (!(((PageFactory) aLambdaS221S1100000_47.l1).LJIILJJIL.get(aLambdaS221S1100000_47.s0) instanceof C2222931Bse)) {
            ((PageFactory) aLambdaS221S1100000_47.l1).LJIILJJIL.remove(aLambdaS221S1100000_47.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchPipeline failed (");
        sb.append((C1F2C) ((ALambdaS269S0300000_47) aLambdaS221S1100000_47.l1).l1);
        sb.append(") reason:");
        sb.append(aLambdaS221S1100000_47.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchPipeline failed (");
        sb.append((C1F2C) ((ALambdaS269S0300000_47) aLambdaS221S1100000_47.l1).l1);
        sb.append(") reason:");
        sb.append(aLambdaS221S1100000_47.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        ((C2217731BkG) aLambdaS221S1100000_47.l1).LJ = true;
        ((C2217731BkG) aLambdaS221S1100000_47.l1).LJI = 4;
        if (((C2217731BkG) aLambdaS221S1100000_47.l1).LJFF && Intrinsics.areEqual(((C2217731BkG) aLambdaS221S1100000_47.l1).LJII, "play")) {
            ((C2217731BkG) aLambdaS221S1100000_47.l1).LJI = 5;
        }
        ((C2217731BkG) aLambdaS221S1100000_47.l1).LJFF = false;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        View tabView;
        C1BVV c1bvv = ((MFTopTabComponent) aLambdaS221S1100000_47.l1).g;
        if (c1bvv != null && (tabView = c1bvv.getTabView(aLambdaS221S1100000_47.s0)) != null) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(8);
            accessibilityEventObtain.setPackageName(tabView.getContext().getPackageName());
            accessibilityEventObtain.setClassName(tabView.getClass().getName());
            accessibilityEventObtain.setSource(tabView);
            tabView.getParent().requestSendAccessibilityEvent(tabView, accessibilityEventObtain);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("searchPipeline canceled(");
        sb.append(((BSTNodeCreatorManager$searchPipeline$1) aLambdaS221S1100000_47.l1).LJ);
        sb.append(") reason:");
        sb.append(aLambdaS221S1100000_47.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        CopyOnWriteArraySet<InterfaceC2213031Bcg> copyOnWriteArraySet = ((ByteCastSinkWrapper) aLambdaS221S1100000_47.l1).LJI.get(aLambdaS221S1100000_47.s0);
        if (copyOnWriteArraySet != null) {
            ByteCastSinkWrapper byteCastSinkWrapper = (ByteCastSinkWrapper) aLambdaS221S1100000_47.l1;
            Iterator<InterfaceC2213031Bcg> it = copyOnWriteArraySet.iterator();
            while (it.hasNext()) {
                it.next().onConnected(byteCastSinkWrapper.LIZIZ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        ((ReaderDataStorageService) aLambdaS221S1100000_47.l1).totalLruIfSumReachLimit("sdk", CollectionsKt__CollectionsJVMKt.listOf(aLambdaS221S1100000_47.s0));
        ((ReaderDataStorageService) aLambdaS221S1100000_47.l1).totalLruIfSumReachLimit("user", CollectionsKt__CollectionsJVMKt.listOf(aLambdaS221S1100000_47.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        ClipboardCompat.setText((SearchSynthesisBulletActivity) aLambdaS221S1100000_47.l1, "", aLambdaS221S1100000_47.s0);
        DuxToast.showText((SearchSynthesisBulletActivity) aLambdaS221S1100000_47.l1, R.string.__res_0x7f118c02);
        JSONObject jSONObject = ((SearchSynthesisBulletActivity) aLambdaS221S1100000_47.l1).d.LJIIIZ;
        if (jSONObject != null) {
            TranscodeMoreOptionsItemClickEvent transcodeMoreOptionsItemClickEvent = new TranscodeMoreOptionsItemClickEvent();
            transcodeMoreOptionsItemClickEvent.LJIL(jSONObject.optString("search_id"));
            transcodeMoreOptionsItemClickEvent.LJJ(jSONObject.optString("search_result_id"));
            transcodeMoreOptionsItemClickEvent.LJJI(C2218641Blj.LIZ(jSONObject));
            transcodeMoreOptionsItemClickEvent.appendCustomParams("toutiao_web_function_type", "copy_link");
            transcodeMoreOptionsItemClickEvent.post();
        }
        VideoTranscodeHelper videoTranscodeHelperT4 = ((SearchSynthesisBulletActivity) aLambdaS221S1100000_47.l1).t4();
        if (videoTranscodeHelperT4 != null) {
            videoTranscodeHelperT4.LJII("copy");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        LivePreviewView livePreviewView = (LivePreviewView) aLambdaS221S1100000_47.l1;
        MiniAppContext miniAppContext = ((LivePreviewView) aLambdaS221S1100000_47.l1).getLivePreviewComponent().getMiniAppContext();
        AbsoluteLayout viewParent = ((LivePreviewView) aLambdaS221S1100000_47.l1).getViewParent();
        int webViewId = ((LivePreviewView) aLambdaS221S1100000_47.l1).getLivePreviewComponent().getWebViewId();
        String str = aLambdaS221S1100000_47.s0;
        final LivePreviewView livePreviewView2 = (LivePreviewView) aLambdaS221S1100000_47.l1;
        livePreviewView.awemeUserCardView = new LivePreviewAwemeUserCardView(miniAppContext, viewParent, webViewId, str, "", new AwemeUserCardView.CardEventSubscriber() { // from class: com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView$showFollowPanel$1$1
            @Override // com.tt.miniapp.component.awemeuser.AwemeUserCardView.CardEventSubscriber
            public void onEvent(Event event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof AwemeUserCardEvents.OnUserDataReady) {
                    BdpLogger.i("api_LivePreviewView", "onUserDataReady");
                    BdpPool.runOnMain(new ALambdaS878S0100000_47(livePreviewView2, 294));
                    return;
                }
                if (event instanceof AwemeUserCardEvents.OnClickFollow) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onClickFollow: ");
                    AwemeUserCardEvents.OnClickFollow onClickFollow = (AwemeUserCardEvents.OnClickFollow) event;
                    sb.append(onClickFollow.isFollowed());
                    BdpLogger.i("api_LivePreviewView", StringBuilderCache.release(sb));
                    if (!onClickFollow.isFollowed()) {
                        return;
                    }
                    livePreviewView2.getEventsSubscriber().onEvent(new LivePreviewEvents.OnPreviewFollowUpEvent());
                    return;
                }
                if (event instanceof AwemeUserCardEvents.OnClose) {
                    BdpLogger.i("api_LivePreviewView", "onClose");
                    livePreviewView2.getLivePreviewComponent().destroy();
                    return;
                }
                if (event instanceof AwemeUserCardEvents.OnClickNickname) {
                    BdpLogger.i("api_LivePreviewView", "onClickNickname");
                    livePreviewView2.getEventsSubscriber().onEvent(new LivePreviewEvents.OnPreviewJumpIntoAwemePageEvent());
                    return;
                }
                if (event instanceof AwemeUserCardEvents.OnClickAvatar) {
                    BdpLogger.i("api_LivePreviewView", "onClickAvatar");
                    livePreviewView2.getEventsSubscriber().onEvent(new LivePreviewEvents.OnPreviewJumpIntoAwemePageEvent());
                } else {
                    if (event instanceof AwemeUserCardEvents.OnFollowedWhenRefresh) {
                        BdpLogger.i("api_LivePreviewView", "onFollowedWhenRefresh");
                        final LivePreviewView livePreviewView3 = livePreviewView2;
                        BdpPool.postMain(PageSessionHandleDelay.DEFAULT, new Runnable() { // from class: com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView$showFollowPanel$1$1$onEvent$2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewPropertyAnimator viewPropertyAnimatorAnimate;
                                ViewPropertyAnimator viewPropertyAnimatorAlpha;
                                ViewPropertyAnimator duration;
                                View view = livePreviewView3.followPanelLayout;
                                if (view != null && (viewPropertyAnimatorAnimate = view.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null) {
                                    final LivePreviewView livePreviewView4 = livePreviewView3;
                                    ViewPropertyAnimator viewPropertyAnimatorWithEndAction = duration.withEndAction(new Runnable() { // from class: com.tt.miniapp.component.nativeview.livepreview.view.LivePreviewView$showFollowPanel$1$1$onEvent$2.1
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            livePreviewView4.getLivePreviewComponent().destroy();
                                        }
                                    });
                                    if (viewPropertyAnimatorWithEndAction != null) {
                                        viewPropertyAnimatorWithEndAction.start();
                                    }
                                }
                            }
                        });
                        livePreviewView2.getEventsSubscriber().onEvent(new LivePreviewEvents.OnPreviewFollowUpEvent());
                        return;
                    }
                    if (!(event instanceof AwemeUserCardEvents.OnErrorEvent)) {
                        return;
                    }
                    AwemeUserCardEvents.OnErrorEvent onErrorEvent = (AwemeUserCardEvents.OnErrorEvent) event;
                    livePreviewView2.getEventsSubscriber().onEvent(new LivePreviewEvents.OnPreviewErrorEvent(onErrorEvent.getErrNo(), onErrorEvent.getErrMsg()));
                }
            }
        });
        ((LivePreviewView) aLambdaS221S1100000_47.l1).reporter.reportLivePreviewFollowCardShow();
        ((LivePreviewView) aLambdaS221S1100000_47.l1).getEventsSubscriber().onEvent(new LivePreviewEvents.OnPreviewShowFollowBtnEvent());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        IKitViewService kitView;
        SearchSynthesisBulletActivity searchSynthesisBulletActivity = (SearchSynthesisBulletActivity) aLambdaS221S1100000_47.l1;
        C2218291BlA c2218291BlA = searchSynthesisBulletActivity.e;
        C2218281Bl9 c2218281Bl9 = searchSynthesisBulletActivity.d;
        String str = aLambdaS221S1100000_47.s0;
        c2218291BlA.getClass();
        C2218291BlA.LJIIIIZZ(c2218281Bl9, str, "turn_on_transcode");
        Lazy lazy = TranscodeBlackList$Video.LIZ;
        String str2 = aLambdaS221S1100000_47.s0;
        if (str2 != null) {
            Set<String> mutableSet = CollectionsKt___CollectionsKt.toMutableSet(TranscodeBlackList$Video.LIZIZ());
            mutableSet.remove(str2);
            TranscodeBlackList$Video.LIZ().storeStringSet("local_transcode_black_list_video", mutableSet);
        }
        VideoTranscodeHelper videoTranscodeHelperT4 = ((SearchSynthesisBulletActivity) aLambdaS221S1100000_47.l1).t4();
        if (videoTranscodeHelperT4 != null) {
            videoTranscodeHelperT4.LJIL = false;
        }
        VideoTranscodeHelper videoTranscodeHelperT42 = ((SearchSynthesisBulletActivity) aLambdaS221S1100000_47.l1).t4();
        if (videoTranscodeHelperT42 != null) {
            videoTranscodeHelperT42.LJIILIIL();
            BulletContainerView bulletContainerView = videoTranscodeHelperT42.LJIJJLI;
            if (bulletContainerView != null) {
                bulletContainerView.setLoadingView(videoTranscodeHelperT42.LJIILJJIL);
            }
            BulletContainerView bulletContainerView2 = videoTranscodeHelperT42.LJIJJLI;
            if (bulletContainerView2 != null) {
                bulletContainerView2.dispatchShowLoading();
            }
            videoTranscodeHelperT42.LJIILL(true);
        }
        VideoTranscodeHelper videoTranscodeHelperT43 = ((SearchSynthesisBulletActivity) aLambdaS221S1100000_47.l1).t4();
        if (videoTranscodeHelperT43 != null) {
            BulletContainerView bulletContainerView3 = ((SearchSynthesisBulletActivity) aLambdaS221S1100000_47.l1).getBulletContainerView();
            if (bulletContainerView3 != null) {
                kitView = bulletContainerView3.getKitView();
            } else {
                kitView = null;
            }
            SearchSynthesisBulletActivity searchSynthesisBulletActivity2 = (SearchSynthesisBulletActivity) aLambdaS221S1100000_47.l1;
            videoTranscodeHelperT43.LJFF(kitView, searchSynthesisBulletActivity2.n, searchSynthesisBulletActivity2, aLambdaS221S1100000_47.s0, VideoTranscodeTiming.CLICK_VIDEO_TRANSCODE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS221S1100000_47 aLambdaS221S1100000_47) {
        ContextProviderFactory contextProviderFactory;
        WebView webViewLJI;
        C2218011Bki c2218011BkiLJ;
        if (TranscodeSccOptimize.LIZ() && ((Boolean) TranscodeSccOptimizeNotHideShowPage.LIZ.getValue()).booleanValue()) {
            BulletContainerView bulletContainerView = ((VideoTranscodeHelper) aLambdaS221S1100000_47.l1).LJIJJLI;
            if (bulletContainerView != null && (webViewLJI = C2218071Bko.LJI(bulletContainerView)) != null && (c2218011BkiLJ = C2218071Bko.LJ(webViewLJI, true)) != null) {
                c2218011BkiLJ.LIZLLL = true;
            }
        } else {
            ((VideoTranscodeHelper) aLambdaS221S1100000_47.l1).LJIIL();
        }
        if (!C0Z8X.LIZ(((VideoTranscodeHelper) aLambdaS221S1100000_47.l1).LIZJ)) {
            C853520XTn.LJII(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"), ((VideoTranscodeHelper) aLambdaS221S1100000_47.l1).LIZJ);
        }
        if (VideoTranscodeUseNativePlayer.LIZ()) {
            ((VideoTranscodeHelper) aLambdaS221S1100000_47.l1).LIZJ.showLoadingView();
        }
        BulletContainerView bulletContainerView2 = ((VideoTranscodeHelper) aLambdaS221S1100000_47.l1).LIZ;
        Uri uri = Uri.parse(aLambdaS221S1100000_47.s0);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        if (TranscodeSccOptimize.LIZ() && ((Boolean) TranscodeSccOptimizeNotHideShowPage.LIZ.getValue()).booleanValue()) {
            contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerProvider(BulletWebViewClient.class, new ALambdaS878S0100000_47((VideoTranscodeHelper) aLambdaS221S1100000_47.l1, 171));
        } else {
            contextProviderFactory = null;
        }
        final VideoTranscodeHelper videoTranscodeHelper = (VideoTranscodeHelper) aLambdaS221S1100000_47.l1;
        bulletContainerView2.loadUri(uri, null, contextProviderFactory, new IBulletLifeCycle.Base() { // from class: X.1Bka
            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri2, IKitViewService iKitViewService) {
                C2218011Bki c2218011BkiLJ2;
                Intrinsics.checkNotNullParameter(uri2, "uri");
                super.onLoadUriSuccess(uri2, iKitViewService);
                WebView webViewLJI2 = C2218071Bko.LJI(videoTranscodeHelper.LIZ);
                if (webViewLJI2 != null && (c2218011BkiLJ2 = C2218071Bko.LJ(webViewLJI2, false)) != null) {
                    c2218011BkiLJ2.LIZIZ = "real";
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri2, Throwable e) {
                C2218011Bki c2218011BkiLJ2;
                Intrinsics.checkNotNullParameter(uri2, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                super.onLoadFail(uri2, e);
                WebView webViewLJI2 = C2218071Bko.LJI(videoTranscodeHelper.LIZ);
                if (webViewLJI2 != null && (c2218011BkiLJ2 = C2218071Bko.LJ(webViewLJI2, false)) != null) {
                    c2218011BkiLJ2.LIZIZ = "real";
                }
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onKitViewCreate(Uri uri2, IKitViewService iKitViewService) throws JSONException {
                View viewRealView;
                C2218011Bki c2218011BkiLJ2;
                Intrinsics.checkNotNullParameter(uri2, "uri");
                super.onKitViewCreate(uri2, iKitViewService);
                WebView webView = null;
                if (iKitViewService != null) {
                    viewRealView = iKitViewService.realView();
                } else {
                    viewRealView = null;
                }
                if (viewRealView instanceof WebView) {
                    webView = (WebView) viewRealView;
                }
                if (webView != null && (c2218011BkiLJ2 = C2218071Bko.LJ(webView, true)) != null) {
                    c2218011BkiLJ2.LIZ = "11";
                    if (TranscodeSccOptimize.LIZ()) {
                        c2218011BkiLJ2.LIZJ = true;
                        c2218011BkiLJ2.LIZIZ = "open_video";
                    }
                }
                TTWebViewExtension tTWebViewExtension = new TTWebViewExtension(webView);
                if (TranscodeSccOptimize.LIZ()) {
                    TranscodeScc transcodeScc = TranscodeScc.LIZ;
                    String str = videoTranscodeHelper.LIZJ.d.LIZJ;
                    transcodeScc.getClass();
                    TranscodeScc.LIZ(tTWebViewExtension, str);
                }
                TranscodeScc transcodeScc2 = TranscodeScc.LIZ;
                SearchSynthesisBulletActivity searchSynthesisBulletActivity = videoTranscodeHelper.LIZJ;
                transcodeScc2.getClass();
                tTWebViewExtension.setTTSafeBrowsingListener((IWebViewExtension.TTSafeBrowsingListener) new C2218731Bls(iKitViewService, searchSynthesisBulletActivity, "11"));
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS221S1100000_47(RecommendMiniGameServiceImpl recommendMiniGameServiceImpl, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = recommendMiniGameServiceImpl;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS221S1100000_47(Context context, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS221S1100000_47(BSTNodeCreatorManager$searchPipeline$1 bSTNodeCreatorManager$searchPipeline$1, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = bSTNodeCreatorManager$searchPipeline$1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS221S1100000_47(LivePreviewView livePreviewView, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = livePreviewView;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS221S1100000_47(VideoTranscodeHelper videoTranscodeHelper, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoTranscodeHelper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS221S1100000_47(PageFactory pageFactory, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = pageFactory;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS221S1100000_47(ByteCastSinkWrapper byteCastSinkWrapper, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = byteCastSinkWrapper;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS221S1100000_47(ReaderDataStorageService readerDataStorageService, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = readerDataStorageService;
        this.s0 = str;
    }
}
