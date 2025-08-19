package com.ss.android.ugc.aweme.feed.visual_speech.utils;

import Y.ACListenerS40S0100000_2;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.visual_speech.repo.VisualSpeechDatabase;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes23.dex */
public final class VisualSpeechMiscHelper {
    public static final VisualSpeechMiscHelper LIZ = new VisualSpeechMiscHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS298S0000000_2.get$arr$(124));

    public static boolean LIZ(Aweme aweme) {
        String authorUid;
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (!iAccountUserServiceUserService.isLogin()) {
            return false;
        }
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        return Intrinsics.areEqual(authorUid, iAccountUserServiceUserService.getCurUserId());
    }

    @JvmStatic
    public static final void LIZJ(View view, Function1<? super ViewGroup.LayoutParams, Boolean> params) {
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(params, "params");
        if (view != null && (layoutParams = view.getLayoutParams()) != null && params.invoke(layoutParams).booleanValue()) {
            view.requestLayout();
        }
    }

    @JvmStatic
    public static final void updateMarginLayoutParams(View view, Function1<? super ViewGroup.MarginLayoutParams, Boolean> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && layoutParams != null && params.invoke(layoutParams).booleanValue()) {
            view.requestLayout();
        }
    }

    /* JADX WARN: Type inference failed for: r2v3, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel] */
    public static void LIZIZ(FragmentActivity fragmentActivity, Aweme aweme, boolean z) {
        if (fragmentActivity == null) {
            return;
        }
        if (!z) {
            if (!LIZ(aweme)) {
                return;
            }
            Lazy lazy = VisualSpeechDatabase.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("show_compliance_");
            sb.append(AccountProxyService.userService().getCurUserId());
            if (((Keva) VisualSpeechDatabase.LIZ.getValue()).getBoolean(StringBuilderCache.release(sb), false)) {
                return;
            }
        }
        Lazy lazy2 = VisualSpeechDatabase.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("show_compliance_");
        sb2.append(AccountProxyService.userService().getCurUserId());
        ((Keva) VisualSpeechDatabase.LIZ.getValue()).storeBoolean(StringBuilderCache.release(sb2), true);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(fragmentActivity, 0);
        duxInfoPanelView.setTitle("视频文稿");
        duxInfoPanelView.setDesc("我们为你的作品提供视频文稿功能（仅支持普通话），观看用户可阅读、播放和复制视频文稿。\n如你不同意使用该功能，你可以在「个人页-作品-权限设置-高级设置-作品支持视频文稿」随时关闭本功能，关闭对单个作品有效。");
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxInfoPanelView, R.id.tv_desc)).setGravity(8388611);
        DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(fragmentActivity, DuxInfoPanelSingleBtnActionView.Style.SECONDARY);
        duxInfoPanelSingleBtnActionView.setBtnText("知道了");
        duxInfoPanelSingleBtnActionView.setBtnOnClickListener(new ACListenerS40S0100000_2(objectRef, 2165));
        duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
        float f = 24;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxInfoPanelView, R.id.content_container).setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        ImageView topImgView = duxInfoPanelView.getTopImgView();
        updateMarginLayoutParams(topImgView, AFLambdaS353S0000000_1.get$arr$(281));
        topImgView.setImageResource(R.drawable.__res_0x7f0815df);
        builder.content(duxInfoPanelView);
        builder.allowHeaderFloating(true);
        BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(fragmentActivity, new ACListenerS40S0100000_2(objectRef, 2166), null, false, false, 28, null);
        basicPanelDefaultHeader.switchToBlackIconStyle();
        builder.header(basicPanelDefaultHeader);
        ?? Build = builder.build();
        objectRef.element = Build;
        Build.show(fragmentActivity.getSupportFragmentManager(), "");
    }
}
