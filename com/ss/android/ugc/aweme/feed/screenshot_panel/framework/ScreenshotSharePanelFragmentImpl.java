package com.ss.android.ugc.aweme.feed.screenshot_panel.framework;

import X.C1214000haV;
import X.C1319404zF;
import X.C1HOB;
import X.C781560UeV;
import X.C782960Ugl;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS107S0100000_20;
import Y.AConsumerS129S0100000_42;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.screenshot_panel.config.ScreenshotPanelConfig;
import com.ss.android.ugc.aweme.feed.screenshot_panel.framework.ScreenshotPanelContext;
import com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem;
import com.ss.android.ugc.aweme.feed.screenshot_panel.item.biz.SSPOutsideShareItem;
import com.ss.android.ugc.aweme.feed.screenshot_panel.ui.ScreenshotShareInsideItemAdapter;
import com.ss.android.ugc.aweme.feed.screenshot_panel.ui.ScreenshotShareOutsideItemAdapter;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotBitmapEditor;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotDebugger;
import com.ss.android.ugc.aweme.feed.screenshot_panel.utils.ScreenshotPanelTracker;
import com.ss.android.ugc.aweme.feed.visual_speech.utils.VisualSpeechMiscHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelTextConfigExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.share.IUgScreenshotShareService;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.ShareService;
import com.ss.android.ugc.aweme.share.sreenshot.UgScreenshotShareServiceImpl;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class ScreenshotSharePanelFragmentImpl extends DuxBasicPanelFragment {
    public static final C1214000haV Companion = new C1214000haV();
    public View dividerView;
    public ViewGroup insideShareContainer;
    public RecyclerView insideShareRv;
    public DuxRadiusImageView ivScreenshot;
    public boolean onlyShareInside;
    public C1HOB outerEventListener;
    public ViewGroup outsideShareContainer;
    public RecyclerView outsideShareRv;
    public String screenshotKey;

    @JvmStatic
    public static final DialogFragment start$common_feed_release(FragmentActivity fragmentActivity, String str, boolean z) {
        Companion.getClass();
        return C1214000haV.LIZ(fragmentActivity, str, z);
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/screenshot_panel/framework/ScreenshotSharePanelFragmentImpl";
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ScreenshotSharePanelFragmentImpl";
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
        C1HOB c1hob = this.outerEventListener;
        if (c1hob != null) {
            getDialog();
            c1hob.onShow();
        }
        Dialog dialog = getDialog();
        if ((dialog instanceof DuxBasePanelDialog) && (bottomSheetDialog = (BottomSheetDialog) dialog) != null && (behavior = bottomSheetDialog.getBehavior()) != null) {
            behavior.f7510m = true;
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setMinimumHeight(0);
        }
    }

    private final void initInsideShare(final ScreenshotPanelContext screenshotPanelContext) {
        IMProxy.get().getContactService().loadRecentContact(new IImContactService.ILoadCallback() { // from class: X.0eAe
            @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
            public final void onLoadError(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hide view because load error: ");
                sb.append(t2.getMessage());
                CrashlyticsWrapper.log("SSSharePanelImpl", StringBuilderCache.release(sb));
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
                            this.LIZ.hideInsideShareView();
                            return;
                        }
                        list.add(iMUserFromUser);
                    } else {
                        this.LIZ.hideInsideShareView();
                        return;
                    }
                }
                this.LIZ.initUserActiveStatus(list, screenshotPanelContext);
                RecyclerView recyclerView = this.LIZ.insideShareRv;
                if (recyclerView != null) {
                    ScreenshotPanelContext screenshotPanelContext2 = screenshotPanelContext;
                    recyclerView.setItemAnimator(IMProxy.get().getShareService().LJZ(true));
                    recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                    recyclerView.setAdapter(new ScreenshotShareInsideItemAdapter(list, screenshotPanelContext2));
                }
            }
        });
    }

    private final void observeLiveDate(ScreenshotPanelContext screenshotPanelContext) {
        MutableLiveData<String> mutableLiveData;
        C782960Ugl c782960UglLIZ = screenshotPanelContext.LIZ();
        if (c782960UglLIZ != null && (mutableLiveData = c782960UglLIZ.a) != null) {
            mutableLiveData.observe(this, new C1319404zF(new ALambdaS935S0100000_51(this, CameraPositionSearchWaitTime.DEFAULT)));
        }
    }

    public final void dismiss(String str) {
        try {
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0hcy
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.dismissAllowingStateLoss();
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.scr7.fra1.scr44", "dis", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        C1HOB c1hob = this.outerEventListener;
        if (c1hob != null) {
            getDialog();
            c1hob.onDismiss();
        }
        this.outerEventListener = null;
    }

    private final ScreenshotPanelContext initContext(Bundle bundle) {
        String string = this.screenshotKey;
        String str = "";
        if (string == null && (bundle == null || (string = bundle.getString("ss_key")) == null)) {
            string = "";
        }
        Aweme awemeLIZ = C781560UeV.LIZ(string);
        String strLIZJ = C781560UeV.LIZJ(string);
        if (strLIZJ == null) {
            strLIZJ = "";
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        ScreenshotPanelContext screenshotPanelContext = new ScreenshotPanelContext(fragmentActivityRequireActivity);
        screenshotPanelContext.setSsKey(string);
        screenshotPanelContext.setOriginImagePath(strLIZJ);
        String strLIZIZ = C781560UeV.LIZIZ(string);
        if (strLIZIZ != null) {
            str = strLIZIZ;
        }
        screenshotPanelContext.setEnterForm(str);
        screenshotPanelContext.LJII = awemeLIZ;
        screenshotPanelContext.setFragment(this);
        return screenshotPanelContext;
    }

    private final void initOutSideShare(ScreenshotPanelContext screenshotPanelContext) {
        List<ScreenshotPanelCenterItem> outsideShareItems = getOutsideShareItems(screenshotPanelContext);
        if (!this.onlyShareInside && !outsideShareItems.isEmpty()) {
            RecyclerView recyclerView = this.outsideShareRv;
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                ScreenshotShareOutsideItemAdapter screenshotShareOutsideItemAdapter = new ScreenshotShareOutsideItemAdapter(outsideShareItems);
                recyclerView.setAdapter(screenshotShareOutsideItemAdapter);
                Iterator<T> it = screenshotShareOutsideItemAdapter.getData().iterator();
                while (it.hasNext()) {
                    ((ScreenshotPanelCenterItem) it.next()).onCreate();
                }
                return;
            }
            return;
        }
        View view = this.dividerView;
        if (view != null) {
            view.setVisibility(8);
        }
        RecyclerView recyclerView2 = this.outsideShareRv;
        if (recyclerView2 != null) {
            recyclerView2.setVisibility(8);
        }
        DuxRadiusImageView duxRadiusImageView = this.ivScreenshot;
        if (duxRadiusImageView != null) {
            duxRadiusImageView.setVisibility(8);
        }
    }

    private final void initScreenshotImage(ScreenshotPanelContext screenshotPanelContext) {
        DuxRadiusImageView duxRadiusImageView = this.ivScreenshot;
        if (duxRadiusImageView != null) {
            duxRadiusImageView.setVisibility(0);
        }
        ScreenshotBitmapEditor.INSTANCE.getCroppedBitmap(screenshotPanelContext.getContext(), screenshotPanelContext.getSsKey(), screenshotPanelContext.getOriginImagePath(), new AConsumerS107S0100000_20(this, 26));
        VisualSpeechMiscHelper.updateMarginLayoutParams(this.insideShareContainer, AFLambdaS353S0000000_1.get$arr$(276));
        VisualSpeechMiscHelper.updateMarginLayoutParams(this.outsideShareContainer, AFLambdaS353S0000000_1.get$arr$(277));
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
        IUgScreenshotShareService iUgScreenshotShareServiceLIZJ;
        Reference reference;
        Aweme aweme = screenshotPanelContext.getAweme();
        String key = screenshotPanelContext.getSsKey();
        Intrinsics.checkNotNullParameter(key, "key");
        Fragment fragment = null;
        if (Intrinsics.areEqual(C781560UeV.LIZ.getFirst(), key)) {
            Object obj = C781560UeV.LIZ.getSecond().get("outer_fragment");
            if ((obj instanceof WeakReference) && (reference = (Reference) obj) != null) {
                fragment = (Fragment) reference.get();
            }
        }
        if (aweme != null && fragment != null) {
            ShareService shareService = ShareProxyService.shareService();
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
            SharePackage aweme2 = shareService.parseAweme(fragmentActivityRequireActivity, aweme, 0, screenshotPanelContext.getEnterForm(), screenshotPanelContext.getEnterMethod());
            aweme2.getExtras().putString("enter_from", screenshotPanelContext.getEnterForm());
            aweme2.getExtras().putString("enter_method", screenshotPanelContext.getEnterMethod());
            aweme2.getExtras().putString("panel_type", screenshotPanelContext.getPanelType());
            aweme2.getExtras().putString("scene_type", "screen_shot");
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IUgScreenshotShareService.class, false);
            if (serviceFromMap != null) {
                iUgScreenshotShareServiceLIZJ = (IUgScreenshotShareService) serviceFromMap;
            } else {
                iUgScreenshotShareServiceLIZJ = UgScreenshotShareServiceImpl.LIZJ();
            }
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            screenshotPanelContext.setOutsideQrCodeModel(iUgScreenshotShareServiceLIZJ.LIZ(fragmentActivityRequireActivity2, fragment, aweme2));
            ScreenshotBitmapEditor.INSTANCE.getCroppedBitmap(screenshotPanelContext.getContext(), screenshotPanelContext.getSsKey(), screenshotPanelContext.getOriginImagePath(), new AConsumerS129S0100000_42(screenshotPanelContext, 49));
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated, something is null, ");
        sb.append(aweme);
        ALog.e("SSSharePanelImpl", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        Object obj;
        String string2;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string2 = arguments.getString("ss_key", "")) != null) {
            str = string2;
        } else if (bundle != null && (string = bundle.getString("ss_key", "")) != null) {
            str = string;
        }
        this.screenshotKey = str;
        Object obj2 = Boolean.FALSE;
        if (Intrinsics.areEqual(C781560UeV.LIZ.getFirst(), str) && (obj = C781560UeV.LIZ.getSecond().get("video_scene")) != null) {
            obj2 = obj;
        }
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        setUseToneBg(false);
        setBackgroundDimEnable(!zBooleanValue);
        setAdaptNavBarColor(true);
        setNavBarColor(Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#F8F8F8")));
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(contextRequireContext, null, null, false, false, 30, null);
        basicPanelDefaultHeader.getBackView().setVisibility(8);
        basicPanelDefaultHeader.switchToBlackIconStyle();
        basicPanelDefaultHeader.setTitle(ImSharePanelTextConfigExp.LIZIZ("分享截图给朋友", ImSharePanelTextConfigExp.LIZ().LJFF()), 16);
        basicPanelDefaultHeader.setTitleSize(14.0f, 1);
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2(this, 2126));
        setPanelHeader(basicPanelDefaultHeader);
    }

    private final List<ScreenshotPanelCenterItem> getOutsideShareItems(final ScreenshotPanelContext screenshotPanelContext) {
        SSPOutsideShareItem sSPOutsideShareItem;
        List<ScreenshotPanelConfig.ItemConfig> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new ScreenshotPanelConfig.ItemConfig[]{new ScreenshotPanelConfig.ItemConfig("微信", ScreenshotItemKey.WECHAT.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("朋友圈", ScreenshotItemKey.WECHAT_MOMENT.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("QQ", ScreenshotItemKey.QQ.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("QQ空间", ScreenshotItemKey.QZONE.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("微博", ScreenshotItemKey.WEIBO.getKey(), 0, null), new ScreenshotPanelConfig.ItemConfig("今日头条", ScreenshotItemKey.TOUTIAO.getKey(), 0, null)});
        ArrayList arrayList = new ArrayList();
        for (ScreenshotPanelConfig.ItemConfig itemConfig : listListOf) {
            String key = itemConfig.getKey();
            if (Intrinsics.areEqual(key, ScreenshotItemKey.WECHAT.getKey())) {
                sSPOutsideShareItem = new SSPOutsideShareItem(screenshotPanelContext) { // from class: X.15la
                    public final ChannelKey LJIIIIZZ;
                    public final int LJIIIZ;

                    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.biz.SSPOutsideShareItem
                    public final InterfaceC1081140e8D getChannelKey() {
                        return this.LJIIIIZZ;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem
                    public final Integer getIconRes() {
                        return Integer.valueOf(this.LJIIIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(screenshotPanelContext);
                        Intrinsics.checkNotNullParameter(screenshotPanelContext, "sContext");
                        this.LJIIIIZZ = ChannelKey.weixin;
                        this.LJIIIZ = R.drawable.__res_0x7f08144e;
                    }
                };
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.WECHAT_MOMENT.getKey())) {
                sSPOutsideShareItem = new SSPOutsideShareItem(screenshotPanelContext) { // from class: X.15lZ
                    public final ChannelKey LJIIIIZZ;
                    public final int LJIIIZ;

                    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.biz.SSPOutsideShareItem
                    public final InterfaceC1081140e8D getChannelKey() {
                        return this.LJIIIIZZ;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem
                    public final Integer getIconRes() {
                        return Integer.valueOf(this.LJIIIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(screenshotPanelContext);
                        Intrinsics.checkNotNullParameter(screenshotPanelContext, "sContext");
                        this.LJIIIIZZ = ChannelKey.weixin_moments;
                        this.LJIIIZ = R.drawable.__res_0x7f08144f;
                    }
                };
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.QQ.getKey())) {
                sSPOutsideShareItem = new SSPOutsideShareItem(screenshotPanelContext) { // from class: X.15lX
                    public final ChannelKey LJIIIIZZ;
                    public final int LJIIIZ;

                    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.biz.SSPOutsideShareItem
                    public final InterfaceC1081140e8D getChannelKey() {
                        return this.LJIIIIZZ;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem
                    public final Integer getIconRes() {
                        return Integer.valueOf(this.LJIIIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(screenshotPanelContext);
                        Intrinsics.checkNotNullParameter(screenshotPanelContext, "sContext");
                        this.LJIIIIZZ = ChannelKey.qq;
                        this.LJIIIZ = R.drawable.__res_0x7f08144b;
                    }
                };
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.QZONE.getKey())) {
                sSPOutsideShareItem = new SSPOutsideShareItem(screenshotPanelContext) { // from class: X.15lY
                    public final ChannelKey LJIIIIZZ;
                    public final int LJIIIZ;

                    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.biz.SSPOutsideShareItem
                    public final InterfaceC1081140e8D getChannelKey() {
                        return this.LJIIIIZZ;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem
                    public final Integer getIconRes() {
                        return Integer.valueOf(this.LJIIIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(screenshotPanelContext);
                        Intrinsics.checkNotNullParameter(screenshotPanelContext, "sContext");
                        this.LJIIIIZZ = ChannelKey.qzone;
                        this.LJIIIZ = R.drawable.__res_0x7f08144c;
                    }
                };
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.WEIBO.getKey())) {
                sSPOutsideShareItem = new SSPOutsideShareItem(screenshotPanelContext) { // from class: X.15lb
                    public final ChannelKey LJIIIIZZ;
                    public final int LJIIIZ;

                    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.biz.SSPOutsideShareItem
                    public final InterfaceC1081140e8D getChannelKey() {
                        return this.LJIIIIZZ;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem
                    public final Integer getIconRes() {
                        return Integer.valueOf(this.LJIIIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(screenshotPanelContext);
                        Intrinsics.checkNotNullParameter(screenshotPanelContext, "sContext");
                        this.LJIIIIZZ = ChannelKey.weibo;
                        this.LJIIIZ = R.drawable.__res_0x7f081450;
                    }
                };
            } else if (Intrinsics.areEqual(key, ScreenshotItemKey.TOUTIAO.getKey())) {
                sSPOutsideShareItem = new SSPOutsideShareItem(screenshotPanelContext) { // from class: X.15lW
                    public final ChannelKey LJIIIIZZ;
                    public final int LJIIIZ;

                    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.biz.SSPOutsideShareItem
                    public final InterfaceC1081140e8D getChannelKey() {
                        return this.LJIIIIZZ;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.screenshot_panel.item.base.ScreenshotPanelCenterItem
                    public final Integer getIconRes() {
                        return Integer.valueOf(this.LJIIIZ);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(screenshotPanelContext);
                        Intrinsics.checkNotNullParameter(screenshotPanelContext, "sContext");
                        this.LJIIIIZZ = ChannelKey.toutiao;
                        this.LJIIIZ = R.drawable.__res_0x7f08144d;
                    }
                };
            }
            sSPOutsideShareItem.setConfig(itemConfig);
            arrayList.add(sSPOutsideShareItem);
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
        IUserActiveViewModel userViewModel;
        IImUserActiveService userActiveStatusService = IMProxy.get().getUserActiveStatusService();
        if (userActiveStatusService != null && (userViewModel = userActiveStatusService.getUserViewModel(screenshotPanelContext.getFragment(), UserActiveFetchScene.LONG_PRESS_PULL)) != null) {
            userViewModel.l80(new ArrayList(list), UserActiveFetchScene.LONG_PRESS_PULL, 0);
        } else {
            CrashlyticsWrapper.log("SSSharePanelImpl", "initUserActiveStatus failed because viewModel is null");
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ScreenshotPanelContext screenshotPanelContextInitContext = initContext(bundle);
        initOutShareModel(screenshotPanelContextInitContext);
        observeLiveDate(screenshotPanelContextInitContext);
        initView(view);
        initScreenshotImage(screenshotPanelContextInitContext);
        initInsideShare(screenshotPanelContextInitContext);
        initOutSideShare(screenshotPanelContextInitContext);
        ScreenshotPanelTracker.onScreenshotSharePanelShow$default(ScreenshotPanelTracker.INSTANCE, screenshotPanelContextInitContext.getAweme(), screenshotPanelContextInitContext.getEnterForm(), screenshotPanelContextInitContext.getEnterMethod(), null, 8, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d09b8, viewGroup);
    }
}
