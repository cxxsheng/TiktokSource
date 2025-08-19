package com.minigame.merge.miniapp.subscribe.feed;

import X.C0JD7;
import X.C0JDC;
import X.C0JJ3;
import X.C473260IaP;
import X.C482310Ip0;
import X.C496360JRv;
import X.SharedPreferencesC490270J4k;
import X.SharedPreferencesEditorC490300J4n;
import Y.ACListenerS43S0100000_6;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.RoundedBitmapDrawable;
import androidx.core.graphics.drawable.RoundedBitmapDrawableFactory;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedModel;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.feed.SubscribeFeedService;
import com.bytedance.minigame.merge.netapi.apt.miniapp.service.SubscribeFeedTemplateModel;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.heytap.mcssdk.constant.MessageConstant;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.minigame.merge.miniapp.manager.UserInfoManager;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapphost.AppBrandLogger;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SubscribeFeedDialog extends BdpDialogFragment {
    public static final C0JD7 Companion = new C0JD7();
    public final BdpAppContext appContext;
    public boolean isAllow;
    public final Bitmap snapshot;
    public final String startType;
    public final C0JDC subscribeFeedCardCallback;
    public final SubscribeFeedModel subscribeModel;
    public final SubscribeFeedTemplateModel subscribeSettings;

    private final boolean isActivityLandscape() {
        if (getResources().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }

    public final String getStartScene() {
        if (this.subscribeModel.getScene() == null) {
            return "";
        }
        return this.subscribeModel.getScene().toString();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.mgl_i_full_screen_dialog);
    }

    @Override // com.minigame.merge.miniapp.dialog.BdpDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) throws NoSuchAlgorithmException {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (!this.isAllow) {
            this.subscribeFeedCardCallback.onDialogShowResult(1, "");
        }
        updateUserSubscribeOperation(this.isAllow, this.startType);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        WindowManager.LayoutParams attributes;
        Window window2;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window3;
        Window window4;
        WindowManager.LayoutParams attributes2;
        super.onActivityCreated(bundle);
        if (isActivityLandscape()) {
            Dialog dialog = getDialog();
            if (dialog != null && (window4 = dialog.getWindow()) != null && (attributes2 = window4.getAttributes()) != null) {
                attributes2.width = DuxUnitExtensionKt.dp2px(375);
                attributes2.height = -1;
                attributes2.gravity = 8388613;
            }
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window3 = dialog2.getWindow()) != null) {
                window3.setWindowAnimations(R.style.__res_0x7f120960);
            }
        } else {
            Dialog dialog3 = getDialog();
            if (dialog3 != null && (window = dialog3.getWindow()) != null && (attributes = window.getAttributes()) != null) {
                attributes.width = -1;
                attributes.height = -2;
                attributes.gravity = 80;
            }
        }
        Dialog dialog4 = getDialog();
        if (dialog4 != null && (window2 = dialog4.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM);
        }
    }

    private final void updateUserSubscribeOperation(boolean z, String str) throws NoSuchAlgorithmException {
        int iIntValue;
        if (!Intrinsics.areEqual(this.subscribeModel.getAllScene(), Boolean.TRUE) && !Intrinsics.areEqual("exit", str) && !Intrinsics.areEqual("setting", str)) {
            C0JJ3 hostClientUserInfo = ((UserInfoManager) this.appContext.getService(UserInfoManager.class)).getHostClientUserInfo();
            SharedPreferencesC490270J4k sharedPreferencesC490270J4kLIZJ = SharedPreferencesC490270J4k.LIZJ(this.appContext.getApplicationContext(), "sp_subscribe_feed_frequency");
            if (sharedPreferencesC490270J4kLIZJ == null) {
                BdpLogger.d("SubscribeFeedDialog_write", "get sp is null");
                return;
            }
            Integer scene = this.subscribeModel.getScene();
            if (scene != null) {
                iIntValue = scene.intValue();
            } else {
                iIntValue = 0;
            }
            String appId = this.appContext.getAppInfo().getAppId();
            if (appId == null) {
                appId = "";
            }
            String str2 = hostClientUserInfo.LJI;
            if (z) {
                Companion.getClass();
                String strLIZIZ = C0JD7.LIZIZ(iIntValue, str2, appId);
                SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n = (SharedPreferencesEditorC490300J4n) sharedPreferencesC490270J4kLIZJ.edit();
                sharedPreferencesEditorC490300J4n.remove(strLIZIZ);
                sharedPreferencesEditorC490300J4n.apply();
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Companion.getClass();
            String strLIZ = C0JD7.LIZ(str2, appId);
            SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n2 = (SharedPreferencesEditorC490300J4n) sharedPreferencesC490270J4kLIZJ.edit();
            sharedPreferencesEditorC490300J4n2.putLong(strLIZ, jCurrentTimeMillis);
            sharedPreferencesEditorC490300J4n2.apply();
            String strLIZIZ2 = C0JD7.LIZIZ(iIntValue, str2, appId);
            Set<String> stringSet = sharedPreferencesC490270J4kLIZJ.getStringSet(strLIZIZ2, SetsKt__SetsKt.emptySet());
            if (stringSet != null && !stringSet.isEmpty()) {
                if (stringSet.size() >= 3) {
                    return;
                }
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(stringSet, 10));
                for (String it : stringSet) {
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    arrayList.add(Long.valueOf(Long.parseLong(it)));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    long time = new Date(jCurrentTimeMillis).getTime() - new Date(((Number) next).longValue()).getTime();
                    long j = time / 86400000;
                    long j2 = time % 86400000;
                    long j3 = j2 / 3600000;
                    long j4 = j2 % 3600000;
                    long j5 = j4 / 60000;
                    long j6 = j4 % 60000;
                    AppBrandLogger.i("ShareInfoResp", Locale.getDefault(), "different: %d ms, %d days, %d hours, %d minutes, %d seconds", Long.valueOf(j6), Long.valueOf(j), Long.valueOf(j3), Long.valueOf(j5), Long.valueOf(j6 / 1000));
                    if (j <= 5) {
                        arrayList2.add(next);
                    }
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
                mutableList.add(Long.valueOf(jCurrentTimeMillis));
                SharedPreferences.Editor editorEdit = sharedPreferencesC490270J4kLIZJ.edit();
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(mutableList, 10));
                Iterator it3 = mutableList.iterator();
                while (it3.hasNext()) {
                    arrayList3.add(String.valueOf(((Number) it3.next()).longValue()));
                }
                SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n3 = (SharedPreferencesEditorC490300J4n) editorEdit;
                sharedPreferencesEditorC490300J4n3.putStringSet(strLIZIZ2, CollectionsKt___CollectionsKt.toSet(arrayList3));
                sharedPreferencesEditorC490300J4n3.apply();
                return;
            }
            SharedPreferencesEditorC490300J4n sharedPreferencesEditorC490300J4n4 = (SharedPreferencesEditorC490300J4n) sharedPreferencesC490270J4kLIZJ.edit();
            sharedPreferencesEditorC490300J4n4.putStringSet(strLIZIZ2, SetsKt__SetsJVMKt.setOf(String.valueOf(jCurrentTimeMillis)));
            sharedPreferencesEditorC490300J4n4.apply();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String popupContent;
        String popupPicDesc;
        String popupPicUrl;
        float fDp2px;
        Resources resources;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qxt);
        BdpImageService bdpImageService = (BdpImageService) BdpManager.getInst().getService(BdpImageService.class);
        Context context = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext();
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(this.appContext.getAppInfo().getIcon());
        bdpLoadImageOptions.placeholder(new ColorDrawable(0));
        getContext();
        bdpLoadImageOptions.angle(C496360JRv.LIZIZ(26.0f));
        bdpLoadImageOptions.into(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        bdpImageService.loadImage(context, bdpLoadImageOptions);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qxz)).setText(this.appContext.getAppInfo().getAppName());
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qx1);
        SubscribeFeedTemplateModel subscribeFeedTemplateModel = this.subscribeSettings;
        if (subscribeFeedTemplateModel == null || (popupContent = subscribeFeedTemplateModel.getPopupContent()) == null) {
            popupContent = "在首页推荐频道中提醒游戏进度，可直接继续游戏";
        }
        textView.setText(popupContent);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qx2);
        SubscribeFeedTemplateModel subscribeFeedTemplateModel2 = this.subscribeSettings;
        if (subscribeFeedTemplateModel2 == null || (popupPicDesc = subscribeFeedTemplateModel2.getPopupPicDesc()) == null) {
            popupPicDesc = "游戏直出卡片";
        }
        textView2.setText(popupPicDesc);
        SubscribeFeedTemplateModel subscribeFeedTemplateModel3 = this.subscribeSettings;
        if (subscribeFeedTemplateModel3 != null) {
            popupPicUrl = subscribeFeedTemplateModel3.getPopupPicUrl();
        } else {
            popupPicUrl = null;
        }
        if (TextUtils.isEmpty(popupPicUrl)) {
            this.subscribeFeedCardCallback.onDialogShowResult(9, "request settings error");
            dismissAllowingStateLoss();
        } else {
            if (isActivityLandscape()) {
                fDp2px = DuxUnitExtensionKt.dp2px(6.0f);
            } else {
                fDp2px = DuxUnitExtensionKt.dp2px(10.0f);
            }
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qxu);
            if (this.appContext.getAppInfo().isLandScape()) {
                Bitmap bitmap = this.snapshot;
                if (bitmap != null && bitmap.getHeight() > bitmap.getWidth()) {
                    imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                    ScreenUtils screenUtils = ScreenUtils.INSTANCE;
                    imageView.setMaxHeight((int) (((screenUtils.getScreenWidth(getContext()) * 1.0f) * DuxUnitExtensionKt.dp2px(94)) / screenUtils.getScreenHeight(getContext())));
                }
                imageView.setImageBitmap(this.snapshot);
                View guideImageBg = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qxv);
                Intrinsics.checkNotNullExpressionValue(guideImageBg, "guideImageBg");
                ViewExtensionsKt.clipCorner(guideImageBg, fDp2px);
                guideImageBg.setVisibility(0);
            } else {
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
                Context context2 = getContext();
                if (context2 != null && (resources = context2.getResources()) != null) {
                    RoundedBitmapDrawable roundedBitmapDrawableCreate = RoundedBitmapDrawableFactory.create(resources, this.snapshot);
                    roundedBitmapDrawableCreate.setCornerRadius(fDp2px);
                    imageView.setImageDrawable(roundedBitmapDrawableCreate);
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qxw);
            BdpLoadImageOptions bdpLoadImageOptions2 = new BdpLoadImageOptions(popupPicUrl);
            bdpLoadImageOptions2.placeholder(new ColorDrawable(0));
            bdpLoadImageOptions2.angle(fDp2px);
            bdpLoadImageOptions2.fitXY();
            bdpLoadImageOptions2.into(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(getContext(), bdpLoadImageOptions2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qxx), new ACListenerS43S0100000_6(this, 366));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qx0), new ACListenerS43S0100000_6(this, 367));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qxy), new ACListenerS43S0100000_6(this, 368));
        setCancelable(false);
        BdpAppContext bdpAppContext = this.appContext;
        String str = this.startType;
        String startScene = getStartScene();
        int i = C482310Ip0.LIZIZ;
        C473260IaP c473260IaP = new C473260IaP("mp_feedplay_auth_show", bdpAppContext, null, null);
        c473260IaP.LIZ.kv("start_type", str);
        c473260IaP.LIZ.kv("start_scene", startScene);
        c473260IaP.LIZ();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d255e, viewGroup, false);
    }

    public final void updateUserSubscribeState(BdpAppContext bdpAppContext, Context context, SubscribeFeedModel subscribeFeedModel, C0JDC c0jdc) {
        ((SubscribeFeedService) bdpAppContext.getService(SubscribeFeedService.class)).requestSubscribeFeed(subscribeFeedModel, new ALambdaS331S0300000_11(context, this, c0jdc, 152));
    }

    public SubscribeFeedDialog(BdpAppContext appContext, C0JDC subscribeFeedCardCallback, String startType, SubscribeFeedModel subscribeModel, SubscribeFeedTemplateModel subscribeFeedTemplateModel, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(subscribeFeedCardCallback, "subscribeFeedCardCallback");
        Intrinsics.checkNotNullParameter(startType, "startType");
        Intrinsics.checkNotNullParameter(subscribeModel, "subscribeModel");
        this.appContext = appContext;
        this.subscribeFeedCardCallback = subscribeFeedCardCallback;
        this.startType = startType;
        this.subscribeModel = subscribeModel;
        this.subscribeSettings = subscribeFeedTemplateModel;
        this.snapshot = bitmap;
    }
}
