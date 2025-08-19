package com.ss.android.ugc.aweme.im.business.wallpapersettingpage;

import X.C1261510ip8;
import X.C1261570ipE;
import X.C1707880uR5;
import X.C1723450uqC;
import Y.ACListenerS16S0200000_2;
import Y.AConsumerS100S0100000_13;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.ImChatBgFullScreenAdvanceExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS83S0110000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WallpaperPreviewActivity extends BaseImSlideActivity {
    public static final /* synthetic */ int l = 0;
    public ViewGroup d;
    public String e;
    public String f;
    public Conversation g;
    public Disposable h;
    public WallpaperPreviewData i;
    public PopupToast j;
    public String k = "cancel";

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity
    public final String pageTag() {
        return "WallpaperPreviewActivity";
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.sdk.chat.BackPressOwnerActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.wallpapersettingpage.WallpaperPreviewActivity", "com_ss_android_ugc_aweme_im_business_wallpapersettingpage_WallpaperPreviewActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.bu.wallpapersettingpage.WallpaperPreviewActivity", "com_ss_android_ugc_aweme_im_business_wallpapersettingpage_WallpaperPreviewActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0084  */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDestroy() {
        /*
            r5 = this;
            super.onDestroy()
            com.bytedance.dux.toast.PopupToast r0 = r5.j
            if (r0 == 0) goto La
            r0.hidePopupToast()
        La:
            io.reactivex.disposables.Disposable r0 = r5.h
            if (r0 == 0) goto L11
            r0.dispose()
        L11:
            X.14qf r1 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r5.e
            com.bytedance.im.core.model.Conversation r4 = r1.LJII(r0)
            if (r4 == 0) goto L76
            X.0LpS r2 = X.C1866710yZG.LIZLLL()
            com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewData r0 = r5.i
            if (r0 == 0) goto L84
            int r0 = r0.getScene()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            if (r3 == 0) goto L84
            int r1 = r3.intValue()
            r0 = 1
            if (r1 != r0) goto L7a
            java.lang.String r1 = "album"
        L38:
            X.0y7D r2 = (X.C1849320y7D) r2
            java.lang.String r0 = "photo_source"
            r2.LJJIFFI(r0, r1)
            java.lang.String r1 = "enter_from"
            java.lang.String r0 = r5.f
            r2.LJJIFFI(r1, r0)
            java.lang.String r1 = "click_type"
            java.lang.String r0 = r5.k
            r2.LJJIFFI(r1, r0)
            boolean r0 = r4.isGroupChat()
            if (r0 == 0) goto L77
            java.lang.String r1 = "group"
        L55:
            java.lang.String r0 = "chat_type"
            r2.LJJIFFI(r0, r1)
            boolean r0 = r4.isGroupChat()
            if (r0 == 0) goto L6d
            java.lang.String r1 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJJIJIIJIL(r4)
            if (r1 != 0) goto L68
            java.lang.String r1 = "-1"
        L68:
            java.lang.String r0 = "group_type"
            r2.LJJIFFI(r0, r1)
        L6d:
            java.util.Map r1 = r2.builder()
            java.lang.String r0 = "show_chat_background_photo_confirm_response"
            X.C1866710yZG.LJFF(r0, r1)
        L76:
            return
        L77:
            java.lang.String r1 = "private"
            goto L55
        L7a:
            int r1 = r3.intValue()
            r0 = 2
            if (r1 != r0) goto L84
            java.lang.String r1 = "system"
            goto L38
        L84:
            java.lang.String r1 = ""
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewActivity.onDestroy():void");
    }

    public final void Z3(boolean z) {
        WallpaperPreviewData wallpaperPreviewData;
        String str;
        Observable observableLIZLLL;
        boolean z2;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.e);
        if (conversationLJII == null) {
            return;
        }
        String conversationId = conversationLJII.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        long conversationShortId = conversationLJII.getConversationShortId();
        if (ImChatBgFullScreenAdvanceExperiment.LIZIZ()) {
            WallpaperPreviewData wallpaperPreviewData2 = this.i;
            if (wallpaperPreviewData2 != null && wallpaperPreviewData2.isValidV1()) {
                wallpaperPreviewData = this.i;
                Intrinsics.checkNotNull(wallpaperPreviewData);
            } else {
                return;
            }
        } else {
            WallpaperPreviewData wallpaperPreviewData3 = this.i;
            if (wallpaperPreviewData3 == null || !wallpaperPreviewData3.isValid()) {
                return;
            }
            wallpaperPreviewData = this.i;
            Intrinsics.checkNotNull(wallpaperPreviewData);
        }
        if (z) {
            str = "together";
        } else {
            str = "oneself";
        }
        this.k = str;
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
        } else {
            if (ImChatBgFullScreenAdvanceExperiment.LIZIZ()) {
                EncryptUrlModel urlModel = wallpaperPreviewData.getUrlModel();
                Intrinsics.checkNotNull(urlModel);
                observableLIZLLL = WallpaperSetHelper.LJ(conversationId, conversationShortId, urlModel, wallpaperPreviewData.getScene(), z, 0L, wallpaperPreviewData.getUri());
            } else {
                String uri = wallpaperPreviewData.getUri();
                Intrinsics.checkNotNull(uri);
                observableLIZLLL = WallpaperSetHelper.LIZLLL(conversationId, conversationShortId, uri, wallpaperPreviewData.getUrl(), wallpaperPreviewData.getScene(), z);
            }
            z2 = false;
        }
        String string = getString(R.string.__res_0x7f114cf5);
        ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(this, 451);
        View viewInflate = LayoutInflater.from(this).inflate(R.layout.__res_0x7f0d1cfb, (ViewGroup) null);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        if (textView != null) {
            if (string != null && string.length() != 0) {
                textView.setText(string);
            } else {
                C1707880uR5.LIZLLL(textView);
            }
        }
        PopupToast popupToast = new PopupToast(this, viewInflate);
        popupToast.allowClickable();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c_x_res_0x7f0a19ab);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(aLambdaS897S0100000_13, popupToast, 664));
            ViewExtensionsKt.expandTouchArea(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, UnitUtils.dp2px(44.0d));
        }
        popupToast.showToast();
        this.j = popupToast;
        this.h = observableLIZLLL.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS83S0110000_13(this, z2, 7), 66), new AConsumerS100S0100000_13((Function1) new ALambdaS83S0110000_13(this, z2, 8), 66));
    }

    /* JADX WARN: Removed duplicated region for block: B:135:0x02c7  */
    @Override // com.ss.android.ugc.aweme.im.sdk.chat.BaseImSlideActivity, com.ss.android.ugc.aweme.im.activity.BaseImAmeSSActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r13) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1096
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.wallpapersettingpage.WallpaperPreviewActivity.onCreate(android.os.Bundle):void");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), WallpaperPreviewActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void X3(RemoteImageView remoteImageView, View view, TextView textView) {
        C1707880uR5.LJFF(view);
        if (ImChatBgFullScreenAdvanceExperiment.LIZJ() && textView != null) {
            textView.setBackgroundResource(R.drawable.im_set_wallpaper_self_bg_default);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextPrimary));
        }
        C1707880uR5.LIZLLL(remoteImageView);
    }

    public static void Y3(RemoteImageView remoteImageView, View view, TextView textView) {
        C1707880uR5.LJFF(remoteImageView);
        C1707880uR5.LIZLLL(view);
        if (ImChatBgFullScreenAdvanceExperiment.LIZJ() && textView != null) {
            textView.setBackgroundResource(R.drawable.im_set_wallpaper_self_bg);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.TextReverse));
        }
    }
}
