package com.ss.android.ugc.aweme.im.incentive_chat.impl.recall;

import X.C0CVV;
import X.C0KA0;
import X.C1720800ulv;
import X.C1831510xeU;
import X.C1844510xzS;
import X.C1849320y7D;
import X.C1854710yFu;
import X.C1855070yGU;
import X.InterfaceC1844340xzB;
import X.InterfaceC1866720yZH;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.p027private.settings.IncentiveChatInviteRecallSettings;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.recall.IncentiveInviteRecallDialog;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.rxretrofit.ApiObserver;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IncentiveInviteRecallDialog extends BaseBottomShareDialog {
    public final String inviteeId;
    public final String inviterId;
    public ImageView ivCancel;
    public final Bundle param;
    public TextView tvBtn;
    public TextView tvDesc;
    public TextView tvTitle;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d18d0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final void setOnClickListener() {
        ImageView imageView = this.ivCancel;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS42S0100000_4(this, 352));
        }
        TextView textView = this.tvBtn;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS42S0100000_4(this, 353));
        }
    }

    private final void initCancelDrawable() {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.TextPrimary);
        Drawable drawable = AppCompatResources.getDrawable(getContext(), R.drawable.__res_0x7f082ecd);
        if (drawable == null) {
            return;
        }
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        ImageView imageView = this.ivCancel;
        if (imageView != null) {
            imageView.setImageDrawable(drawableMutate);
        }
    }

    public final void cancelInvite() {
        Observable<C1844510xzS<C0KA0>> observableLJJI;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (!NetworkUtils.isNetworkAvailable(platformAbility.getApplication().getApplicationContext())) {
            DuxToast.showToast(platformAbility.getApplication().getApplicationContext(), "当前无网络，请稍后重试", (Drawable) null);
            return;
        }
        final String string = this.param.getString("cur_relation_id", "");
        String string2 = this.param.getString("conversation_short_id", "");
        InterfaceC1844340xzB interfaceC1844340xzBLJFF = C1855070yGU.LIZIZ.LJFF();
        if (interfaceC1844340xzBLJFF != null) {
            observableLJJI = interfaceC1844340xzBLJFF.LJJI(this.inviterId, this.inviteeId, string, string2);
        } else {
            observableLJJI = null;
        }
        C1831510xeU.LIZJ(observableLJJI, new ApiObserver<C1844510xzS<C0KA0>>() { // from class: X.0yFw
            @Override // com.ss.android.ugc.rxretrofit.ApiObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                UIUtils.displayToast(this.d.getContext(), R.string.__res_0x7f114c59);
                IMLog2.LJI(e);
            }

            @Override // com.ss.android.ugc.rxretrofit.ApiObserver
            public final void LIZJ(C1844510xzS<C0KA0> c1844510xzS) {
                String strLJI;
                C1844510xzS<C0KA0> c1844510xzS2 = c1844510xzS;
                if (c1844510xzS2 != null) {
                    if (c1844510xzS2.LIZLLL()) {
                        C0KA0 c0ka0LIZ = c1844510xzS2.LIZ();
                        if (c0ka0LIZ != null) {
                            C1855070yGU.LIZIZ.LJIIIIZZ().LJJIIZ(false, c0ka0LIZ.LIZ(), c0ka0LIZ.LJFF(), c0ka0LIZ.LIZIZ(), c0ka0LIZ.LIZJ(), c0ka0LIZ.LIZLLL());
                        }
                        IncentiveInviteRecallDialog incentiveInviteRecallDialog = this.d;
                        String str = string;
                        Intrinsics.checkNotNull(str);
                        incentiveInviteRecallDialog.handleInviteCancel(str);
                        this.d.dismiss();
                        return;
                    }
                    C0KA0 c0ka0LIZ2 = c1844510xzS2.LIZ();
                    if (c0ka0LIZ2 == null || (strLJI = c0ka0LIZ2.LJI()) == null) {
                        return;
                    }
                    IncentiveInviteRecallDialog incentiveInviteRecallDialog2 = this.d;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("approveIncentive fail, message=");
                    sb.append(strLJI);
                    IMLog.i("IncentiveChatPrivateInviteViewHolder", StringBuilderCache.release(sb));
                    DuxToast.showText(incentiveInviteRecallDialog2.getContext(), strLJI);
                }
            }
        }, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        this.ivCancel = (ImageView) findViewById(R.id.mou);
        this.tvTitle = (TextView) findViewById(R.id.tv_title);
        this.tvDesc = (TextView) findViewById(R.id.tv_desc);
        this.tvBtn = (TextView) findViewById(R.id._1s__res_0x7f0ab4ca);
        initCancelDrawable();
        C1854710yFu c1854710yFu = (C1854710yFu) IncentiveChatInviteRecallSettings.LIZIZ.getValue();
        TextView textView = this.tvTitle;
        if (textView != null) {
            String strLIZJ = c1854710yFu.LIZJ();
            if (strLIZJ == null) {
                strLIZJ = getContext().getString(R.string.__res_0x7f113bf2);
                Intrinsics.checkNotNullExpressionValue(strLIZJ, "getString(...)");
            }
            textView.setText(strLIZJ);
        }
        TextView textView2 = this.tvDesc;
        if (textView2 != null) {
            String strLIZIZ = c1854710yFu.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = getContext().getString(R.string.__res_0x7f1142ac);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getString(...)");
            }
            textView2.setText(strLIZIZ);
        }
        TextView textView3 = this.tvBtn;
        if (textView3 != null) {
            String strLIZ = c1854710yFu.LIZ();
            if (strLIZ == null) {
                strLIZ = getContext().getString(R.string.__res_0x7f113bf1);
                Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
            }
            textView3.setText(strLIZ);
        }
        C1720800ulv.LIZIZ(this.ivCancel);
        C1720800ulv.LIZIZ(this.tvBtn);
        setOnClickListener();
        String str = this.inviterId;
        String str2 = this.inviteeId;
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
        C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
        c1849320y7DLJI.LJJIFFI("enter_from", "private_chat");
        if (str == null) {
            str = "";
        }
        c1849320y7DLJI.LJJIFFI("from_user_id", str);
        if (str2 == null) {
            str2 = "";
        }
        c1849320y7DLJI.LJJIFFI("to_user_id", str2);
        mobEvent.onEventV3("invite_chat_cancel_show", c1849320y7DLJI.builder());
    }

    public final void handleInviteCancel(String str) {
        EventBusWrapper.post(new C0CVV(str));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IncentiveInviteRecallDialog(Context context, int i, Bundle param) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        this.inviterId = param.getString("current_uid", "");
        this.inviteeId = param.getString("opposite_uid", "");
    }
}
