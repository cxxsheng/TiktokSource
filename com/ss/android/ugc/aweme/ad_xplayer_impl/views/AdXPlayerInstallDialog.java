package com.ss.android.ugc.aweme.ad_xplayer_impl.views;

import X.C05KJ;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import com.GlobalProxyLancet;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class AdXPlayerInstallDialog extends AppCompatDialog {
    public final C05KJ contentModel;
    public final int orientation;

    private final void initView() {
        int i;
        ((SimpleDraweeView) findViewById(R.id._5c4_res_0x7f0acb76)).setImageURI(this.contentModel.LIZ);
        TextView textView = (TextView) findViewById(R.id._5c8_res_0x7f0acb7a);
        String str = this.contentModel.LIZIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        textView.setText(str);
        TextView textView2 = (TextView) findViewById(R.id._5c3_res_0x7f0acb75);
        String str3 = this.contentModel.LIZJ;
        if (str3 == null) {
            str3 = "";
        }
        textView2.setText(str3);
        TextView textView3 = (TextView) findViewById(R.id._5c7_res_0x7f0acb79);
        String str4 = this.contentModel.LIZLLL;
        if (str4 == null) {
            str4 = "";
        }
        textView3.setText(str4);
        TextView textView4 = (TextView) findViewById(R.id._5c5_res_0x7f0acb77);
        String str5 = this.contentModel.LJ;
        if (str5 == null) {
            str5 = "";
        }
        textView4.setText(str5);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS40S0100000_2(this, 1397));
        TextView textView5 = (TextView) findViewById(R.id._5c6_res_0x7f0acb78);
        String str6 = this.contentModel.LJFF;
        if (str6 != null) {
            str2 = str6;
        }
        textView5.setText(str2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS40S0100000_2(this, 1398));
        ImageView imageView = (ImageView) findViewById(R.id._5cx_res_0x7f0acb6f);
        if (this.contentModel.LJI) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1399));
        View viewFindViewById = findViewById(R.id._5cy_res_0x7f0acb70);
        if (this.orientation == 1) {
            viewFindViewById.setRotation(90.0f);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        setContentView(R.layout.__res_0x7f0d01d8);
        initView();
        setCancelable(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdXPlayerInstallDialog(Context context, int i, C05KJ contentModel) {
        super(context, R.style.__res_0x7f1205e1);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(contentModel, "contentModel");
        this.orientation = i;
        this.contentModel = contentModel;
    }
}
