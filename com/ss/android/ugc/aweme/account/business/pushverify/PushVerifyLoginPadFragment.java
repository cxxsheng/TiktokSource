package com.ss.android.ugc.aweme.account.business.pushverify;

import X.C0VJG;
import X.C0VJJ;
import X.C0VJL;
import X.C564520LyJ;
import X.C793420Uxd;
import X.C793650Uy0;
import X.InterfaceC1654706Te;
import Y.AActionS583S0100000_19;
import Y.ACListenerS41S0100000_3;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.Scene;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.network.NetworkHelper;
import com.ss.android.ugc.aweme.account.business.ui.AccountActionState;
import com.ss.android.ugc.aweme.account.business.ui.AccountHeaderView;
import com.ss.android.ugc.aweme.account.business.ui.DuxAccountActionButton;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.internal.subscribers.LambdaSubscriber;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS10S0000100_1;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class PushVerifyLoginPadFragment extends BaseAccountFlowFragment implements C0VJL {
    public PushVerifyViewModel M;
    public InterfaceC1654706Te N;
    public LambdaSubscriber Q;
    public int R;
    public Map<Integer, View> L = new LinkedHashMap();

    /* renamed from: O, reason: collision with root package name */
    public String f8435O = "";
    public String P = "";

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String getFragmentName() {
        return "PushVerifyLoginPadFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final int getLayout() {
        return R.layout.__res_0x7f0d0381;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/account/business/pushverify/PushVerifyLoginPadFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PushVerifyLoginPadFragment";
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void _$_clearFindViewByIdCache() {
        this.L.clear();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final String VV() {
        return String.valueOf(Step.PUSH_VERIFY.getValue());
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        ZV();
        EventBusWrapper.unregister(this);
    }

    public final void ZV() {
        LambdaSubscriber lambdaSubscriber = this.Q;
        if (lambdaSubscriber != null) {
            lambdaSubscriber.dispose();
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.u97);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setEnabled(true);
        }
        DuxAccountActionButton duxAccountActionButton2 = (DuxAccountActionButton) _$_findCachedViewById(R.id.u97);
        if (duxAccountActionButton2 != null) {
            duxAccountActionButton2.setState(AccountActionState.NORMAL);
        }
        PushVerifyViewModel pushVerifyViewModel = this.M;
        if (pushVerifyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pushVerifyViewModel");
            pushVerifyViewModel = null;
        }
        pushVerifyViewModel.g = false;
    }

    public final void YV() {
        String str;
        PushVerifyViewModel pushVerifyViewModel = this.M;
        BaseAccountFlowFragment fragment = null;
        if (pushVerifyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pushVerifyViewModel");
            pushVerifyViewModel = null;
        }
        String str2 = pushVerifyViewModel.e;
        if (str2 != null && str2.length() != 0 && (str = pushVerifyViewModel.f) != null && str.length() != 0) {
            pushVerifyViewModel.g = true;
            BaseAccountFlowFragment baseAccountFlowFragment = pushVerifyViewModel.a;
            if (baseAccountFlowFragment == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFragment");
            } else {
                fragment = baseAccountFlowFragment;
            }
            String verifyTicket = pushVerifyViewModel.f;
            Intrinsics.checkNotNull(verifyTicket);
            String secUid = pushVerifyViewModel.e;
            Intrinsics.checkNotNull(secUid);
            Scene scene = Scene.LOGIN;
            Step step = Step.PUSH_VERIFY;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
            Intrinsics.checkNotNullParameter(secUid, "secUid");
            Intrinsics.checkNotNullParameter(scene, "scene");
            Intrinsics.checkNotNullParameter(step, "step");
            NetworkHelper.LJJIII(fragment, new C793420Uxd(fragment, scene, step, MapsKt__MapsKt.mapOf(TuplesKt.to("aid", String.valueOf(AppContextManager.INSTANCE.getAppId())), TuplesKt.to("sec_user_id", secUid), TuplesKt.to("verify_ticket", verifyTicket)))).doOnSuccess(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(pushVerifyViewModel, 277), 85)).LJIIL();
        }
        DuxAccountActionButton duxAccountActionButton = (DuxAccountActionButton) _$_findCachedViewById(R.id.u97);
        if (duxAccountActionButton != null) {
            duxAccountActionButton.setEnabled(false);
        }
        long clickRetryPeriod = ((PushConfigData) AccountPushVerifySettings.LIZIZ.getValue()).getClickRetryPeriod();
        this.Q = (LambdaSubscriber) Flowable.LJIJJLI(0L, clickRetryPeriod, 1L, TimeUnit.SECONDS).map(new AFunctionS452S0100000_19((Function1) new ALambdaS10S0000100_1(clickRetryPeriod, 7), 7)).observeOn(AndroidSchedulers.mainThread()).LJIIL(new AConsumerS106S0100000_19((Function1) new ALambdaS890S0100000_6(this, 668), 84)).LJIIJ(new AActionS583S0100000_19(this, 83)).LJJIIZI();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final void showErrorToast(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        FragmentActivity activity = getActivity();
        if (activity != null && message.length() > 0) {
            DuxToast.showText(activity, message);
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final View _$_findCachedViewById(int i) {
        if (this.L == null) {
            this.L = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.L.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.L.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onHandleUserConfirmResult(C0VJJ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZIZ, "success")) {
            if (TextUtils.equals(event.LIZ, "true")) {
                Pm(PushVerifyStatus.ALLOWED);
                return;
            } else {
                Pm(PushVerifyStatus.REJECTED);
                return;
            }
        }
        Pm(PushVerifyStatus.FAILED);
    }

    @Override // X.C0VJL
    public final void Pm(PushVerifyStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        int i = C0VJG.LIZ[status.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        DuxToast.showText(activity, "登录失败，请选择其他方式进行登录");
                    }
                    InterfaceC1654706Te interfaceC1654706Te = this.N;
                    if (interfaceC1654706Te != null) {
                        interfaceC1654706Te.onFailed();
                        return;
                    }
                    return;
                }
                ZV();
                return;
            }
            ZV();
            FragmentActivity activity2 = getActivity();
            if (activity2 == null) {
                return;
            }
            DuxToast.showText(activity2, "手机端未完成确认，请重新申请登录");
            return;
        }
        InterfaceC1654706Te interfaceC1654706Te2 = this.N;
        if (interfaceC1654706Te2 == null) {
            return;
        }
        interfaceC1654706Te2.onSuccess();
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        String string2;
        String string3;
        String string4;
        super.onCreate(bundle);
        EventBusWrapper.register(this);
        this.M = (PushVerifyViewModel) ViewModelProviders.of(this).get(PushVerifyViewModel.class);
        Bundle arguments = getArguments();
        String str = "";
        if (arguments == null || (string = arguments.getString("sec_user_id")) == null) {
            string = "";
        }
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (string2 = arguments2.getString("verify_ticket")) == null) {
            string2 = "";
        }
        PushVerifyViewModel pushVerifyViewModel = this.M;
        if (pushVerifyViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pushVerifyViewModel");
            pushVerifyViewModel = null;
        }
        pushVerifyViewModel.getClass();
        pushVerifyViewModel.a = this;
        pushVerifyViewModel.b = this;
        pushVerifyViewModel.e = string;
        pushVerifyViewModel.f = string2;
        Bundle arguments3 = getArguments();
        if (arguments3 == null || (string3 = arguments3.getString("user_avatar_url")) == null) {
            string3 = "";
        }
        this.f8435O = string3;
        Bundle arguments4 = getArguments();
        if (arguments4 != null && (string4 = arguments4.getString("user_nickname")) != null) {
            str = string4;
        }
        this.P = str;
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        if (getContext() != null) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.user_name);
            if (textView != null) {
                textView.setText(this.P);
            }
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(this.f8435O);
            lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
            lightenImageRequestBuilderLoad.into((ISmartImageView) _$_findCachedViewById(R.id.avatar));
            lightenImageRequestBuilderLoad.LJIJI = R.drawable.ic_img_signin_defaultavatar;
            lightenImageRequestBuilderLoad.placeholder(R.drawable.__res_0x7f080a52);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            builderNewBuilder.roundAsCircle(true);
            builderNewBuilder.LIZIZ = 1.0f;
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            builderNewBuilder.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0603eb);
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.callerId("PushVerifyLoginPadFragment");
            lightenImageRequestBuilderLoad.display(new DummyImageDisplayListener() { // from class: X.0VJE
                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onComplete(Uri uri, View view2, ImageInfo imageInfo, Animatable animatable) {
                }

                @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
                public final void onFailed(Uri uri, View view2, Throwable th) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("load avatar failed, url: ");
                    sb.append(uri);
                    sb.append(", error: ");
                    sb.append(th);
                    AccountLog.LIZJ("PushVerifyLoginPadFragment", StringBuilderCache.release(sb));
                }
            });
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.u9__res_0x7f0a8b34);
            if (textView2 != null) {
                textView2.setText(((PushConfigData) AccountPushVerifySettings.LIZIZ.getValue()).getHitContent());
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.u97);
            if (view_$_findCachedViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS43S0100000_6(this, 398));
            }
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) "没有收到通知？选择其他方式登录", "选择其他方式登录", 0, false, 6, (Object) null);
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            final int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06093c);
            Spannable spannableNewSpannable = Spannable.Factory.getInstance().newSpannable("没有收到通知？选择其他方式登录");
            spannableNewSpannable.setSpan(new ClickableSpan() { // from class: X.0VJH
                @Override // android.text.style.ClickableSpan
                public final void onClick(View widget) {
                    Intrinsics.checkNotNullParameter(widget, "widget");
                    if (widget instanceof TextView) {
                        TextView textView3 = (TextView) widget;
                        if (textView3.getHighlightColor() != 0) {
                            textView3.setHighlightColor(0);
                        }
                    }
                }

                @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                public final void updateDrawState(TextPaint ds) {
                    Intrinsics.checkNotNullParameter(ds, "ds");
                    super.updateDrawState(ds);
                    ds.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    ds.setUnderlineText(false);
                }
            }, iIndexOf$default, iIndexOf$default + 8, 33);
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.u98);
            if (view_$_findCachedViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS41S0100000_3(this, 277));
            }
            C564520LyJ.LIZ(_$_findCachedViewById(R.id.u98));
            TextView textView3 = (TextView) _$_findCachedViewById(R.id.u98);
            if (textView3 != null) {
                textView3.setText(spannableNewSpannable);
            }
            TextView textView4 = (TextView) _$_findCachedViewById(R.id.u98);
            if (textView4 != null) {
                textView4.setHighlightColor(0);
            }
            TextView textView5 = (TextView) _$_findCachedViewById(R.id.u98);
            if (textView5 != null) {
                textView5.setMovementMethod(LinkMovementMethod.getInstance());
            }
            AccountHeaderView accountHeaderView = this.A;
            if (accountHeaderView != null) {
                accountHeaderView.setInterceptLeftClick(new ALambdaS850S0100000_19(this, 309));
            }
            YV();
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("params_for_special", "uc_login");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("push_login_verify_waits_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.pushverify.PushVerifyLoginPadFragment", "com.ss.android.ugc.aweme.account.business.pushverify.PushVerifyLoginPadFragment", "initViews", "()V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment
    public final boolean onInterceptError(int i, String errorMsg, Scene scene, Step step, JSONObject extra) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(step, "step");
        Intrinsics.checkNotNullParameter(extra, "extra");
        ZV();
        if (i != -1005) {
            if (i != 1066) {
                InterfaceC1654706Te interfaceC1654706Te = this.N;
                if (interfaceC1654706Te != null) {
                    interfaceC1654706Te.onFailed();
                    return true;
                }
                return true;
            }
            FragmentActivity activity = getActivity();
            if (activity != null) {
                DuxToast.showText(activity, "登录失败，请选择其他方式进行登录");
            }
            InterfaceC1654706Te interfaceC1654706Te2 = this.N;
            if (interfaceC1654706Te2 == null) {
                return true;
            }
            interfaceC1654706Te2.onFailed();
            return true;
        }
        FragmentActivity activity2 = getActivity();
        if (activity2 == null) {
            return true;
        }
        DuxToast.showText(activity2, "网络环境差，请您重新登录");
        return true;
    }
}
