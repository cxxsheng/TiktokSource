package com.ss.android.ugc.aweme.im.business.wallpapersettingpage;

import X.C0MXZ;
import X.C1286204tt;
import X.C1707880uR5;
import X.C1723450uqC;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C399000Fdv;
import X.C549790LaY;
import X.C553070Lfq;
import X.C553100Lft;
import X.C553290LgC;
import X.C553310LgE;
import X.C553330LgG;
import X.C553340LgH;
import X.C553440LgR;
import X.C553460LgT;
import X.C553540Lgb;
import X.C559630LqQ;
import X.C567350M6w;
import X.InterfaceC559030LpS;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS100S0100000_13;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingUtils;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseDialogFragment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperSettingDialogFragment;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.model.RecommendWallpaperResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS1000S0100000_13;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class WallpaperSettingDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C553290LgC Companion = new Object() { // from class: X.0LgC
    };
    public FragmentManager chatRoomFragmentManager;
    public String conversationId;
    public String enterFrom;
    public RecyclerView recyclerView;
    public View rootView;
    public TextView syncStatusView;
    public final CompositeDisposable disposables = new CompositeDisposable();
    public final Lazy fragmentHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 311));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/wallpapersettingpage/WallpaperSettingDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "WallpaperSettingDialogFragment";
    }

    private final String selectedUri() {
        return C553540Lgb.LIZ(C1723450uqC.LIZ().LJII(this.conversationId));
    }

    public final int getFragmentHeight() {
        return ((Number) this.fragmentHeight$delegate.getValue()).intValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.disposables.clear();
        EventBusWrapper.unregister(this);
    }

    public final void enterChoosePhoto() {
        mobClickEvent("choose_from_album");
        PhotoPermissionChecker.newInstance().LIZIZ(getActivity(), "bpea-im_wallpaper_album", new Callback() { // from class: X.0Lg9
            @Override // com.ss.android.ugc.aweme.im.service.callbacks.Callback
            public final void run(Object obj) {
                if (((Boolean) obj).booleanValue()) {
                    WallpaperSettingDialogFragment wallpaperSettingDialogFragment = this.LIZ;
                    Context contextRequireContext = wallpaperSettingDialogFragment.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    wallpaperSettingDialogFragment.checkOpenMediaChoosePage(contextRequireContext);
                }
            }
        });
    }

    private final String getSyncTipString() {
        int i;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII == null) {
            return "";
        }
        Object[] objArr = new Object[1];
        if (conversationLJII.isGroupChat()) {
            i = R.string.__res_0x7f114ced;
        } else {
            i = R.string.__res_0x7f114cfb;
        }
        objArr[0] = getString(i);
        String string = getString(R.string.__res_0x7f114cfe, objArr);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    private final void fetchDataWithCache() {
        List<C553100Lft> listLJJLIIIJLJLI;
        RecommendWallpaperResponse recommendWallpaperResponseLIZ = C553310LgE.LIZ();
        if (recommendWallpaperResponseLIZ != null && (listLJJLIIIJLJLI = recommendWallpaperResponseLIZ.LJJLIIIJLJLI()) != null && listLJJLIIIJLJLI.size() > 1) {
            IMLog.i("??ylq fetchDataWithCache hit cache");
            bindData(listLJJLIIIJLJLI);
        }
        ChatWallpaperApi.LIZ.getClass();
        Disposable disposableSubscribe = C553440LgR.LIZ().fetchRecommendWallpapers(null).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS486S0200000_13(recommendWallpaperResponseLIZ, this, 90), 70), new AConsumerS100S0100000_13((Function1) AFLambdaS365S0000000_12.get$arr$(372), 70));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        bindLifecycle(disposableSubscribe);
    }

    public final void onSyncSwitchClicked() {
        FragmentActivity activity;
        String str = this.conversationId;
        if (str != null && (activity = getActivity()) != null) {
            try {
                C549790LaY c549790LaY = WallpaperSyncSwitchDialogFragment.Companion;
                ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(this, 458);
                c549790LaY.getClass();
                WallpaperSyncSwitchDialogFragment wallpaperSyncSwitchDialogFragment = new WallpaperSyncSwitchDialogFragment();
                Bundle bundle = new Bundle();
                bundle.putString("conversation_id", str);
                wallpaperSyncSwitchDialogFragment.setArguments(bundle);
                wallpaperSyncSwitchDialogFragment.setChangeAction(aLambdaS897S0100000_13);
                FragmentManager supportFragmentManager = this.chatRoomFragmentManager;
                if (supportFragmentManager == null) {
                    supportFragmentManager = activity.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                }
                wallpaperSyncSwitchDialogFragment.show(supportFragmentManager, "WallpaperSyncSwitchDialogFragment");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.wallpapersettingpage.wal9", "osyswcli3", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSyncSwitchClicked error,throwable=");
                sb.append(e);
                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 14);
            }
        }
    }

    public final void realEnterChoosePhoto() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C553460LgT.LIZLLL();
            C553460LgT.LIZJ();
            MediaChooseParameters mediaChooseParameters = new MediaChooseParameters(1);
            mediaChooseParameters.setScene(6);
            mediaChooseParameters.setSupportMultiSelect(false);
            mediaChooseParameters.setFromConversationId(this.conversationId);
            Pair[] pairArr = new Pair[1];
            String str = this.enterFrom;
            if (str == null) {
                str = "";
            }
            pairArr[0] = TuplesKt.to("enter_from", str);
            mediaChooseParameters.setExtraParams(MapsKt__MapsKt.mutableMapOf(pairArr));
            C553330LgG c553330LgG = MediaChooseDialogFragment.Companion;
            FragmentManager fragmentManager = this.chatRoomFragmentManager;
            c553330LgG.getClass();
            MediaChooseDialogFragment mediaChooseDialogFragmentLIZ = C553330LgG.LIZ(mediaChooseParameters, fragmentManager);
            FragmentManager supportFragmentManager = this.chatRoomFragmentManager;
            if (supportFragmentManager == null) {
                supportFragmentManager = activity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            }
            mediaChooseDialogFragmentLIZ.show(supportFragmentManager, "WallpaperSettingDialogFragment");
            C1848800y6N.LJIIJ("WallpaperSettingDialogFragment#realEnterChoosePhoto");
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            C567350M6w.LIZJ((FragmentActivity) context, mediaChooseParameters);
        }
    }

    public final void bindLifecycle(Disposable disposable) {
        this.disposables.add(disposable);
    }

    private final InterfaceC559030LpS getBaseEventBuilder(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", this.enterFrom);
        c1849320y7D.LJJIFFI("page", "background_setting");
        c1849320y7D.LJJIFFI("action_type", str);
        ChatThemeSettingUtils.LIZIZ(c1849320y7D, this.conversationId);
        return c1849320y7D;
    }

    public final void mobClickEvent(String str) {
        InterfaceC559030LpS baseEventBuilder = getBaseEventBuilder("click");
        baseEventBuilder.LJJIFFI("click_button", str);
        C1866710yZG.LJFF("chat_topic_setting", baseEventBuilder.builder());
    }

    @Subscribe(priority = 1, threadMode = ThreadMode.MAIN)
    public final void onEvent(C399000Fdv event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getLifecycle().getCurrentState().compareTo(Lifecycle.State.DESTROYED) >= 0) {
            dismissAllowingStateLoss();
        }
    }

    public final void checkOpenMediaChoosePage(Context context) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getAvTools().LJIIZILJ()) {
            realEnterChoosePhoto();
        } else {
            platformAbility.getAvTools().LJIIIZ(true, context, new ALambdaS897S0100000_13(this, 457), AFLambdaS310S0000000_13.get$arr$(265));
        }
    }

    @Subscribe(priority = 1, threadMode = ThreadMode.MAIN)
    public final void onEvent(C1286204tt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getLifecycle().getCurrentState().compareTo(Lifecycle.State.DESTROYED) >= 0) {
            dismissAllowingStateLoss();
        }
    }

    public final void bindData(List<C553100Lft> list) {
        RecyclerView recyclerView;
        if (this.rootView != null && (recyclerView = this.recyclerView) != null) {
            View rootView = recyclerView.getRootView();
            Intrinsics.checkNotNull(rootView);
            recyclerView.setLayoutManager(new GridLayoutManager(rootView.getContext(), 3));
            C553340LgH c553340LgH = new C553340LgH();
            int iLIZLLL = c553340LgH.LIZLLL();
            recyclerView.addItemDecoration(c553340LgH);
            recyclerView.setAdapter(new C553070Lfq(list, selectedUri(), iLIZLLL, (iLIZLLL * 16) / 9, null, new ALambdaS1000S0100000_13(this, 13)));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.conversationId = (String) arguments.getSerializable("conversation_id");
            this.enterFrom = (String) arguments.getSerializable("enter_from");
        }
        if (TextUtils.isEmpty(this.conversationId)) {
            dismissAllowingStateLoss();
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII != null) {
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("enter_from", this.enterFrom);
            if (conversationLJII.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            c1849320y7D.LJJIFFI("chat_type", str);
            if (conversationLJII.isGroupChat()) {
                String strLJJIJIIJIL = ConversationExtKt.LJJIJIIJIL(conversationLJII);
                if (strLJJIJIIJIL == null) {
                    strLJJIJIIJIL = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                c1849320y7D.LJJIFFI("group_type", strLJJIJIIJIL);
            }
            C1866710yZG.LJFF("show_chat_background_setting", c1849320y7D.builder());
        }
        C1866710yZG.LJFF("chat_topic_setting", getBaseEventBuilder("show").builder());
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.04vD
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                ViewParent parent;
                Dialog dialog = dialogOnCreateDialog;
                View view = null;
                if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                    WallpaperSettingDialogFragment wallpaperSettingDialogFragment = this;
                    viewFindViewById.setBackground(ContextCompat.getDrawable(viewFindViewById.getContext(), R.drawable.__res_0x7f080ac8));
                    Object parent2 = viewFindViewById.getParent();
                    if (parent2 instanceof CoordinatorLayout) {
                        view = (View) parent2;
                    }
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    if (bottomSheetBehaviorFrom != null) {
                        bottomSheetBehaviorFrom.setPeekHeight(wallpaperSettingDialogFragment.getFragmentHeight());
                        bottomSheetBehaviorFrom.setFitToContents(true);
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                    }
                    if (view != null && (parent = view.getParent()) != null) {
                        parent.requestLayout();
                    }
                }
            }
        });
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, getFragmentHeight());
            window.setGravity(80);
            window.setSoftInputMode(16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 201326592);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
            window.setStatusBarColor(0);
        }
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0Lg2
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                if (keyEvent.getKeyCode() == 4) {
                    if (keyEvent.getAction() == 1) {
                        this.a.dismissAllowingStateLoss();
                    }
                    return true;
                }
                return false;
            }
        });
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        return dialogOnCreateDialog;
    }

    public final void initView(View root) {
        int i;
        Intrinsics.checkNotNullParameter(root, "root");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.jp7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 2537));
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.recycler_view);
        TextView textView = null;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new GridLayoutManager(root.getContext(), 3));
        } else {
            recyclerView = null;
        }
        this.recyclerView = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.zsq);
        if (WallpaperSetHelper.LIZ(this.conversationId)) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            C1707880uR5.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            boolean zLLLIIIL = ConversationExtKt.LLLIIIL(C1723450uqC.LIZ().LJII(this.conversationId));
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._3c7_res_0x7f0abed7);
            if (textView2 != null) {
                if (zLLLIIIL) {
                    i = R.string.__res_0x7f113aa6;
                } else {
                    i = R.string.__res_0x7f113d12;
                }
                textView2.setText(i);
                textView = textView2;
            }
            this.syncStatusView = textView;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS40S0100000_2(this, 2538));
            String syncTipString = getSyncTipString();
            TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._3c3_res_0x7f0abed3);
            if (textView3 != null) {
                textView3.setText(syncTipString);
            }
        } else {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            C1707880uR5.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id._4np_res_0x7f0ac6d0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                C1707880uR5.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(root, R.id.cjk);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new ACListenerS40S0100000_2(this, 2539));
            new C0MXZ().LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IMViewExtKt.LIZIZ(this.rootView, getFragmentHeight());
        fetchDataWithCache();
    }

    public final boolean checkDefaultWallpaperCacheValid(RecommendWallpaperResponse recommendWallpaperResponse, RecommendWallpaperResponse recommendWallpaperResponse2) {
        List<C553100Lft> listLJJLIIIJLJLI;
        Integer numValueOf;
        if (recommendWallpaperResponse2 != null && recommendWallpaperResponse != null && (listLJJLIIIJLJLI = recommendWallpaperResponse.LJJLIIIJLJLI()) != null && listLJJLIIIJLJLI.size() > 0) {
            List<C553100Lft> listLJJLIIIJLJLI2 = recommendWallpaperResponse.LJJLIIIJLJLI();
            Integer numValueOf2 = null;
            if (listLJJLIIIJLJLI2 != null) {
                numValueOf = Integer.valueOf(listLJJLIIIJLJLI2.size());
            } else {
                numValueOf = null;
            }
            List<C553100Lft> listLJJLIIIJLJLI3 = recommendWallpaperResponse2.LJJLIIIJLJLI();
            if (listLJJLIIIJLJLI3 != null) {
                numValueOf2 = Integer.valueOf(listLJJLIIIJLJLI3.size());
            }
            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                HashSet hashSet = new HashSet();
                List<C553100Lft> listLJJLIIIJLJLI4 = recommendWallpaperResponse.LJJLIIIJLJLI();
                if (listLJJLIIIJLJLI4 != null) {
                    Iterator<T> it = listLJJLIIIJLJLI4.iterator();
                    while (it.hasNext()) {
                        String strLIZLLL = ((C553100Lft) it.next()).LIZLLL();
                        if (strLIZLLL != null) {
                            hashSet.add(strLIZLLL);
                        }
                    }
                }
                List<C553100Lft> listLJJLIIIJLJLI5 = recommendWallpaperResponse2.LJJLIIIJLJLI();
                if (listLJJLIIIJLJLI5 != null) {
                    Iterator<T> it2 = listLJJLIIIJLJLI5.iterator();
                    while (it2.hasNext()) {
                        String strLIZLLL2 = ((C553100Lft) it2.next()).LIZLLL();
                        if (strLIZLLL2 != null && !hashSet.contains(strLIZLLL2)) {
                            return false;
                        }
                    }
                    return true;
                }
                return true;
            }
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        LayoutInflater layoutInflaterLIZJ;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null && (layoutInflaterLIZJ = IMMediaAlbumLargeFontExpKt.LIZJ(activity)) != null) {
            inflater = layoutInflaterLIZJ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d18c5, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
