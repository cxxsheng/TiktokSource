package com.ss.android.ugc.aweme.feed.quick.fragment;

import X.InterfaceC826840WOx;
import Y.ACListenerS57S0100000_20;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.bottombar.helper.FeedBottomArticleBarHelper;
import com.ss.android.ugc.aweme.feed.quick.fragment.FeedBottomRadicalAskDialogV2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class FeedBottomRadicalAskDialogV2 extends FeedBottomArticleAskDialog {
    public String barType;
    public InterfaceC826840WOx dialogCallback;

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.FeedBottomArticleAskDialog
    public int getLayoutId() {
        return R.layout.__res_0x7f0d07e6;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.FeedBottomArticleAskDialog
    public void setOnCancelListener() {
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, new DialogInterface.OnCancelListener() { // from class: X.0WOw
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                InterfaceC826840WOx interfaceC826840WOx = this.a.dialogCallback;
                if (interfaceC826840WOx != null) {
                    interfaceC826840WOx.onCancel();
                }
                FeedBottomRadicalAskDialogV2 feedBottomRadicalAskDialogV2 = this.a;
                FeedBottomArticleBarHelper.LIZ.getClass();
                feedBottomRadicalAskDialogV2.reportShowOrClick(true, "NOT_CHOOSE_DEFAULT_IN_AWEME", false);
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.FeedBottomArticleAskDialog
    public void initView() {
        TextView textView = (TextView) findViewById(R.id.vgk);
        RemoteImageView remoteImageView = null;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS57S0100000_20(this, 106));
        } else {
            textView = null;
        }
        setReadInAweme(textView);
        TextView textView2 = (TextView) findViewById(R.id.vgl);
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS57S0100000_20(this, 107));
        } else {
            textView2 = null;
        }
        setReadInToutiao(textView2);
        InterfaceC826840WOx interfaceC826840WOx = this.dialogCallback;
        if (interfaceC826840WOx != null) {
            TextView textView3 = (TextView) findViewById(R.id.title);
            if (textView3 != null) {
                textView3.setText(interfaceC826840WOx.LIZIZ().LIZ);
            } else {
                textView3 = null;
            }
            setTitle(textView3);
            TextView textView4 = (TextView) findViewById(R.id.uvg);
            if (textView4 != null) {
                textView4.setText(interfaceC826840WOx.LIZIZ().LIZIZ);
            } else {
                textView4 = null;
            }
            setSubTitle(textView4);
            TextView textView5 = (TextView) findViewById(R.id.vgl);
            if (textView5 != null) {
                textView5.setText(interfaceC826840WOx.LIZIZ().LIZJ);
            } else {
                textView5 = null;
            }
            setReadInToutiao(textView5);
            RemoteImageView remoteImageView2 = (RemoteImageView) findViewById(R.id.kl__res_0x7f0a4802);
            if (remoteImageView2 != null) {
                remoteImageView2.setImageURI(Uri.parse(interfaceC826840WOx.LIZIZ().LIZLLL));
                remoteImageView = remoteImageView2;
            }
            setHeaderPic(remoteImageView);
        }
    }

    public final void setBarType(String str) {
        this.barType = str;
    }

    public final void setCallback(InterfaceC826840WOx callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.dialogCallback = callback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FeedBottomRadicalAskDialogV2(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.fragment.FeedBottomArticleAskDialog
    public JSONObject getJumpOffAlertEvent(boolean z, String readScene, boolean z2) throws JSONException {
        Intrinsics.checkNotNullParameter(readScene, "readScene");
        JSONObject jumpOffAlertEvent = super.getJumpOffAlertEvent(z, readScene, z2);
        jumpOffAlertEvent.put("bar_type", this.barType);
        return jumpOffAlertEvent;
    }
}
