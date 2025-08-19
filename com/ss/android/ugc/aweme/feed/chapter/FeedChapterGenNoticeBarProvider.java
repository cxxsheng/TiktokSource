package com.ss.android.ugc.aweme.feed.chapter;

import X.C0XNL;
import X.C1080210e6i;
import X.C19U2;
import X.C21588019Tv;
import X.C21588119Tw;
import X.InterfaceC1058130dX6;
import X.InterfaceC1058140dX7;
import X.InterfaceC1659530tB6;
import X.InterfaceC2209508eQ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.OnShowHeightChangeListener;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarIcon;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.ContentConsumptionViewHolderDelegate;
import com.ss.android.ugc.aweme.feed.settings.GeneralVideoScalingSettings;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ugc.aweme.RecommendChapterInfo;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS517S0200000_44;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.ALambdaS970S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedChapterGenNoticeBarProvider implements IBottomBarProvider {
    public static volatile FeedChapterGenNoticeBarProvider b;
    public DuxBasicPanel a;

    public static FeedChapterGenNoticeBarProvider LJIIIZ() {
        if (b == null) {
            synchronized (FeedChapterGenNoticeBarProvider.class) {
                if (b == null) {
                    b = new FeedChapterGenNoticeBarProvider();
                }
            }
        }
        return b;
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
        return "recommend_chapter_gen";
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIIIZZ() {
        return C1080210e6i.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LIZIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return true;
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

    public final HashMap<String, String> LJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        HashMap<String, String> map = new HashMap<>();
        map.put("generate_progress", LJIIZILJ(videoItemParams));
        map.put("chapter_type", LJIJJ(videoItemParams));
        return map;
    }

    public static String LJIIZILJ(VideoItemParams videoItemParams) {
        RecommendChapterInfo recommendChapterInfo;
        Integer numValueOf;
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (recommendChapterInfo = aweme.recommendChapterInfo) != null && recommendChapterInfo.chapterRecommendSource == 1) {
            RecommendChapterInfo recommendChapterInfo2 = videoItemParams.getAweme().recommendChapterInfo;
            if (recommendChapterInfo2 != null) {
                numValueOf = Integer.valueOf(recommendChapterInfo2.generationStatus);
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                if (numValueOf.intValue() == 0) {
                    return "3";
                }
                if (numValueOf.intValue() != 1) {
                    if (numValueOf.intValue() == 2) {
                        return "2";
                    }
                    return "";
                }
                return ProfileManager.VERSION;
            }
            return "";
        }
        return ProfileManager.VERSION;
    }

    public static String LJIJJ(VideoItemParams videoItemParams) {
        Integer numValueOf;
        RecommendChapterInfo recommendChapterInfo;
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (recommendChapterInfo = aweme.recommendChapterInfo) != null) {
            numValueOf = Integer.valueOf(recommendChapterInfo.chapterRecommendSource);
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 1) {
                return ProfileManager.VERSION;
            }
            if (numValueOf.intValue() == 2) {
                return "2";
            }
            return "";
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Aweme aweme = videoItemParams.getAweme();
        HashMap<String, String> map = new HashMap<>();
        map.put("bar_name", "recommend_chapter_gen");
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        map.put("group_id", aid);
        map.put("generate_progress", LJIIZILJ(videoItemParams));
        map.put("chapter_type", LJIJJ(videoItemParams));
        return map;
    }

    public final HashMap<String, String> LJJIIJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        videoItemParams.getClass();
        HashMap<String, String> map = new HashMap<>();
        map.put("bar_name", "recommend_chapter_gen");
        map.put("generate_progress", LJIIZILJ(videoItemParams));
        map.put("chapter_type", LJIJJ(videoItemParams));
        return map;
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
        return LJJIIJ(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return LJ(videoItemParams);
    }

    public static void LJJII(VideoItemParams videoItemParams, Function0 function0) {
        ContentConsumptionViewHolderDelegate contentConsumptionViewHolderDelegate;
        FragmentActivity fragmentActivity;
        OnShowHeightChangeListener onShowHeightChangeListener;
        InterfaceC2209508eQ onCommentTransYStartListener;
        InterfaceC1058130dX6 onPanelHeightChangeListener;
        Function2 aLambdaS970S0100000_33;
        IFeedViewHolder currentViewHolderP;
        Aweme aweme = videoItemParams.getAweme();
        if (aweme == null) {
            return;
        }
        String str = "";
        ChapterUtil.LIZJ(aweme, "");
        videoItemParams.LJJLIIIJJI(aweme);
        InterfaceC1659530tB6 interfaceC1659530tB6 = videoItemParams.mFeedContext;
        InterfaceC1058140dX7 onPanelTransYStartListener = null;
        if (interfaceC1659530tB6 != null && (currentViewHolderP = interfaceC1659530tB6.getCurrentViewHolderP()) != null) {
            contentConsumptionViewHolderDelegate = (ContentConsumptionViewHolderDelegate) currentViewHolderP.getDelegateP(ContentConsumptionViewHolderDelegate.class);
        } else {
            contentConsumptionViewHolderDelegate = null;
        }
        Activity activityP = videoItemParams.mFeedContext.getActivityP();
        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
            C19U2 c19u2 = ChapterListDialogFragment.Companion;
            FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            if (contentConsumptionViewHolderDelegate != null) {
                onShowHeightChangeListener = contentConsumptionViewHolderDelegate.getOnShowHeightChangeListener(AFLambdaS403S0000000_44.get$arr$(134));
                onCommentTransYStartListener = contentConsumptionViewHolderDelegate.getOnCommentTransYStartListener(null);
                onPanelHeightChangeListener = contentConsumptionViewHolderDelegate.getOnPanelHeightChangeListener(null);
                onPanelTransYStartListener = contentConsumptionViewHolderDelegate.getOnPanelTransYStartListener(null);
            } else {
                onShowHeightChangeListener = null;
                onCommentTransYStartListener = null;
                onPanelHeightChangeListener = null;
            }
            if (Intrinsics.areEqual(videoItemParams.getEventType(), "system_message")) {
                str = "from_schema";
            }
            if (GeneralVideoScalingSettings.LIZ()) {
                aLambdaS970S0100000_33 = new ALambdaS961S0100000_24(contentConsumptionViewHolderDelegate, 48);
            } else {
                aLambdaS970S0100000_33 = new ALambdaS970S0100000_33(videoItemParams, 30);
            }
            C21588119Tw c21588119Tw = new C21588119Tw(0, null, aLambdaS970S0100000_33, 0, false, str, new ALambdaS517S0200000_44(aweme, (Aweme) function0, (Function0<Unit>) 22), 111);
            c19u2.getClass();
            C19U2.LIZ(supportFragmentManager, c21588119Tw, videoItemParams, onShowHeightChangeListener, onCommentTransYStartListener, onPanelHeightChangeListener, onPanelTransYStartListener);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0062 A[PHI: r3
      0x0062: PHI (r3v2 boolean) = (r3v1 boolean), (r3v4 boolean), (r3v4 boolean) binds: [B:37:0x0071, B:23:0x0058, B:27:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(com.ss.android.ugc.aweme.feed.model.BottomBarInfo r8, com.ss.android.ugc.aweme.feed.model.VideoItemParams r9) {
        /*
            r7 = this;
            java.lang.String r0 = "videoItemParams"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "barInfo"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.10Kk r0 = X.C19270310Kk.LIZIZ
            X.0W4u r3 = r0.LJIILL()
            java.lang.String r2 = r9.getEventType()
            java.lang.String r0 = "getEventType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r9.getAweme()
            java.lang.String r0 = "chapter_recommend_bar_close"
            boolean r0 = r3.LIZJ(r1, r0, r2)
            r6 = 0
            if (r0 == 0) goto L27
            return r6
        L27:
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r9.getAweme()
            io.reactivex.disposables.Disposable r0 = com.ss.android.ugc.aweme.feed.chapter.ChapterUtil.LIZ
            r1 = 0
            if (r4 == 0) goto L76
            java.util.List<com.ss.ugc.aweme.ChapterInfo> r0 = r4.chapterList
        L32:
            r2 = 1
            if (r0 == 0) goto L74
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L74
            r0 = 0
        L3c:
            r5 = r0 ^ 1
            if (r4 == 0) goto L4a
            com.ss.ugc.aweme.RecommendChapterInfo r0 = r4.recommendChapterInfo
            if (r0 == 0) goto L4a
            int r0 = r0.chapterRecommendSource
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
        L4a:
            if (r1 == 0) goto L70
            int r0 = r1.intValue()
            if (r0 != r2) goto L70
            r3 = 1
        L53:
            int r1 = r1.intValue()
            r0 = 2
            if (r1 != r0) goto L62
            com.ss.ugc.aweme.RecommendChapterInfo r0 = r4.recommendChapterInfo
            if (r0 == 0) goto L6e
            int r0 = r0.chapterRecommendType
            if (r0 != r2) goto L6e
        L62:
            r0 = 0
        L63:
            if (r5 != 0) goto La0
            if (r3 != 0) goto L69
            if (r0 == 0) goto La0
        L69:
            boolean r0 = com.ss.android.ugc.aweme.feed.chapter.ChapterUtil.LIZJ
            if (r0 == 0) goto L78
            return r6
        L6e:
            r0 = 1
            goto L63
        L70:
            r3 = 0
            if (r1 != 0) goto L53
            goto L62
        L74:
            r0 = 1
            goto L3c
        L76:
            r0 = r1
            goto L32
        L78:
            com.ss.ugc.aweme.CreatorDiagnoseSturct r0 = r4.creatorDiagnose
            if (r0 == 0) goto L85
            int r1 = r0.getDiagnoseType()
            r0 = 9
            if (r1 != r0) goto L85
            return r6
        L85:
            com.ss.ugc.aweme.CreatorDiagnoseSturct r0 = r4.creatorDiagnose
            if (r0 == 0) goto L92
            int r1 = r0.getDiagnoseType()
            r0 = 10
            if (r1 != r0) goto L92
            return r6
        L92:
            java.lang.String r1 = r9.getEventType()
            java.lang.String r0 = "system_message"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9f
            return r6
        L9f:
            return r2
        La0:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.chapter.FeedChapterGenNoticeBarProvider.LJIIJ(com.ss.android.ugc.aweme.feed.model.BottomBarInfo, com.ss.android.ugc.aweme.feed.model.VideoItemParams):boolean");
    }

    public final void LJJIII(final View view, final VideoItemParams videoItemParams) {
        FragmentActivity fragmentActivity;
        Activity activityP = videoItemParams.mFeedContext.getActivityP();
        if (activityP == null) {
            activityP = AppMonitor.INSTANCE.getCurrentActivity();
        }
        if ((activityP instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activityP) != null) {
            DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
            builder.LJIIIZ = true;
            DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(fragmentActivity, 0);
            DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(fragmentActivity, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
            duxInfoPanelSingleBtnActionView.setBtnText("去查看");
            duxInfoPanelSingleBtnActionView.setBtnOnClickListener(new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.feed.chapter.FeedChapterGenNoticeBarProvider$popGuideDialog$1$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, FeedChapterGenNoticeBarProvider$popGuideDialog$1$1$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(FeedChapterGenNoticeBarProvider$popGuideDialog$1$1$1 feedChapterGenNoticeBarProvider$popGuideDialog$1$1$1, View view2) {
                    feedChapterGenNoticeBarProvider$popGuideDialog$1$1$1.getClass();
                    String simpleName = null;
                    if (!NoDoubleClickUtils.isDoubleClick(view2)) {
                        DuxBasicPanel duxBasicPanel = feedChapterGenNoticeBarProvider$popGuideDialog$1$1$1.a.a;
                        if (duxBasicPanel != null) {
                            duxBasicPanel.dismiss();
                        }
                        feedChapterGenNoticeBarProvider$popGuideDialog$1$1$1.a.a = null;
                        VideoItemParams videoItemParams2 = videoItemParams;
                        FeedChapterGenNoticeBarProvider.LJJII(videoItemParams2, new ALambdaS529S0200000_4(view, videoItemParams2, 29));
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(feedChapterGenNoticeBarProvider$popGuideDialog$1$1$1.toString());
                            sb.append(',');
                            if (view2 != null) {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.FeedChapterGenNoticeBarProvider$popGuideDialog$1$1$1", "com_ss_android_ugc_aweme_feed_chapter_FeedChapterGenNoticeBarProvider$popGuideDialog$1$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxInfoPanelView, R.id.tv_title);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxInfoPanelView, R.id.tv_desc);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            final SmartImageView smartImageView = new SmartImageView(fragmentActivity);
            int iLIZJ = DuxUnitExtensionKt.LIZJ(fragmentActivity);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iLIZJ, iLIZJ / 2);
            layoutParams.gravity = 17;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartImageView, layoutParams);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load("https://lf3-cdn-tos.douyinstatic.com/obj/aweme-client-static-resource/chapter_guide_pic.webp");
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f08136e);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.into(smartImageView);
            lightenImageRequestBuilderLoad.autoPlayAnimations(true);
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0WjX
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view2, Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                    smartImageView.startAnimation();
                }
            });
            duxInfoPanelView.E1(smartImageView, null);
            View viewInflate = LayoutInflater.from(fragmentActivity).inflate(R.layout.__res_0x7f0d0800, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            DuxInfoPanelView.D1(duxInfoPanelView, viewInflate);
            builder.content(duxInfoPanelView);
            builder.allowHeaderFloating(true);
            builder.header(new BasicPanelDefaultHeader(fragmentActivity, new ACListenerS40S0100000_2(this, 2059), null, false, false, 28, null));
            DuxBasicPanel duxBasicPanelBuild = builder.build();
            this.a = duxBasicPanelBuild;
            if (duxBasicPanelBuild != null) {
                duxBasicPanelBuild.show(fragmentActivity.getSupportFragmentManager(), "ChapterGuideDialog");
            }
            Disposable disposable = ChapterUtil.LIZ;
            Object value = ChapterUtil.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            ((Keva) value).storeInt("offline_gen_guide", 1);
        }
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
    public final void LJJI(ArrayList<QUIModule> arrayList, QModel qModel, QUIAction qUIAction) {
        C1080210e6i.LJFF(arrayList, qUIAction);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LJII(VideoItemParams videoItemParams, Aweme aweme, int i) {
        C1080210e6i.LIZIZ(videoItemParams, aweme);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LIZLLL(VideoItemParams videoItemParams, View bar, BottomBarInfo bottomBarInfo) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        DuxBasicPanel duxBasicPanel = this.a;
        if (duxBasicPanel != null) {
            duxBasicPanel.dismiss();
        }
        this.a = null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIIJJI(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        String uri;
        UrlModel urlModel;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(bar, R.id.kj8);
        BottomBarIcon bottomBarIcon = barInfo.headIcon;
        if (bottomBarIcon == null || (urlModel = bottomBarIcon.iconUrl) == null || (uri = urlModel.getUri()) == null) {
            uri = "";
        }
        if (TextUtils.isEmpty(uri)) {
            FrescoHelper.bindDrawableResource(simpleDraweeView, R.drawable.__res_0x7f08136f);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        RecommendChapterInfo recommendChapterInfo;
        String aid;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        Aweme aweme = videoItemParams.getAweme();
        Context contextP = videoItemParams.mFeedContext.getContextP();
        if (contextP == null) {
            contextP = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (aweme != null && (recommendChapterInfo = aweme.recommendChapterInfo) != null) {
            if (recommendChapterInfo.chapterRecommendSource == 1 && recommendChapterInfo.generationStatus == 0) {
                DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, contextP, "生成完成后可在这里查看结果", null, null, 0, false, null, false, 252, null);
            } else {
                LJJII(videoItemParams, new ALambdaS529S0200000_4(bar, videoItemParams, 28));
                ChapterUtil.LIZJ = true;
            }
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            String eventType = videoItemParams.getEventType();
            Aweme aweme2 = videoItemParams.getAweme();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            String progress = LJIIZILJ(videoItemParams);
            String type = LJIJJ(videoItemParams);
            c21588019Tv.getClass();
            Intrinsics.checkNotNullParameter(progress, "progress");
            Intrinsics.checkNotNullParameter(type, "type");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (eventType == null) {
                eventType = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
            if (aid == null) {
                aid = "";
            }
            eventMapBuilderNewBuilder.appendParam("group_id", aid);
            eventMapBuilderNewBuilder.appendParam("generate_progress", progress);
            eventMapBuilderNewBuilder.appendParam("chapter_type", type);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_ai_generated_bar_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterAiGeneratedBarClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void onBarShow(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        String aid;
        RecommendChapterInfo recommendChapterInfo;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (recommendChapterInfo = aweme.recommendChapterInfo) != null && recommendChapterInfo.chapterRecommendSource == 2) {
            Disposable disposable = ChapterUtil.LIZ;
            Object value = ChapterUtil.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            if (!((Keva) value).contains("offline_gen_guide")) {
                try {
                    LJJIII(bar, videoItemParams);
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.cha3.fee295", "obars", "java/lang/IllegalStateException", ProfileManager.VERSION);
                }
            }
        }
        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
        String eventType = videoItemParams.getEventType();
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        String progress = LJIIZILJ(videoItemParams);
        String type = LJIJJ(videoItemParams);
        c21588019Tv.getClass();
        Intrinsics.checkNotNullParameter(progress, "progress");
        Intrinsics.checkNotNullParameter(type, "type");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (eventType == null) {
            eventType = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", eventType);
        if (aid == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("generate_progress", progress);
        eventMapBuilderNewBuilder.appendParam("chapter_type", type);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("chapter_ai_generated_bar_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "com.ss.android.ugc.aweme.feed.chapter.ChapterMobUtil", "mobChapterAiGeneratedBarShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }
}
