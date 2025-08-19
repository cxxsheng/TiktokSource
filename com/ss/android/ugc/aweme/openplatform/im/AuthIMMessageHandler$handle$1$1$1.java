package com.ss.android.ugc.aweme.openplatform.im;

import X.C0LK4;
import X.C0LK7;
import X.C407970FsO;
import X.C535900KtF;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS49S0100000_12;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.avatar.DuxAvatar;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.DuxCircleImageView;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.button.MaterialButton;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.openplatform.im.AuthIMMessageHandler;
import com.ss.android.ugc.aweme.openplatform.ui.AuthLoadingDialog;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS57S1000000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.openplatform.im.AuthIMMessageHandler$handle$1$1$1", f = "AuthIMMessageHandler.kt", i = {}, l = {151}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class AuthIMMessageHandler$handle$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ C0LK4 $it;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ AuthIMMessageHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AuthIMMessageHandler$handle$1$1$1(AuthIMMessageHandler authIMMessageHandler, FragmentActivity fragmentActivity, C0LK4 c0lk4, Continuation<? super AuthIMMessageHandler$handle$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = authIMMessageHandler;
        this.$activity = fragmentActivity;
        this.$it = c0lk4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        AuthIMMessageHandler$handle$1$1$1 authIMMessageHandler$handle$1$1$1 = new AuthIMMessageHandler$handle$1$1$1(this.this$0, this.$activity, this.$it, continuation);
        authIMMessageHandler$handle$1$1$1.L$0 = obj;
        return authIMMessageHandler$handle$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objAwait = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objAwait);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objAwait);
            Deferred deferredAsync$default = BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.L$0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AuthIMMessageHandler$handle$1$1$1$imAuthCheckResponse$1(this.this$0, null), 2, null);
            this.label = 1;
            objAwait = deferredAsync$default.await(this);
            if (objAwait == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0LK7 c0lk7 = (C0LK7) objAwait;
        final AuthIMMessageHandler authIMMessageHandler = this.this$0;
        authIMMessageHandler.LJIIIIZZ = c0lk7;
        String str = "";
        if (c0lk7.LIZ != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imAuthCheckResponse statusCode=");
            sb.append(c0lk7.LIZ);
            sb.append(" msg=");
            sb.append(c0lk7.LIZIZ);
            C535900KtF.LIZJ("AuthIMMessageHandler", StringBuilderCache.release(sb), null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("expireTime", c0lk7.LJII);
            AuthIMMessageHandler authIMMessageHandler2 = this.this$0;
            int i2 = c0lk7.LIZ;
            String str2 = c0lk7.LIZIZ;
            if (str2 != null) {
                str = str2;
            }
            authIMMessageHandler2.LIZJ(str, i2, jSONObject, false);
            return Unit.INSTANCE;
        }
        FragmentActivity fragmentActivity = this.$activity;
        authIMMessageHandler.getClass();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(fragmentActivity), R.layout.__res_0x7f0d273d, null, false);
        final DuxAvatar duxAvatar = (DuxAvatar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.len);
        duxAvatar.setAvatarSize(DuxAvatar.AvatarSize.DP_56);
        final int iDip2Px = (int) UIUtils.dip2Px(fragmentActivity, 16.0f);
        Map<String, String> mapLIZ = C407970FsO.LIZ().LIZ();
        String str3 = c0lk7.LJIIIIZZ;
        if (str3 == null) {
            str3 = "red";
        }
        String str4 = mapLIZ.get(str3);
        if (str4 == null) {
            str4 = "";
        }
        Lighten.load(str4).loadBitmap(new DummyImageLoadListener() { // from class: X.0Vho
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                if (bitmap != null) {
                    DuxCircleImageView logoImageView = duxAvatar.getLogoImageView();
                    int i3 = iDip2Px;
                    logoImageView.setBorderWidth(0);
                    logoImageView.getLayoutParams().width = i3;
                    logoImageView.getLayoutParams().height = i3;
                    duxAvatar.getLogoImageView().setImageBitmap(bitmap);
                    ViewExtensionsKt.LJIIIIZZ(duxAvatar.c);
                }
            }
        });
        String str5 = c0lk7.LIZJ;
        if (str5 != null) {
            Lighten.load((Object) str5).loadBitmap(new DummyImageLoadListener() { // from class: X.0Vhn
                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onFailed(Throwable th) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                public final void onCompleted(Bitmap bitmap) {
                    if (bitmap != null) {
                        duxAvatar.setAvatar(bitmap);
                    }
                }
            });
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.leo);
        String str6 = c0lk7.LIZLLL;
        if (str6 == null) {
            str6 = "";
        }
        textView.setText(str6);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dv6);
        String str7 = c0lk7.LJ;
        if (str7 != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) str7);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.cornersRadius(UIUtils.dip2Px(imageView.getContext(), 4.0f));
            builderNewBuilder.LIZIZ = UIUtils.dip2Px(imageView.getContext(), 0.5f);
            builderNewBuilder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823");
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.intoImageView(imageView);
            lightenImageRequestBuilderLoad.callerId("open_platform");
            lightenImageRequestBuilderLoad.display();
        }
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.dv7);
        String str8 = c0lk7.LJFF;
        if (str8 != null) {
            str = str8;
        }
        textView2.setText(str);
        MaterialButton materialButton = (MaterialButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vuj);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(materialButton, new ACListenerS43S0100000_6(authIMMessageHandler, 538));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.c_b), new ACListenerS49S0100000_12(authIMMessageHandler, 41));
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823");
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.k4r)).setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.k4q)).setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        materialButton.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        materialButton.setStrokeColor(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80161823")));
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivity, null, null, false, false, 30, null);
        basicPanelDefaultHeader.switchToBlackIconStyle();
        BasicPanelDefaultHeader.setTitle$default(basicPanelDefaultHeader, "", null, null, 6, null);
        basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS43S0100000_6(authIMMessageHandler, 539));
        builder.header(basicPanelDefaultHeader);
        builder.allowHeaderFloating(true);
        builder.content(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        builder.isExpandable(false);
        builder.adaptNavBarColor(true, 0);
        builder.autoSwitchDayNight(false);
        builder.onCancelListener(new DialogInterface.OnCancelListener() { // from class: X.0BGN
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                authIMMessageHandler.LIZJ("cancel", 20034, null, false);
                AuthIMMessageHandler authIMMessageHandler3 = authIMMessageHandler;
                authIMMessageHandler3.getClass();
                authIMMessageHandler3.LIZIZ("aweme_im_auth_push_click", new ALambdaS57S1000000_6("close", 15));
            }
        });
        DuxBasicPanel duxBasicPanelBuild = builder.build();
        if (!this.$it.isAdded()) {
            C535900KtF.LIZJ("AuthIMMessageHandler", "OpenContainerFragment is not add", null);
            this.this$0.LIZJ("Unknown", 20001, null, false);
            return Unit.INSTANCE;
        }
        FragmentTransaction fragmentTransactionBeginTransaction = this.$it.getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction.add(duxBasicPanelBuild, "DuxBasicPanel");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        C0LK4 c0lk4 = this.$it;
        AuthLoadingDialog authLoadingDialog = c0lk4.d;
        if (authLoadingDialog != null) {
            authLoadingDialog.dismissAllowingStateLoss();
            c0lk4.d = null;
        }
        this.this$0.LIZIZ("aweme_im_auth_push_show", null);
        return Unit.INSTANCE;
    }
}
