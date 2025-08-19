package com.ss.android.ugc.aweme.search.vision.share;

import X.C1199790hDa;
import X.C1213780ha9;
import X.C20656015lT;
import X.C20656215lV;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS107S0100000_20;
import Y.AConsumerS287S0200000_42;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.panel.BottomSheetBehavior;
import com.bytedance.dux.panel.BottomSheetDialog;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.panel.DuxBasicPanelFragment;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.widget.DuxRadiusImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.screenshot_panel.config.ScreenshotPanelConfig;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotItemKey;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelContext;
import com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem;
import com.ss.android.ugc.aweme.feed.screenshot_panel.ui.ScreenshotShareInsideItemAdapter;
import com.ss.android.ugc.aweme.feed.screenshot_panel.ui.ScreenshotShareOutsideItemAdapter;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.EcomScreenshotPanelEditor;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotBitmapEditor;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotDebugger;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechMiscHelper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class SharePanelFragmentImpl extends DuxBasicPanelFragment {
    public static final C1199790hDa Companion = new C1199790hDa();
    public View dividerView;
    public String filePath;
    public ViewGroup insideShareContainer;
    public RecyclerView insideShareRv;
    public boolean isQrOpt;
    public DuxRadiusImageView ivScreenshot;
    public String mobExtra;
    public ViewGroup outsideShareContainer;
    public RecyclerView outsideShareRv;

    @JvmStatic
    public static final DialogFragment start(FragmentActivity fragmentActivity, String str, String str2) {
        Companion.getClass();
        return C1199790hDa.LIZ(fragmentActivity, str, str2);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/search/vision/share/SharePanelFragmentImpl";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SharePanelFragmentImpl";
    }

    public final void hideInsideShareView() {
        BasicPanelDefaultHeader basicPanelDefaultHeader;
        BasicPanelHeader panelHeader = getPanelHeader();
        if ((panelHeader instanceof BasicPanelDefaultHeader) && (basicPanelDefaultHeader = (BasicPanelDefaultHeader) panelHeader) != null) {
            basicPanelDefaultHeader.setTitle("分享截图", 16);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById;
        BottomSheetDialog bottomSheetDialog;
        BottomSheetBehavior<FrameLayout> behavior;
        super.onResume();
        Dialog dialog = getDialog();
        if ((dialog instanceof DuxBasePanelDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog) != null && (behavior = bottomSheetDialog.getBehavior()) != null) {
            behavior.f7510m = true;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setMinimumHeight(0);
        }
    }

    private final void dismiss(String str) {
        try {
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0hcz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.dismissAllowingStateLoss();
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.sha.sha166", "dis", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private final void initInsideShare(final ScreenshotPanelContext screenshotPanelContext) {
        IMProxy.get().getContactService().loadRecentContact(new IImContactService.ILoadCallback() { // from class: X.0eAm
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
            }

            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadSuccess(List<IMContact> list) {
                User curUser;
                Intrinsics.checkNotNullParameter(list, "list");
                if (list.isEmpty()) {
                    IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                    if (iAccountUserServiceUserService != null && (curUser = iAccountUserServiceUserService.getCurUser()) != null) {
                        IMUser iMUserFromUser = IMUser.Companion.fromUser(curUser);
                        if (iMUserFromUser == null) {
                            this.hideInsideShareView();
                            return;
                        }
                        list.add(iMUserFromUser);
                    } else {
                        this.hideInsideShareView();
                        return;
                    }
                }
                this.initUserActiveStatus(list, screenshotPanelContext);
                RecyclerView recyclerView = this.insideShareRv;
                if (recyclerView != null) {
                    ScreenshotPanelContext screenshotPanelContext2 = screenshotPanelContext;
                    recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                    recyclerView.setAdapter(new ScreenshotShareInsideItemAdapter(list, screenshotPanelContext2));
                }
            }
        });
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        ScreenshotBitmapEditor.INSTANCE.release();
        EcomScreenshotPanelEditor.LIZIZ();
        C1213780ha9.LJIILJJIL.getClass();
        C1213780ha9.LJIIZILJ = null;
    }

    private final ScreenshotPanelContext initContext(Bundle bundle) {
        String strOptString;
        JSONObject jSONObjectOrNull;
        String strOptString2;
        JSONObject jSONObjectOrNull2;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ScreenshotPanelContext screenshotPanelContext = new ScreenshotPanelContext(fragmentActivityRequireActivity);
        String str = this.filePath;
        if (str == null) {
            str = "";
        }
        screenshotPanelContext.setSsKey(str);
        String str2 = this.filePath;
        if (str2 == null) {
            str2 = "xxx";
        }
        screenshotPanelContext.setOriginImagePath(str2);
        screenshotPanelContext.setEnterForm("xxx");
        String str3 = this.mobExtra;
        if (str3 != null && (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str3)) != null && (strOptString2 = jSONObjectOrNull.optString("client_params")) != null && (jSONObjectOrNull2 = StringExt_androidKt.toJSONObjectOrNull(strOptString2)) != null) {
            strOptString = jSONObjectOrNull2.optString("ecom_share_track_params");
        } else {
            strOptString = null;
        }
        screenshotPanelContext.LJIIIZ = strOptString;
        screenshotPanelContext.setFragment(this);
        return screenshotPanelContext;
    }

    private final void initOutSideShare(ScreenshotPanelContext screenshotPanelContext) {
        List<ScreenshotPanelCenterItem> outsideShareItems;
        if (this.isQrOpt) {
            outsideShareItems = getOutsideShareItemsV2(screenshotPanelContext);
        } else {
            outsideShareItems = getOutsideShareItems(screenshotPanelContext);
        }
        if (outsideShareItems.isEmpty()) {
            View view = this.dividerView;
            if (view != null) {
                view.setVisibility(8);
            }
            RecyclerView recyclerView = this.outsideShareRv;
            if (recyclerView != null) {
                recyclerView.setVisibility(8);
            }
            DuxRadiusImageView duxRadiusImageView = this.ivScreenshot;
            if (duxRadiusImageView != null) {
                duxRadiusImageView.setVisibility(8);
                return;
            }
            return;
        }
        RecyclerView recyclerView2 = this.outsideShareRv;
        if (recyclerView2 == null) {
            return;
        }
        recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext(), 0, false));
        ScreenshotShareOutsideItemAdapter screenshotShareOutsideItemAdapter = new ScreenshotShareOutsideItemAdapter(outsideShareItems);
        recyclerView2.setAdapter(screenshotShareOutsideItemAdapter);
        Iterator<T> it = screenshotShareOutsideItemAdapter.getData().iterator();
        while (it.hasNext()) {
            ((ScreenshotPanelCenterItem) it.next()).onCreate();
        }
    }

    private final void initScreenshotImage(ScreenshotPanelContext screenshotPanelContext) {
        DuxRadiusImageView duxRadiusImageView = this.ivScreenshot;
        if (duxRadiusImageView != null) {
            duxRadiusImageView.setVisibility(0);
        }
        ScreenshotBitmapEditor.INSTANCE.getCroppedBitmap(screenshotPanelContext.getContext(), screenshotPanelContext.getSsKey(), screenshotPanelContext.getOriginImagePath(), new AConsumerS107S0100000_20(this, 50));
        VisualSpeechMiscHelper.updateMarginLayoutParams(this.insideShareContainer, AFLambdaS353S0000000_1.get$arr$(389));
        VisualSpeechMiscHelper.updateMarginLayoutParams(this.outsideShareContainer, AFLambdaS353S0000000_1.get$arr$(390));
        ScreenshotDebugger.INSTANCE.configPreviewScale(getActivity(), this.ivScreenshot);
    }

    private final void initView(View view) {
        this.insideShareContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e0g);
        this.outsideShareContainer = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.e1i);
        this.ivScreenshot = (DuxRadiusImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ng5);
        this.insideShareRv = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wod);
        this.outsideShareRv = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wo1);
        this.dividerView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.divider);
    }

    private final void initOutShareModel(ScreenshotPanelContext screenshotPanelContext) {
        String strOptString;
        JSONObject jSONObjectOrNull;
        String strOptString2;
        JSONObject jSONObjectOrNull2;
        String string;
        SharePackage.Builder builder = new SharePackage.Builder();
        builder.itemType("good");
        builder.getClass();
        String str = "";
        builder.LJ = "";
        builder.LIZJ = "";
        builder.LIZLLL = "";
        SharePackage sharePackage = new SharePackage(builder);
        String str2 = this.mobExtra;
        if (str2 != null) {
            sharePackage.getExtras().putString("photo_search_share_mob_extra", str2);
        }
        sharePackage.getExtras().putString("panel_type", screenshotPanelContext.getPanelType());
        sharePackage.getExtras().putString("scene_type", "screen_shot");
        Bundle extras = sharePackage.getExtras();
        Context context = getContext();
        if (context != null && (string = context.getString(R.string.app_name)) != null) {
            str = string;
        }
        extras.putString("app_name", str);
        Bundle extras2 = sharePackage.getExtras();
        String str3 = this.mobExtra;
        if (str3 != null && (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str3)) != null && (strOptString2 = jSONObjectOrNull.optString("client_params")) != null && (jSONObjectOrNull2 = StringExt_androidKt.toJSONObjectOrNull(strOptString2)) != null) {
            strOptString = jSONObjectOrNull2.optString("ecom_share_track_params");
        } else {
            strOptString = null;
        }
        extras2.putString("ecom_share_track_params", strOptString);
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        screenshotPanelContext.setOutsideQrCodeModel(new C20656015lT(fragmentActivityRequireActivity, sharePackage));
        ScreenshotBitmapEditor.INSTANCE.getCroppedBitmap(screenshotPanelContext.getContext(), screenshotPanelContext.getSsKey(), screenshotPanelContext.getOriginImagePath(), new AConsumerS287S0200000_42(this, screenshotPanelContext, 7));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        String string2;
        String strOptString;
        JSONObject jSONObjectOrNull;
        String strOptString2;
        JSONObject jSONObjectOrNull2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str = "";
        String str2 = null;
        if ((arguments != null && (string = arguments.getString("file_path", "")) != null) || (bundle != null && (string = bundle.getString("file_path", "")) != null)) {
            str = string;
        }
        this.filePath = str;
        Bundle arguments2 = getArguments();
        if ((arguments2 != null && (string2 = arguments2.getString("photo_search_share_mob_extra", null)) != null) || (bundle != null && (string2 = bundle.getString("photo_search_share_mob_extra", null)) != null)) {
            str2 = string2;
        }
        this.mobExtra = str2;
        setUseToneBg(false);
        setBackgroundDimEnable(true);
        setAdaptNavBarColor(true);
        String str3 = this.mobExtra;
        if (str3 == null || (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(str3)) == null || (strOptString2 = jSONObjectOrNull.optString("client_params")) == null || (jSONObjectOrNull2 = StringExt_androidKt.toJSONObjectOrNull(strOptString2)) == null || (strOptString = jSONObjectOrNull2.optString("screen_shot_with_qr")) == null) {
            strOptString = "0";
        }
        this.isQrOpt = Intrinsics.areEqual(strOptString, ProfileManager.VERSION);
        setNavBarColor(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F8F8F8")));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(contextRequireContext, null, null, false, false, 30, null);
        ImageView backView = basicPanelDefaultHeader.getBackView();
        if (backView != null) {
            backView.setVisibility(8);
        }
        basicPanelDefaultHeader.switchToBlackIconStyle();
        basicPanelDefaultHeader.setTitle(ImSharePanelTextConfigExp.LIZIZ("分享截图给朋友", ImSharePanelTextConfigExp.LIZ().LJFF()), 16);
        basicPanelDefaultHeader.setTitleSize(14.0f, 1);
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 3717));
        setPanelHeader(basicPanelDefaultHeader);
    }

    private final List<ScreenshotPanelCenterItem> getOutsideShareItems(ScreenshotPanelContext screenshotPanelContext) {
        C20656215lV c20656215lV;
        List<ScreenshotPanelConfig.ItemConfig> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ScreenshotPanelConfig.ItemConfig[]{new ScreenshotPanelConfig.ItemConfig("微信", ScreenshotItemKey.WECHAT.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("朋友圈", ScreenshotItemKey.WECHAT_MOMENT.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("QQ", ScreenshotItemKey.QQ.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("QQ空间", ScreenshotItemKey.QZONE.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("微博", ScreenshotItemKey.WEIBO.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("今日头条", ScreenshotItemKey.TOUTIAO.getKey(), 0, null)});
        ArrayList arrayList = new ArrayList();
        for (ScreenshotPanelConfig.ItemConfig itemConfig : listListOf) {
            String key = itemConfig.getKey();
            if (Intrinsics.areEqual(key, ScreenshotItemKey.WECHAT.getKey())) {
                c20656215lV = new C20656215lV(screenshotPanelContext, ChannelKey.weixin, R.drawable.__res_0x7f08144e);
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.WECHAT_MOMENT.getKey())) {
                c20656215lV = new C20656215lV(screenshotPanelContext, ChannelKey.weixin_moments, R.drawable.__res_0x7f08144f);
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.QQ.getKey())) {
                c20656215lV = new C20656215lV(screenshotPanelContext, ChannelKey.qq, R.drawable.__res_0x7f08144b);
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.QZONE.getKey())) {
                c20656215lV = new C20656215lV(screenshotPanelContext, ChannelKey.qzone, R.drawable.__res_0x7f08144c);
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.WEIBO.getKey())) {
                c20656215lV = new C20656215lV(screenshotPanelContext, ChannelKey.weibo, R.drawable.__res_0x7f081450);
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.TOUTIAO.getKey())) {
                c20656215lV = new C20656215lV(screenshotPanelContext, ChannelKey.toutiao, R.drawable.__res_0x7f08144d);
            }
            c20656215lV.setConfig(itemConfig);
            arrayList.add(c20656215lV);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((ScreenshotPanelCenterItem) next).enable()) {
                arrayList2.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
    }

    private final List<ScreenshotPanelCenterItem> getOutsideShareItemsV2(ScreenshotPanelContext screenshotPanelContext) {
        C20656215lV c20656215lV;
        List<ScreenshotPanelConfig.ItemConfig> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ScreenshotPanelConfig.ItemConfig[]{new ScreenshotPanelConfig.ItemConfig("微信", ScreenshotItemKey.WECHAT.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("朋友圈", ScreenshotItemKey.WECHAT_MOMENT.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("QQ", ScreenshotItemKey.QQ.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("QQ空间", ScreenshotItemKey.QZONE.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("微博", ScreenshotItemKey.WEIBO.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("今日头条", ScreenshotItemKey.TOUTIAO.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("保存图片", ScreenshotItemKey.SAVE_LOCAL.getKey(), 0, null)});
        ArrayList arrayList = new ArrayList();
        for (ScreenshotPanelConfig.ItemConfig itemConfig : listListOf) {
            String key = itemConfig.getKey();
            if (Intrinsics.areEqual(key, ScreenshotItemKey.WECHAT.getKey())) {
                c20656215lV = new C20656215lV(screenshotPanelContext, ChannelKey.weixin, R.drawable.__res_0x7f08144e);
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.WECHAT_MOMENT.getKey())) {
                c20656215lV = new C20656215lV(screenshotPanelContext, ChannelKey.weixin_moments, R.drawable.__res_0x7f08144f);
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.QQ.getKey())) {
                c20656215lV = new C20656215lV(screenshotPanelContext, ChannelKey.qq, R.drawable.__res_0x7f08144b);
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.QZONE.getKey())) {
                c20656215lV = new C20656215lV(screenshotPanelContext, ChannelKey.qzone, R.drawable.__res_0x7f08144c);
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.WEIBO.getKey())) {
                c20656215lV = new C20656215lV(screenshotPanelContext, ChannelKey.weibo, R.drawable.__res_0x7f081450);
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.TOUTIAO.getKey())) {
                c20656215lV = new C20656215lV(screenshotPanelContext, ChannelKey.toutiao, R.drawable.__res_0x7f08144d);
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.SAVE_LOCAL.getKey())) {
                c20656215lV = new C20656215lV(screenshotPanelContext, ChannelKey.saveLocal, R.drawable.__res_0x7f081999);
            }
            c20656215lV.setConfig(itemConfig);
            arrayList.add(c20656215lV);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((ScreenshotPanelCenterItem) next).enable()) {
                arrayList2.add(next);
            }
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
    }

    public final void initUserActiveStatus(List<? extends IMContact> list, ScreenshotPanelContext screenshotPanelContext) {
        IImUserActiveService userActiveStatusService = IMProxy.get().getUserActiveStatusService();
        if (userActiveStatusService != null) {
            Fragment fragment = screenshotPanelContext.getFragment();
            UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.LONG_PRESS_PULL;
            IUserActiveViewModel userViewModel = userActiveStatusService.getUserViewModel(fragment, userActiveFetchScene);
            if (userViewModel != null) {
                userViewModel.l80(new ArrayList(list), userActiveFetchScene, 0);
            }
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ScreenshotPanelContext screenshotPanelContextInitContext = initContext(bundle);
        initOutShareModel(screenshotPanelContextInitContext);
        initView(view);
        initScreenshotImage(screenshotPanelContextInitContext);
        initInsideShare(screenshotPanelContextInitContext);
        initOutSideShare(screenshotPanelContextInitContext);
        ScreenshotPanelTracker.onScreenshotSharePanelShow$default(ScreenshotPanelTracker.INSTANCE, screenshotPanelContextInitContext.getAweme(), screenshotPanelContextInitContext.getEnterForm(), screenshotPanelContextInitContext.getEnterMethod(), null, 8, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d27d3, viewGroup);
    }
}
