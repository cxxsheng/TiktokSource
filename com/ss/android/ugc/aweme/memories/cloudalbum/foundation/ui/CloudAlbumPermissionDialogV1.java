package com.ss.android.ugc.aweme.memories.cloudalbum.foundation.ui;

import X.C1273304ro;
import X.C20592815bH;
import X.C20593015bJ;
import X.ViewOnTouchListenerC1302204wT;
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
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleObserver;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CloudAlbumPermissionDialogV1 extends BottomSheetDialog {
    public static final C20593015bJ Companion = new Object() { // from class: X.15bJ
    };
    public final ViewOnTouchListenerC1302204wT alphaOnTouchListener;
    public boolean isSettingRequestDone;
    public final Function0<Unit> onDenied;
    public final Function0<Unit> onError;
    public final Function0<Unit> onSuccess;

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

    public final void handleClick() throws Throwable {
        Single.create(new SingleOnSubscribe() { // from class: X.0Ga8
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<BaseResponse> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                BaseResponse pushSettingItem = SettingServiceImpl.LIZ().setPushSettingItem("everphoto_switch", 1);
                if (pushSettingItem == null) {
                    pushSettingItem = new BaseResponse();
                }
                emitter.onSuccess(pushSettingItem);
            }
        }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<BaseResponse>() { // from class: X.15bC
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                Intrinsics.checkNotNullParameter(disposable, "disposable");
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                C501180JeL.LIZ("CloudAlbumPermissionDialog handleClick onError");
                this.a.setSettingRequestDone(true);
                this.a.getOnError().invoke();
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(BaseResponse baseResponse) {
                Intrinsics.checkNotNullParameter(baseResponse, "baseResponse");
                C501180JeL.LIZ("CloudAlbumPermissionDialog handleClick onSuccess");
                this.a.setSettingRequestDone(true);
                this.a.dismiss();
                this.a.getOnSuccess().invoke();
            }
        });
    }

    public final void setSettingRequestDone(boolean z) {
        this.isSettingRequestDone = z;
    }

    private final void initEverphotoAuthTips(final TextView textView) {
        SpannableString spannableString = new SpannableString("在你使用本功能时，请阅读同意并遵守《抖音相册存储服务使用须知》");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan(this) { // from class: X.15Kr
            public final C20545115Ks a;

            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                doClick(widget);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(textView.getResources(), R.color.__res_0x7f061bfd));
                ds.setUnderlineText(false);
                ds.setTypeface(Typeface.DEFAULT_BOLD);
            }

            /* JADX WARN: Type inference failed for: r0v0, types: [X.15Ks] */
            {
                this.a = new DebounceOnClickListener() { // from class: X.15Ks
                    {
                        super(1000L);
                    }

                    @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                    public final void doClick(View view) {
                        Context context = this.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C20592715bG.LIZ(context);
                    }
                };
            }
        }, 17, 31, 33);
        textView.setText(spannableString);
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setHighlightColor(0);
        ViewCompat.enableAccessibleClickableSpanSupport(textView);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(textView.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1V
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(textView.getViewTreeObserver(), this);
                TextView textView2 = textView;
                textView2.setMaxLines(textView2.getLineCount());
                textView.setText(strRelease);
                String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1076980e1V.class.getName());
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
        setContentView(R.layout.__res_0x7f0d0b6f);
        View viewFindViewById = findViewById(R.id.whs);
        if (viewFindViewById == null) {
            return;
        }
        C1273304ro.LIZ(this, viewFindViewById);
        View viewFindViewById2 = findViewById(R.id.dyr);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById2, this.alphaOnTouchListener);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new DebounceOnClickListener() { // from class: X.15OI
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
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new DebounceOnClickListener() { // from class: X.15bF
                {
                    super(1000L);
                }

                @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                public final void doClick(View view) throws Throwable {
                    Intrinsics.checkNotNullParameter(view, "view");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CloudAlbumPermissionDialog handleClick ");
                    sb.append(this.a.isSettingRequestDone());
                    C501180JeL.LIZ(StringBuilderCache.release(sb));
                    if (this.a.isSettingRequestDone()) {
                        this.a.setSettingRequestDone(false);
                        this.a.handleClick();
                    }
                }
            });
        }
        TextView textView = (TextView) findViewById(R.id.dy2);
        if (textView != null) {
            initPermissionTips(textView);
        }
        TextView textView2 = (TextView) findViewById(R.id.dy__res_0x7f0a1dcc);
        if (textView2 != null) {
            initEverphotoAuthTips(textView2);
        }
        final DmtTextView dmtTextView = (DmtTextView) findViewById(R.id.dy3);
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new DebounceOnClickListener() { // from class: X.15bD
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CloudAlbumPermissionDialogV1(Context context, Function0<Unit> onDenied, Function0<Unit> onSuccess, Function0<Unit> onError) {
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
    }
}
