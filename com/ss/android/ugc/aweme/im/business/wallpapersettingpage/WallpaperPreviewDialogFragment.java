package com.ss.android.ugc.aweme.im.business.wallpapersettingpage;

import X.C0MYS;
import X.C1017603rf;
import X.C1252304oQ;
import X.C1286204tt;
import X.C1707880uR5;
import X.C1723450uqC;
import X.C1754050vdY;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C399000Fdv;
import X.C552980Lfh;
import X.C555440Ljf;
import X.InterfaceC559030LpS;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS100S0100000_13;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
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
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.abtest.ImChatBgFullScreenAdvanceExperiment;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.ChatThemeSettingUtils;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS83S0110000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class WallpaperPreviewDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final C552980Lfh Companion = new C552980Lfh();
    public FragmentManager chatRoomFragmentManager;
    public String conversationId;
    public WallpaperPreviewData data;
    public String enterFrom;
    public PopupToast loadingPopToast;
    public View rootView;
    public Conversation targetConversation;
    public Disposable updateDisposable;
    public String mobResult = "cancel";
    public final Lazy fragmentHeight$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 310));
    public final Lazy viewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 474));

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/wallpapersettingpage/WallpaperPreviewDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "WallpaperPreviewDialogFragment";
    }

    private final MediaChooseViewModel2 getViewModel() {
        return (MediaChooseViewModel2) this.viewModel$delegate.getValue();
    }

    public final int getFragmentHeight() {
        return ((Number) this.fragmentHeight$delegate.getValue()).intValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
        PopupToast popupToast = this.loadingPopToast;
        if (popupToast != null) {
            popupToast.hidePopupToast();
        }
        Disposable disposable = this.updateDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        mobResult();
    }

    public final void clickShare() {
        boolean zIsGroupChat;
        if (C1754050vdY.LJ().LIZ.getBoolean("key_first_sync_wallpaper", true)) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                C1252304oQ c1252304oQ = WallpaperFirstSyncTipDialogFragment.Companion;
                FragmentManager supportFragmentManager = this.chatRoomFragmentManager;
                if (supportFragmentManager == null) {
                    supportFragmentManager = activity.getSupportFragmentManager();
                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                }
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
                if (conversationLJII != null) {
                    zIsGroupChat = conversationLJII.isGroupChat();
                } else {
                    zIsGroupChat = false;
                }
                ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(this, 245);
                ALambdaS886S0100000_2 aLambdaS886S0100000_22 = new ALambdaS886S0100000_2(this, 246);
                c1252304oQ.getClass();
                C1252304oQ.LIZ(supportFragmentManager, zIsGroupChat, aLambdaS886S0100000_2, aLambdaS886S0100000_22);
                return;
            }
            return;
        }
        submit(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mobResult() {
        /*
            r5 = this;
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r5.conversationId
            com.bytedance.im.core.model.Conversation r4 = r1.LJII(r0)
            if (r4 == 0) goto L65
            X.0LpS r2 = X.C1866710yZG.LIZLLL()
            com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewData r0 = r5.data
            if (r0 == 0) goto L73
            int r0 = r0.getScene()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            if (r3 == 0) goto L73
            int r1 = r3.intValue()
            r0 = 1
            if (r1 != r0) goto L69
            java.lang.String r1 = "album"
        L27:
            X.0y7D r2 = (X.C1849320y7D) r2
            java.lang.String r0 = "photo_source"
            r2.LJJIFFI(r0, r1)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r5.enterFrom
            r2.LJJIFFI(r1, r0)
            java.lang.String r1 = "click_type"
            java.lang.String r0 = r5.mobResult
            r2.LJJIFFI(r1, r0)
            boolean r0 = r4.isGroupChat()
            if (r0 == 0) goto L66
            java.lang.String r1 = "group"
        L44:
            java.lang.String r0 = "chat_type"
            r2.LJJIFFI(r0, r1)
            boolean r0 = r4.isGroupChat()
            if (r0 == 0) goto L5c
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJIJIIJIL(r4)
            if (r1 != 0) goto L57
            java.lang.String r1 = "-1"
        L57:
            java.lang.String r0 = "group_type"
            r2.LJJIFFI(r0, r1)
        L5c:
            java.util.Map r1 = r2.builder()
            java.lang.String r0 = "show_chat_background_photo_confirm_response"
            X.C1866710yZG.LJFF(r0, r1)
        L65:
            return
        L66:
            java.lang.String r1 = "private"
            goto L44
        L69:
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto L73
            java.lang.String r1 = "system"
            goto L27
        L73:
            java.lang.String r1 = ""
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewDialogFragment.mobResult():void");
    }

    private final InterfaceC559030LpS getBaseEventBuilder(String str) {
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "background_setting");
        c1849320y7D.LJJIFFI("page", "double_confirm");
        c1849320y7D.LJJIFFI("action_type", str);
        ChatThemeSettingUtils.LIZIZ(c1849320y7D, this.conversationId);
        return c1849320y7D;
    }

    public final void mobClickEvent(String str) {
        InterfaceC559030LpS baseEventBuilder = getBaseEventBuilder("click");
        baseEventBuilder.LJJIFFI("click_button", str);
        C1866710yZG.LJFF("chat_topic_setting", baseEventBuilder.builder());
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onCancel(dialog);
        EventBusWrapper.post(new C399000Fdv(false));
    }

    @Subscribe(priority = 1, threadMode = ThreadMode.MAIN)
    public final void onEvent(C1286204tt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getLifecycle().getCurrentState().compareTo(Lifecycle.State.DESTROYED) >= 0) {
            dismissAllowingStateLoss();
        }
    }

    private final void bindWallpaper(RemoteImageView remoteImageView) {
        String uri;
        WallpaperPreviewData wallpaperPreviewData = this.data;
        if (wallpaperPreviewData == null) {
            return;
        }
        if (wallpaperPreviewData.getScene() == 2 && ((uri = wallpaperPreviewData.getUri()) == null || uri.length() == 0)) {
            C1707880uR5.LIZLLL(remoteImageView);
        } else {
            C1707880uR5.LJFF(remoteImageView);
        }
        C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
        c555440Ljf.LIZ("cause_WallpaperPreviewDialogFragment");
        int scene = wallpaperPreviewData.getScene();
        if (scene != 1) {
            if (scene == 2 || scene == 3) {
                c555440Ljf.LIZ.LIZLLL = wallpaperPreviewData.getUrl();
            }
        } else {
            PhotoParam photoParam = wallpaperPreviewData.getPhotoParam();
            if (photoParam == null) {
                return;
            }
            MediaHelper.INSTANCE.getClass();
            String strLIZLLL = MediaHelper.LIZLLL(photoParam);
            c555440Ljf.LIZ.LJFF = photoParam.getWidth();
            int height = photoParam.getHeight();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJI = height;
            frescoLoadParams.LIZLLL = strLIZLLL;
        }
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }

    private final void bindWallpaperV1(RemoteImageView remoteImageView) {
        EncryptUrlModel urlModel;
        String oid;
        WallpaperPreviewData wallpaperPreviewData = this.data;
        if (wallpaperPreviewData == null) {
            return;
        }
        if (wallpaperPreviewData.getScene() == 2 && ((urlModel = wallpaperPreviewData.getUrlModel()) == null || (oid = urlModel.getOid()) == null || oid.length() == 0)) {
            C1707880uR5.LIZLLL(remoteImageView);
        } else {
            C1707880uR5.LJFF(remoteImageView);
        }
        C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
        c555440Ljf.LIZ("cause_WallpaperPreviewDialogFragment");
        int scene = wallpaperPreviewData.getScene();
        if (scene != 1) {
            if (scene != 2) {
                if (scene == 3) {
                    c555440Ljf.LIZ.LIZLLL = wallpaperPreviewData.getUrl();
                }
            } else {
                c555440Ljf.LIZJ(EncryptUrlModel.convert(wallpaperPreviewData.getUrlModel()));
            }
        } else {
            PhotoParam photoParam = wallpaperPreviewData.getPhotoParam();
            if (photoParam == null) {
                return;
            }
            MediaHelper.INSTANCE.getClass();
            String strLIZLLL = MediaHelper.LIZLLL(photoParam);
            c555440Ljf.LIZ.LJFF = photoParam.getWidth();
            int height = photoParam.getHeight();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJI = height;
            frescoLoadParams.LIZLLL = strLIZLLL;
        }
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void mobEnter(com.bytedance.im.core.model.Conversation r5) {
        /*
            r4 = this;
            if (r5 != 0) goto L3
            return
        L3:
            X.0LpS r2 = X.C1866710yZG.LIZLLL()
            com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewData r0 = r4.data
            if (r0 == 0) goto L63
            int r0 = r0.getScene()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            if (r3 == 0) goto L63
            int r1 = r3.intValue()
            r0 = 1
            if (r1 != r0) goto L59
            java.lang.String r1 = "album"
        L1e:
            X.0y7D r2 = (X.C1849320y7D) r2
            java.lang.String r0 = "photo_source"
            r2.LJJIFFI(r0, r1)
            boolean r0 = r5.isGroupChat()
            if (r0 == 0) goto L56
            java.lang.String r1 = "group"
        L2d:
            java.lang.String r0 = "chat_type"
            r2.LJJIFFI(r0, r1)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r4.enterFrom
            r2.LJJIFFI(r1, r0)
            boolean r0 = r5.isGroupChat()
            if (r0 == 0) goto L4c
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJIJIIJIL(r5)
            if (r1 != 0) goto L47
            java.lang.String r1 = "-1"
        L47:
            java.lang.String r0 = "group_type"
            r2.LJJIFFI(r0, r1)
        L4c:
            java.util.Map r1 = r2.builder()
            java.lang.String r0 = "show_chat_background_photo_confirm"
            X.C1866710yZG.LJFF(r0, r1)
            return
        L56:
            java.lang.String r1 = "private"
            goto L2d
        L59:
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto L63
            java.lang.String r1 = "system"
            goto L1e
        L63:
            java.lang.String r1 = ""
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewDialogFragment.mobEnter(com.bytedance.im.core.model.Conversation):void");
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        WallpaperPreviewData wallpaperPreviewData;
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.conversationId = (String) arguments.getSerializable("key_conversationId");
            Serializable serializable = arguments.getSerializable("data");
            if (serializable instanceof WallpaperPreviewData) {
                wallpaperPreviewData = (WallpaperPreviewData) serializable;
            } else {
                wallpaperPreviewData = null;
            }
            this.data = wallpaperPreviewData;
            this.enterFrom = (String) arguments.getSerializable("enter_from");
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        this.targetConversation = conversationLJII;
        if (this.data != null && this.conversationId != null && conversationLJII != null) {
            mobEnter(conversationLJII);
            C1866710yZG.LJFF("chat_topic_setting", getBaseEventBuilder("show").builder());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate, illegal return . data=");
        sb.append(this.data);
        sb.append(",conversationId=");
        sb.append(this.conversationId);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        dismissAllowingStateLoss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        final Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.0592
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                AppCompatDialog appCompatDialog;
                View viewFindViewById;
                ViewParent parent;
                Dialog dialog = dialogOnCreateDialog;
                View view = null;
                if ((dialog instanceof BottomSheetDialog) && (appCompatDialog = (AppCompatDialog) dialog) != null && (viewFindViewById = appCompatDialog.findViewById(R.id.ehu)) != null) {
                    final WallpaperPreviewDialogFragment wallpaperPreviewDialogFragment = this;
                    viewFindViewById.setBackground(ContextCompat.getDrawable(viewFindViewById.getContext(), R.drawable.__res_0x7f080ac8));
                    Object parent2 = viewFindViewById.getParent();
                    if (parent2 instanceof CoordinatorLayout) {
                        view = (View) parent2;
                    }
                    BottomSheetBehavior bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
                    if (bottomSheetBehaviorFrom != null) {
                        bottomSheetBehaviorFrom.setPeekHeight(wallpaperPreviewDialogFragment.getFragmentHeight());
                        bottomSheetBehaviorFrom.setFitToContents(true);
                        bottomSheetBehaviorFrom.setSkipCollapsed(true);
                        bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0591
                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onSlide(View bottomSheet, float f) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                            }

                            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                            public final void onStateChanged(View bottomSheet, int i) {
                                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                                if (i != 1) {
                                    if (i == 5) {
                                        wallpaperPreviewDialogFragment.dismissAllowingStateLoss();
                                        return;
                                    }
                                    return;
                                }
                                EventBusWrapper.post(new C399000Fdv(false));
                            }
                        });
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
        dialogOnCreateDialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.0Lfi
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

    public final void submit(boolean z) {
        WallpaperPreviewData wallpaperPreviewData;
        String str;
        Observable observableLIZLLL;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
        if (conversationLJII == null) {
            return;
        }
        String conversationId = conversationLJII.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        long conversationShortId = conversationLJII.getConversationShortId();
        boolean z2 = false;
        if (ImChatBgFullScreenAdvanceExperiment.LIZIZ()) {
            WallpaperPreviewData wallpaperPreviewData2 = this.data;
            if (wallpaperPreviewData2 != null && wallpaperPreviewData2.isValidV1()) {
                wallpaperPreviewData = this.data;
                Intrinsics.checkNotNull(wallpaperPreviewData);
            } else {
                return;
            }
        } else {
            WallpaperPreviewData wallpaperPreviewData3 = this.data;
            if (wallpaperPreviewData3 == null || !wallpaperPreviewData3.isValid()) {
                return;
            }
            wallpaperPreviewData = this.data;
            Intrinsics.checkNotNull(wallpaperPreviewData);
        }
        if (z) {
            str = "together";
        } else {
            str = "oneself";
        }
        this.mobResult = str;
        if (wallpaperPreviewData.getScene() == 1) {
            if (ImChatBgFullScreenAdvanceExperiment.LIZIZ()) {
                PhotoParam photoParam = wallpaperPreviewData.getPhotoParam();
                Intrinsics.checkNotNull(photoParam);
                observableLIZLLL = WallpaperSetHelper.LJII(conversationId, conversationShortId, photoParam, wallpaperPreviewData.getScene(), z);
            } else {
                PhotoParam photoParam2 = wallpaperPreviewData.getPhotoParam();
                Intrinsics.checkNotNull(photoParam2);
                observableLIZLLL = WallpaperSetHelper.LJI(conversationId, conversationShortId, photoParam2, wallpaperPreviewData.getScene(), z);
            }
            z2 = true;
        } else if (ImChatBgFullScreenAdvanceExperiment.LIZIZ()) {
            EncryptUrlModel urlModel = wallpaperPreviewData.getUrlModel();
            Intrinsics.checkNotNull(urlModel);
            observableLIZLLL = WallpaperSetHelper.LJ(conversationId, conversationShortId, urlModel, wallpaperPreviewData.getScene(), z, 0L, wallpaperPreviewData.getUri());
        } else {
            String uri = wallpaperPreviewData.getUri();
            Intrinsics.checkNotNull(uri);
            observableLIZLLL = WallpaperSetHelper.LIZLLL(conversationId, conversationShortId, uri, wallpaperPreviewData.getUrl(), wallpaperPreviewData.getScene(), z);
        }
        Context context = getContext();
        if (context != null) {
            this.loadingPopToast = getWaitingPopupWindowView(context, context.getString(R.string.__res_0x7f114cf5), new ALambdaS897S0100000_13(this, 452));
        }
        this.updateDisposable = observableLIZLLL.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS83S0110000_13(this, z2, 9), 67), new AConsumerS100S0100000_13((Function1) new ALambdaS83S0110000_13(this, z2, 10), 67));
    }

    public final void initView(View view) {
        ViewGroup.LayoutParams layoutParams;
        WallpaperPreviewData wallpaperPreviewData;
        String uri;
        WallpaperPreviewData wallpaperPreviewData2;
        EncryptUrlModel urlModel;
        String oid;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        C0MYS c0mysLIZ = MessageCellStyleHelper.LIZ(true);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rms);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(c0mysLIZ.LIZ);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rmn);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setBackgroundResource(R.drawable.im_bg_wallpaper_msg_text_bg_receive);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ivy);
        EncryptUrlModel urlModel2 = null;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.bottomMargin = UnitUtils.dp2px(20.0d);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ptd);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1wb_res_0x7f0ab546);
        if (WallpaperSetHelper.LIZIZ(this.conversationId)) {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            C1707880uR5.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            C1707880uR5.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.conversationId);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_v_res_0x7f0abddb);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, new ACListenerS40S0100000_2(this, 2536));
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_c_res_0x7f0abdf0);
            if (textView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 2535));
                if (conversationLJII != null && conversationLJII.isGroupChat()) {
                    textView.setText(R.string.__res_0x7f114cff);
                } else {
                    textView.setText(R.string.__res_0x7f114d00);
                }
            }
        } else {
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            C1707880uR5.LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            C1707880uR5.LJFF(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new ACListenerS40S0100000_2(this, 2532));
        }
        RemoteImageView remoteImageView = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nub);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fuj);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._2_v_res_0x7f0abddb);
        WallpaperPreviewData wallpaperPreviewData3 = this.data;
        if (wallpaperPreviewData3 != null) {
            urlModel2 = wallpaperPreviewData3.getUrlModel();
        }
        if (urlModel2 != null) {
            WallpaperPreviewData wallpaperPreviewData4 = this.data;
            if (wallpaperPreviewData4 != null && wallpaperPreviewData4.getScene() == 2 && ((wallpaperPreviewData2 = this.data) == null || (urlModel = wallpaperPreviewData2.getUrlModel()) == null || (oid = urlModel.getOid()) == null || oid.length() == 0)) {
                Intrinsics.checkNotNull(remoteImageView);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
                Intrinsics.checkNotNull(textView2);
                hideWallpaper(remoteImageView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, textView2);
            } else {
                Intrinsics.checkNotNull(remoteImageView);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
                Intrinsics.checkNotNull(textView2);
                showWallpaper(remoteImageView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, textView2);
                bindWallpaperV1(remoteImageView);
            }
        } else {
            WallpaperPreviewData wallpaperPreviewData5 = this.data;
            if (wallpaperPreviewData5 != null && wallpaperPreviewData5.getScene() == 2 && ((wallpaperPreviewData = this.data) == null || (uri = wallpaperPreviewData.getUri()) == null || uri.length() == 0)) {
                Intrinsics.checkNotNull(remoteImageView);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
                Intrinsics.checkNotNull(textView2);
                hideWallpaper(remoteImageView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, textView2);
            } else {
                Intrinsics.checkNotNull(remoteImageView);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7);
                Intrinsics.checkNotNull(textView2);
                showWallpaper(remoteImageView, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, textView2);
                bindWallpaper(remoteImageView);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cjk);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, new ACListenerS40S0100000_2(this, 2533));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.asb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, new ACListenerS40S0100000_2(this, 2534));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        IMViewExtKt.LIZIZ(this.rootView, getFragmentHeight());
    }

    private final void hideWallpaper(RemoteImageView remoteImageView, View view, TextView textView) {
        C1707880uR5.LJFF(view);
        textView.setBackgroundResource(R.drawable.im_set_wallpaper_self_bg_default);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary));
        C1707880uR5.LIZLLL(remoteImageView);
    }

    private final void showWallpaper(RemoteImageView remoteImageView, View view, TextView textView) {
        C1707880uR5.LJFF(remoteImageView);
        C1707880uR5.LIZLLL(view);
        textView.setBackgroundResource(R.drawable.im_set_wallpaper_self_bg);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextReverse));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        NextLiveData<Boolean> nextLiveData;
        LayoutInflater layoutInflaterLIZJ;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null && (layoutInflaterLIZJ = IMMediaAlbumLargeFontExpKt.LIZJ(activity)) != null) {
            inflater = layoutInflaterLIZJ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d17fb, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        initView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        MediaChooseViewModel2 viewModel = getViewModel();
        if (viewModel != null && (nextLiveData = viewModel.q) != null) {
            nextLiveData.observe(this, new C1017603rf(new ALambdaS486S0200000_13(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, 86)));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final PopupToast getWaitingPopupWindowView(Context context, String str, Function1<? super PopupToast, Unit> function1) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d1cfb, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        if (textView != null) {
            if (str != null && str.length() != 0) {
                textView.setText(str);
            } else {
                C1707880uR5.LIZLLL(textView);
            }
        }
        PopupToast popupToast = new PopupToast(context, viewInflate);
        popupToast.allowClickable();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_x_res_0x7f0a19ab);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(function1, popupToast, 663));
            ViewExtensionsKt.expandTouchArea(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, UnitUtils.dp2px(44.0d));
        }
        popupToast.showToast();
        return popupToast;
    }
}
