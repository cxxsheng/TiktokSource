package com.ss.android.ugc.aweme.memories.cloudalbum.foundation.ui;

import X.C1273304ro;
import X.C20592815bH;
import X.C20593115bK;
import X.ViewOnTouchListenerC1302204wT;
import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Trace;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.memories.cloudalbum.foundation.ui.CloudAlbumPermissionDialogV2;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.android.ugc.aweme.view.DuxAlertDialogPrompt;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CloudAlbumPermissionDialogV2 extends BottomSheetDialog {
    public static final C20593115bK Companion = new Object() { // from class: X.15bK
    };
    public final ViewOnTouchListenerC1302204wT alphaOnTouchListener;
    public final Lazy everPhotoAuthCheckBox$delegate;
    public boolean isSettingRequestDone;
    public boolean isUploadPermissionChecked;
    public final Function0<Unit> onDenied;
    public final Function0<Unit> onError;
    public final Function0<Unit> onSuccess;
    public final Lazy uploadPermissionDialog$delegate;

    public final Function0<Unit> getOnDenied() {
        return this.onDenied;
    }

    public final Function0<Unit> getOnError() {
        return this.onError;
    }

    public final Function0<Unit> getOnSuccess() {
        return this.onSuccess;
    }

    public final boolean isSettingRequestDone() {
        return this.isSettingRequestDone;
    }

    public final boolean isUploadPermissionChecked() {
        return this.isUploadPermissionChecked;
    }

    private final TextView getEverPhotoAuthCheckBox() {
        return (TextView) this.everPhotoAuthCheckBox$delegate.getValue();
    }

    public final DuxAlertDialogPrompt getUploadPermissionDialog() {
        return (DuxAlertDialogPrompt) this.uploadPermissionDialog$delegate.getValue();
    }

    public final void handleClick() throws Throwable {
        if (this.isUploadPermissionChecked) {
            trySwitchOnCloudAlbum(false);
        } else {
            getUploadPermissionDialog().LJFF(0, 0);
        }
    }

    public final void updateCheckBoxStatus() {
        if (this.isUploadPermissionChecked) {
            TextView everPhotoAuthCheckBox = getEverPhotoAuthCheckBox();
            if (everPhotoAuthCheckBox != null) {
                everPhotoAuthCheckBox.setBackgroundResource(R.drawable.__res_0x7f081061);
            }
            TextView everPhotoAuthCheckBox2 = getEverPhotoAuthCheckBox();
            if (everPhotoAuthCheckBox2 != null) {
                everPhotoAuthCheckBox2.setContentDescription(getContext().getString(R.string.__res_0x7f1114cf));
                return;
            }
            return;
        }
        TextView everPhotoAuthCheckBox3 = getEverPhotoAuthCheckBox();
        if (everPhotoAuthCheckBox3 != null) {
            everPhotoAuthCheckBox3.setBackgroundResource(R.drawable.__res_0x7f081062);
        }
        TextView everPhotoAuthCheckBox4 = getEverPhotoAuthCheckBox();
        if (everPhotoAuthCheckBox4 == null) {
            return;
        }
        everPhotoAuthCheckBox4.setContentDescription(getContext().getString(R.string.__res_0x7f1114d0));
    }

    public final void setSettingRequestDone(boolean z) {
        this.isSettingRequestDone = z;
    }

    public final void setUploadPermissionChecked(boolean z) {
        this.isUploadPermissionChecked = z;
    }

    private final void initEverphotoAuthTips(TextView textView) {
        textView.setText(getClickableSpan("同意《抖音相册存储服务协议》", 2, 12, new ALambdaS848S0100000_17(this, 130)));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(0);
        ViewCompat.enableAccessibleClickableSpanSupport(textView);
    }

    public final void trySwitchOnCloudAlbum(final boolean z) throws Throwable {
        if (this.isSettingRequestDone) {
            this.isSettingRequestDone = false;
            Single.create(new SingleOnSubscribe() { // from class: X.0Ga9
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<BaseResponse> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    BaseResponse pushSettingItem = SettingServiceImpl.LIZ().setPushSettingItem("everphoto_switch", 1);
                    if (pushSettingItem == null) {
                        pushSettingItem = new BaseResponse();
                    }
                    emitter.onSuccess(pushSettingItem);
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.15bB
                @Override // io.reactivex.SingleObserver
                public final void onSubscribe(Disposable disposable) {
                    Intrinsics.checkNotNullParameter(disposable, "disposable");
                }

                @Override // io.reactivex.SingleObserver
                public final void onError(Throwable throwable) {
                    Intrinsics.checkNotNullParameter(throwable, "throwable");
                    C501180JeL.LIZ("CloudAlbumPermissionDialog handleClick onError");
                    this.a.setSettingRequestDone(true);
                    if (z) {
                        this.a.getUploadPermissionDialog().LIZJ();
                    }
                    this.a.getOnError().invoke();
                }

                @Override // io.reactivex.SingleObserver
                public final void onSuccess(BaseResponse baseResponse) {
                    Intrinsics.checkNotNullParameter(baseResponse, "baseResponse");
                    C501180JeL.LIZ("CloudAlbumPermissionDialog handleClick onSuccess");
                    this.a.setSettingRequestDone(true);
                    if (z) {
                        this.a.getUploadPermissionDialog().LIZJ();
                    }
                    this.a.dismiss();
                    this.a.getOnSuccess().invoke();
                }
            });
        }
    }

    private final void initPermissionTips(final TextView textView) throws Resources.NotFoundException {
        String mustDisplayContent = C20592815bH.LIZ().getMustDisplayContent();
        String omittedContent = C20592815bH.LIZ().getOmittedContent();
        if (TextUtils.isEmpty(mustDisplayContent)) {
            mustDisplayContent = textView.getResources().getString(R.string.__res_0x7f111525);
            Intrinsics.checkNotNullExpressionValue(mustDisplayContent, "getString(...)");
        }
        if (TextUtils.isEmpty(omittedContent)) {
            omittedContent = textView.getResources().getString(R.string.__res_0x7f111527);
            Intrinsics.checkNotNullExpressionValue(omittedContent, "getString(...)");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(mustDisplayContent);
        sb.append(omittedContent);
        final String strRelease = StringBuilderCache.release(sb);
        textView.setText(mustDisplayContent);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(textView.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1W
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(textView.getViewTreeObserver(), this);
                TextView textView2 = textView;
                textView2.setMaxLines(textView2.getLineCount());
                textView.setText(strRelease);
                String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1076990e1W.class.getName());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("predraw false ");
                sb2.append(strCheckClassName);
                Trace.beginSection(StringBuilderCache.release(sb2));
                OnPreDrawLancet.cancelCount++;
                C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("predraw false ");
                sb3.append(strCheckClassName);
                ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb3));
                if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                    OnPreDrawLancet.cancelCount = 0;
                    int i = OnPreDrawLancet.reportCount;
                    OnPreDrawLancet.reportCount = i + 1;
                    if (i % ReportExperiment.MASK_REPORT == 0) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("OnPreDrawLancet ");
                        sb4.append(strCheckClassName);
                        Ensure.ensureNotReachHere(StringBuilderCache.release(sb4));
                        FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                    }
                }
                Trace.endSection();
                return false;
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, -1);
        }
        setContentView(R.layout.__res_0x7f0d0b70);
        View viewFindViewById = findViewById(R.id.whs);
        if (viewFindViewById == null) {
            return;
        }
        C1273304ro.LIZ(this, viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.dyr);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById2, this.alphaOnTouchListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new DebounceOnClickListener() { // from class: X.15OJ
                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    this.a.dismiss();
                    this.a.getOnDenied().invoke();
                }
            });
        }
        View viewFindViewById3 = findViewById(R.id.dys);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById3, this.alphaOnTouchListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new DebounceOnClickListener() { // from class: X.15bI
                {
                    super(1000L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) throws Throwable {
                    Intrinsics.checkNotNullParameter(view, "view");
                    this.a.handleClick();
                }
            });
        }
        TextView textView = (TextView) findViewById(R.id.dy2);
        if (textView != null) {
            initPermissionTips(textView);
        }
        TextView everPhotoAuthCheckBox = getEverPhotoAuthCheckBox();
        if (everPhotoAuthCheckBox != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(everPhotoAuthCheckBox, new ACListenerS41S0100000_3(this, 365));
        }
        TextView textView2 = (TextView) findViewById(R.id.dy__res_0x7f0a1dcc);
        if (textView2 != null) {
            initEverphotoAuthTips(textView2);
        }
        final DmtTextView dmtTextView = (DmtTextView) findViewById(R.id.dy3);
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new DebounceOnClickListener() { // from class: X.15bE
                {
                    super(1000L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    String openUrl = C20592815bH.LIZ().getOpenUrl();
                    if (TextUtils.isEmpty(openUrl)) {
                        openUrl = "aweme://webview/?url=https://sf1-cdn-tos.douyinstatic.com/obj/ies-hotsoon-draft/douyin/03f14e03-6384-424e-aca5-edd0fd53905e.html?title=%E6%8A%96%E9%9F%B3%E7%9B%B8%E5%86%8C%E5%8A%9F%E8%83%BD%E8%AF%B4%E6%98%8E";
                    }
                    SmartRouter.buildRoute(dmtTextView.getContext(), openUrl).open();
                }
            });
        }
    }

    public final SpannableString getClickableSpan(String str, int i, int i2, final Function0<Unit> function0) {
        SpannableString spannableString = new SpannableString(str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan(function0, this) { // from class: X.15Kq
            public final C15ET a;
            public final /* synthetic */ CloudAlbumPermissionDialogV2 b;

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                doClick(widget);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.b.getContext(), R.color.__res_0x7f061bfd));
                ds.setUnderlineText(false);
                ds.setTypeface(Typeface.DEFAULT_BOLD);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.15ET] */
            {
                this.b = this;
                this.a = new DebounceOnClickListener() { // from class: X.15ET
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1000L);
                    }

                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view) {
                        function0.invoke();
                    }
                };
            }
        }, i, i2 + i, 33);
        return spannableString;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudAlbumPermissionDialogV2(Context context, Function0<Unit> onDenied, Function0<Unit> onSuccess, Function0<Unit> onError) {
        super(context, R.style.__res_0x7f120ccc);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(onDenied, "onDenied");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        this.onDenied = onDenied;
        this.onSuccess = onSuccess;
        this.onError = onError;
        this.alphaOnTouchListener = new ViewOnTouchListenerC1302204wT(0L);
        this.isSettingRequestDone = true;
        this.everPhotoAuthCheckBox$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 400));
        this.uploadPermissionDialog$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(this, context, 12));
    }
}
