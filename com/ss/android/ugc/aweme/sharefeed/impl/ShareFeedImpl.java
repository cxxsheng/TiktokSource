package com.ss.android.ugc.aweme.sharefeed.impl;

import X.AbstractC1081430e8g;
import X.AbstractC1082920eB5;
import X.C02T2;
import X.C0CZB;
import X.C1069070dok;
import X.C1069100don;
import X.C1069120dop;
import X.C1069130doq;
import X.C1069150dos;
import X.C1081190e8I;
import X.C1081220e8L;
import X.C1081280e8R;
import X.C1081290e8S;
import X.C1081450e8i;
import X.C1081490e8m;
import X.C1082940eB7;
import X.C1084900eEH;
import X.C1084950eEM;
import X.C1084960eEN;
import X.C1084970eEO;
import X.C1084990eEQ;
import X.C1085280eEt;
import X.C1085290eEu;
import X.C1086050eG8;
import X.C1086460eGn;
import X.C1086920eHX;
import X.C1086990eHe;
import X.C1087590eIc;
import X.C1846690y2y;
import X.InterfaceC1094210eTI;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.share.LandscapeShareGradientBG;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.service.IShareFeedService;
import com.ss.android.ugc.aweme.sharefeed.AwemeSharePlatformManager;
import com.ss.android.ugc.aweme.sharefeed.dialog.landscape.LandscapeShareDialogPanel;
import com.ss.android.ugc.aweme.sharefeed.dialog.sharepanelmodel.SharePanelModelSimpleNew;
import com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper;
import com.ss.android.ugc.aweme.sharefeed.quick.presenter.IMModel;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.sharer.model.VisualMode;
import com.ss.android.ugc.aweme.sharer.panelmodel.PanelBuilder$buildPanel$1;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareFeedImpl implements IShareFeedService {
    public static volatile ShareFeedImpl LIZ;

    public static ShareFeedImpl LJJIFFI() {
        if (LIZ == null) {
            synchronized (ShareFeedImpl.class) {
                if (LIZ == null) {
                    LIZ = new ShareFeedImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final void LJIJJLI() {
        ArrayList<String> arrayList = C1084950eEM.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final C1087590eIc LJII() {
        return new C1087590eIc();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final C1081220e8L LJIIIIZZ() {
        return new C1081220e8L(true, "图片分享");
    }

    public static IShareFeedService LJJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IShareFeedService.class, false);
        if (serviceFromMap != null) {
            return (IShareFeedService) serviceFromMap;
        }
        return LJJIFFI();
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final boolean LJIILLIIL(ShareChannelModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return model instanceof IMModel;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final C1081290e8S LIZIZ(C1086920eHX config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return (C1081290e8S) C1081280e8R.LIZ.LIZJ(config);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final ShareChannelModel LIZJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return C02T2.LIZ(key);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final C1069120dop LJFF(C1086920eHX config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return (C1069120dop) C1081190e8I.LIZ.LIZJ(config);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final PanelBuilder$buildPanel$1 LJIILJJIL(C1069070dok panelModel) {
        Intrinsics.checkNotNullParameter(panelModel, "panelModel");
        return C1069130doq.LIZ(panelModel);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final C1069100don LJIIZILJ(C1086920eHX config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return (C1069100don) C1081450e8i.LIZ.LIZJ(config);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final boolean LJIJ(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        List<String> list = C1086050eG8.LIZ;
        return C1086050eG8.LIZIZ.contains(key);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final boolean LJIJJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return C1085280eEt.LIZJ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final SharePanelModel LJJ(C1086920eHX config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return new AbstractC1081430e8g() { // from class: X.0e8H
            public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"channels", "actions"});
            public static final VisualMode LIZJ = VisualMode.night;

            @Override // X.AbstractC1081430e8g
            public final List<String> LJI() {
                return LIZIZ;
            }

            @Override // X.AbstractC1081430e8g
            public final SharePanelModel LIZJ(C1086920eHX config2) {
                List<ShareChannelModel> list;
                Intrinsics.checkNotNullParameter(config2, "config");
                SharePanelModel sharePanelModel = new SharePanelModel() { // from class: X.0dqE
                    {
                        new QPresenter() { // from class: X.0dqD
                            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
                            public final void onBind(QModel qModel) {
                                ViewGroup.LayoutParams layoutParams;
                                ViewGroup.LayoutParams layoutParams2;
                                ViewGroup.LayoutParams layoutParams3;
                                ViewGroup.LayoutParams layoutParams4;
                                ViewGroup.LayoutParams layoutParams5;
                                ViewGroup.LayoutParams layoutParams6;
                                ViewGroup.LayoutParams layoutParams7;
                                if (qModel != null && (qModel instanceof SharePanelModel)) {
                                    SharePanelModel sharePanelModel2 = (SharePanelModel) qModel;
                                    View view = sharePanelModel2.g;
                                    if (!(view instanceof ViewGroup)) {
                                        view = null;
                                    }
                                    Dialog dialog = sharePanelModel2.e;
                                    if (view != null && dialog != null) {
                                        C1086920eHX c1086920eHXLJIIJ = sharePanelModel2.LJIIJ();
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x2i);
                                        LandscapeShareGradientBG landscapeShareGradientBG = (LandscapeShareGradientBG) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n8__res_0x7f0a5f01);
                                        if (landscapeShareGradientBG != null && (layoutParams7 = landscapeShareGradientBG.getLayoutParams()) != null) {
                                            layoutParams7.width = C1621630sBy.LIZJ(391.0f);
                                        }
                                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x4__res_0x7f0a9d66);
                                        if (c1086920eHXLJIIJ.LJFF.getExtras().getInt("episode_stage_type", 0) == 3 && c1086920eHXLJIIJ.LJFF.getExtras().getBoolean("enable_landscape_player_opt", false)) {
                                            int screenHeight = UIUtils.getScreenHeight(getQContext().context());
                                            int screenWidth = UIUtils.getScreenWidth(getQContext().context());
                                            if (Math.max(screenHeight, screenWidth) * 9 > Math.min(screenHeight, screenWidth) * 16) {
                                                if (landscapeShareGradientBG != null) {
                                                    landscapeShareGradientBG.setStyle(1);
                                                }
                                                if (landscapeShareGradientBG != null && (layoutParams6 = landscapeShareGradientBG.getLayoutParams()) != null) {
                                                    layoutParams6.width = C1621630sBy.LIZJ(600.0f);
                                                }
                                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
                                                    layoutParams5.width = C1621630sBy.LIZJ(600.0f);
                                                }
                                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                                                    layoutParams4.width = C1621630sBy.LIZJ(406.0f);
                                                    return;
                                                }
                                                return;
                                            }
                                            if (landscapeShareGradientBG != null) {
                                                landscapeShareGradientBG.setStyle(2);
                                            }
                                            if (landscapeShareGradientBG != null && (layoutParams3 = landscapeShareGradientBG.getLayoutParams()) != null) {
                                                layoutParams3.width = C1621630sBy.LIZJ(480.0f);
                                            }
                                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
                                                layoutParams2.width = C1621630sBy.LIZJ(480.0f);
                                            }
                                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null || (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) == null) {
                                                return;
                                            }
                                            layoutParams.width = C1621630sBy.LIZJ(322.0f);
                                        }
                                    }
                                }
                            }
                        };
                    }
                };
                C1069120dop c1069120dop = new C1069120dop(R.layout.__res_0x7f0d33ec, 1);
                C1066920dlH c1066920dlH = new C1066920dlH();
                C1066920dlH c1066920dlH2 = new C1066920dlH();
                QModel socialView = ShareServiceImpl.LIZIZ().getSocialView(true, false);
                Intrinsics.checkNotNull(socialView, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel");
                SharePanelModel model = (SharePanelModel) socialView;
                c1069120dop.LJIILIIL(c1066920dlH);
                c1069120dop.LJIIL(c1066920dlH2);
                Intrinsics.checkNotNullParameter(model, "model");
                c1069120dop.LJII(R.id.x45, model);
                List<ShareChannelModel> arrayList = config2.LJIIZILJ.get("channels");
                if (arrayList == null) {
                    arrayList = new ArrayList<>();
                }
                VisualMode visualMode = LIZJ;
                ChannelUiKey channelUiKey = ChannelUiKey.LANDSCAPE_UI_TYPE;
                LJIIIIZZ(arrayList, c1066920dlH, visualMode, channelUiKey.getKey());
                List<ShareChannelModel> arrayList2 = config2.LJIIZILJ.get("actions");
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList<>();
                }
                LJIIIIZZ(arrayList2, c1066920dlH2, visualMode, channelUiKey.getKey());
                List<ShareChannelModel> list2 = config2.LJIIZILJ.get("channels");
                if (list2 != null && (list = config2.LJIIZILJ.get("actions")) != null) {
                    AwemeShareMobHelper.LIZ("share_3row_panel", list2, true, list, config2.LJIILIIL);
                }
                sharePanelModel.LJII(-1, c1069120dop);
                return sharePanelModel;
            }

            @Override // X.AbstractC1081430e8g
            public final Dialog LIZLLL(Activity activity, Fragment fragment, int i, SharePanelModel model) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                Intrinsics.checkNotNullParameter(model, "model");
                LandscapeShareDialogPanel landscapeShareDialogPanel = new LandscapeShareDialogPanel(activity, fragment, i);
                landscapeShareDialogPanel.init(model);
                return landscapeShareDialogPanel;
            }
        }.LIZJ(config);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final C1069150dos LIZLLL(C1086920eHX config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return (C1069150dos) new C1081490e8m().LIZJ(config);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final C1069150dos LJI(C1086920eHX config) {
        Intrinsics.checkNotNullParameter(config, "config");
        return (C1069150dos) new SharePanelModelSimpleNew().LIZJ(config);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final int LJIIJJI(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        switch (key.hashCode()) {
            case -2096292509:
                if (!key.equals("sd_space_not_enough")) {
                    return -1;
                }
                return R.string.__res_0x7f1177cf;
            case -1868996629:
                if (!key.equals("image_composing")) {
                    return -1;
                }
                return R.string.__res_0x7f114da1;
            case -1211129254:
                if (!key.equals("downloading")) {
                    return -1;
                }
                return R.string.__res_0x7f11263f;
            case -1052216336:
                if (!key.equals("save_to_photo")) {
                    return -1;
                }
                return R.string.__res_0x7f117775;
            case -876230342:
                if (!key.equals("share_add_wechat_friends")) {
                    return -1;
                }
                return R.string.__res_0x7f117ff8;
            case 156934100:
                if (!key.equals("download_failed")) {
                    return -1;
                }
                return R.string.__res_0x7f112620;
            case 1089289914:
                if (!key.equals("sd_not_writable")) {
                    return -1;
                }
                return R.string.__res_0x7f1177ce;
            default:
                return -1;
        }
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final void LJIIIZ(C1084990eEQ awemeShareMobModel, Context context) {
        Intrinsics.checkNotNullParameter(awemeShareMobModel, "awemeShareMobModel");
        Intrinsics.checkNotNullParameter(context, "context");
        AwemeShareMobHelper.LIZJ(awemeShareMobModel, context);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final boolean LJIIL(Aweme aweme, C1084960eEN channelKey) {
        List<String> actionAbility;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        C1086460eGn c1086460eGn = C1086460eGn.LIZ;
        if (aweme != null && (actionAbility = aweme.getActionAbility()) != null && actionAbility.size() != 0) {
            return actionAbility.contains(channelKey.a);
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final LandscapeShareDialogPanel LJIILL(Activity activity, int i, SharePanelModel model) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(model, "model");
        return (LandscapeShareDialogPanel) C1081190e8I.LIZ.LIZLLL(activity, null, i, model);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final void LJ(int i, String panelName, List channelList, List actionList) {
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(actionList, "actionList");
        ArrayList arrayList = new ArrayList();
        Iterator it = channelList.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1094210eTI) it.next()).key());
        }
        Iterator it2 = actionList.iterator();
        while (it2.hasNext()) {
            arrayList.add(((SheetAction) it2.next()).key());
        }
        CrashlyticsWrapper.log("reportChannels", "reportChannels " + arrayList + " schemeType " + i + ' ');
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("channel_keys", arrayList.toString());
        eventMapBuilderNewBuilder.appendParam("schema_type", i);
        eventMapBuilderNewBuilder.appendParam("is_land", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_channel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper", "com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper", "reportOtherChannels", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;I)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0043 A[PHI: r7
      0x0043: PHI (r7v9 java.lang.String) = (r7v0 java.lang.String), (r7v10 java.lang.String) binds: [B:15:0x0041, B:13:0x003e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0051 A[PHI: r7
      0x0051: PHI (r7v1 java.lang.String) = (r7v0 java.lang.String), (r7v9 java.lang.String), (r7v9 java.lang.String) binds: [B:15:0x0041, B:17:0x0047, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0054 A[PHI: r5 r7
      0x0054: PHI (r5v7 java.lang.String) = (r5v0 java.lang.String), (r5v8 java.lang.String) binds: [B:21:0x0052, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0054: PHI (r7v8 java.lang.String) = (r7v1 java.lang.String), (r7v9 java.lang.String) binds: [B:21:0x0052, B:19:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0062 A[PHI: r5 r7
      0x0062: PHI (r5v1 java.lang.String) = (r5v0 java.lang.String), (r5v7 java.lang.String), (r5v7 java.lang.String) binds: [B:21:0x0052, B:23:0x0058, B:25:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0062: PHI (r7v2 java.lang.String) = (r7v1 java.lang.String), (r7v8 java.lang.String), (r7v8 java.lang.String) binds: [B:21:0x0052, B:23:0x0058, B:25:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0065 A[PHI: r5 r7 r8
      0x0065: PHI (r5v6 java.lang.String) = (r5v1 java.lang.String), (r5v7 java.lang.String) binds: [B:27:0x0063, B:25:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r7v7 java.lang.String) = (r7v2 java.lang.String), (r7v8 java.lang.String) binds: [B:27:0x0063, B:25:0x0060] A[DONT_GENERATE, DONT_INLINE]
      0x0065: PHI (r8v5 java.lang.String) = (r8v0 java.lang.String), (r8v6 java.lang.String) binds: [B:27:0x0063, B:25:0x0060] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0085 A[PHI: r5 r7 r8
      0x0085: PHI (r5v2 java.lang.String) = (r5v1 java.lang.String), (r5v6 java.lang.String) binds: [B:27:0x0063, B:29:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r7v3 java.lang.String) = (r7v2 java.lang.String), (r7v7 java.lang.String) binds: [B:27:0x0063, B:29:0x0069] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r8v1 java.lang.String) = (r8v0 java.lang.String), (r8v5 java.lang.String) binds: [B:27:0x0063, B:29:0x0069] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0088 A[PHI: r5 r7 r8 r9
      0x0088: PHI (r5v3 java.lang.String) = (r5v2 java.lang.String), (r5v5 java.lang.String) binds: [B:39:0x0085, B:32:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0088: PHI (r7v4 java.lang.String) = (r7v3 java.lang.String), (r7v6 java.lang.String) binds: [B:39:0x0085, B:32:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0088: PHI (r8v2 java.lang.String) = (r8v1 java.lang.String), (r8v4 java.lang.String) binds: [B:39:0x0085, B:32:0x0070] A[DONT_GENERATE, DONT_INLINE]
      0x0088: PHI (r9v1 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:39:0x0085, B:32:0x0070] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJ(java.lang.String r12, java.lang.String r13, com.ss.android.ugc.aweme.sharer.ui.SharePackage r14, boolean r15) {
        /*
            r11 = this;
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            java.lang.String r0 = "itemName"
            r6 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r9 = ""
            r4 = 0
            if (r14 == 0) goto L9c
            android.os.Bundle r1 = r14.getExtras()
            if (r1 == 0) goto L9c
            com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey r0 = com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey.enterFrom
            java.lang.String r0 = r0.getValue()
            java.lang.String r3 = r1.getString(r0, r9)
        L20:
            com.ss.android.ugc.aweme.share.service.IShareUtilService r0 = com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl.LJJJLIIL()
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.extractAwemeFromSharePackage(r14)
            java.lang.String r0 = "show"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r0)
            if (r0 == 0) goto L8a
            if (r14 == 0) goto L40
            android.os.Bundle r1 = r14.getExtras()
            if (r1 == 0) goto L40
            java.lang.String r0 = "schema_type"
            java.lang.String r7 = r1.getString(r0)
            if (r7 != 0) goto L43
        L40:
            r7 = r9
            if (r14 == 0) goto L51
        L43:
            android.os.Bundle r1 = r14.getExtras()
            if (r1 == 0) goto L51
            java.lang.String r0 = "panel_name"
            java.lang.String r5 = r1.getString(r0)
            if (r5 != 0) goto L54
        L51:
            r5 = r9
            if (r14 == 0) goto L62
        L54:
            android.os.Bundle r1 = r14.getExtras()
            if (r1 == 0) goto L62
            java.lang.String r0 = "enter_from"
            java.lang.String r8 = r1.getString(r0)
            if (r8 != 0) goto L65
        L62:
            r8 = r9
            if (r14 == 0) goto L85
        L65:
            java.lang.String r0 = r14.getIdentifier()
            if (r0 == 0) goto L85
            r9 = r0
        L6c:
            android.os.Bundle r1 = r14.getExtras()
            if (r1 == 0) goto L88
            java.lang.String r0 = "is_land"
            boolean r10 = r1.getBoolean(r0)
        L78:
            com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper.LJFF(r5, r6, r7, r8, r9, r10)
            if (r14 == 0) goto L81
            java.util.Map r4 = com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt.LIZLLL(r14)
        L81:
            com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper.LJ(r2, r3, r6, r4, r15)
        L84:
            return
        L85:
            if (r14 == 0) goto L88
            goto L6c
        L88:
            r10 = 0
            goto L78
        L8a:
            java.lang.String r0 = "click"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r0)
            if (r0 == 0) goto L84
            if (r14 == 0) goto L98
            java.util.Map r4 = com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt.LIZLLL(r14)
        L98:
            com.ss.android.ugc.aweme.sharefeed.mob.AwemeShareMobHelper.LIZLLL(r2, r3, r6, r4, r15)
            return
        L9c:
            r3 = r4
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl.LJIIJ(java.lang.String, java.lang.String, com.ss.android.ugc.aweme.sharer.ui.SharePackage, boolean):void");
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final ShareChannelModel LIZ(AwemeSharePackage sharePackage, C1085290eEu model, C1082940eB7 commonModel, String channelKey, C0CZB channelDesc) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(channelDesc, "channelDesc");
        return C1084970eEO.LIZ(sharePackage, model, commonModel, channelKey, channelDesc);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final void LJIILIIL(Context context, Aweme aweme, String enterFrom, List<? extends IMContact> list, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (aweme != null && aweme.getShareUniqueId() != null && list != null && IMExtensionsKt.isNonNullOrEmpty(aweme.getShareUniqueId())) {
            String shareUniqueId = aweme.getShareUniqueId();
            if (shareUniqueId == null) {
                shareUniqueId = "";
            }
            C1084900eEH.f = new Pair<>(shareUniqueId, list);
        }
        C1084900eEH.LIZ(aweme, enterFrom, str, list);
        final Context contextLJIIIIZZ = C1846690y2y.LIZIZ.LJIIIIZZ(context);
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0eEK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                if (C1084900eEH.b == null) {
                    C1084900eEH.b = new LinkedHashMap();
                }
                Map<Context, CopyOnWriteArrayList<C1084920eEJ>> map = C1084900eEH.b;
                if (map != null) {
                    map.clear();
                }
                CopyOnWriteArrayList<C1084920eEJ> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                Map<Context, CopyOnWriteArrayList<C1084920eEJ>> map2 = C1084900eEH.b;
                if (map2 != null) {
                    map2.put(contextLJIIIIZZ, copyOnWriteArrayList);
                }
                int i = 0;
                do {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextLJIIIIZZ), IMProxy.get().getShareService().LJJJJJ(), null, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    ViewGroup.LayoutParams layoutParamsLJLLJ = IMProxy.get().getShareService().LJLLJ(contextLJIIIIZZ);
                    if (layoutParamsLJLLJ == null) {
                        Context context2 = contextLJIIIIZZ;
                        layoutParamsLJLLJ = new ViewGroup.LayoutParams((int) UIUtils.dip2Px(context2, 68.0f), (int) UIUtils.dip2Px(context2, 95.0f));
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParamsLJLLJ);
                    C1084920eEJ c1084920eEJ = new C1084920eEJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                    c1084920eEJ.LIZIZ = false;
                    copyOnWriteArrayList.add(c1084920eEJ);
                    i++;
                } while (i < 5);
            }
        });
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0eEL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                Context context2 = contextLJIIIIZZ;
                int iDip2Px = (int) UIUtils.dip2Px(context2, 68.0f);
                int iDip2Px2 = (int) UIUtils.dip2Px(context2, 95.0f);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context2), C1088140eJV.LIZIZ.LJIIJ(), null, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(iDip2Px, iDip2Px2));
                C1084920eEJ c1084920eEJ = new C1084920eEJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                c1084920eEJ.LIZIZ = false;
                C1084900eEH.d = c1084920eEJ;
                int iDip2Px3 = (int) UIUtils.dip2Px(contextLJIIIIZZ, 68.0f);
                int iDip2Px4 = (int) UIUtils.dip2Px(contextLJIIIIZZ, 81.0f);
                if (C1084900eEH.c == null) {
                    C1084900eEH.c = new LinkedHashMap();
                }
                Map<Context, CopyOnWriteArrayList<C1084920eEJ>> map = C1084900eEH.c;
                if (map != null) {
                    map.clear();
                }
                CopyOnWriteArrayList<C1084920eEJ> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
                Map<Context, CopyOnWriteArrayList<C1084920eEJ>> map2 = C1084900eEH.c;
                if (map2 != null) {
                    map2.put(contextLJIIIIZZ, copyOnWriteArrayList);
                }
                int i = 0;
                do {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(contextLJIIIIZZ), C1088140eJV.LIZIZ.LJI(), null, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, "inflate(...)");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new ViewGroup.LayoutParams(iDip2Px3, iDip2Px4));
                    C1084920eEJ c1084920eEJ2 = new C1084920eEJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                    c1084920eEJ2.LIZIZ = false;
                    copyOnWriteArrayList.add(c1084920eEJ2);
                    i++;
                } while (i < 4);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final Dialog LJIJI(Activity activity, Fragment fragment, Aweme aweme, C1086990eHe platformCallback, AwemeSharePackage sharePackage, Bundle extras) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(platformCallback, "platformCallback");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return AwemeSharePlatformManager.LIZJ(activity, fragment, aweme, platformCallback, sharePackage, extras);
    }

    @Override // com.ss.android.ugc.aweme.share.service.IShareFeedService
    public final C1086920eHX LJIL(Activity activity, Fragment fragment, Aweme aweme, C1086990eHe platformCallback, AwemeSharePackage sharePackage, Bundle extras, AbstractC1082920eB5 abstractC1082920eB5) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(platformCallback, "platformCallback");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(extras, "extras");
        return AwemeSharePlatformManager.LIZ(activity, fragment, aweme, platformCallback, sharePackage, extras, abstractC1082920eB5, "socialpanel");
    }
}
