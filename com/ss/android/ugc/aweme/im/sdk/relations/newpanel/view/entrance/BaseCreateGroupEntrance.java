package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.view.entrance;

import X.C1839570xrU;
import X.C1840170xsS;
import X.InterfaceC1838970xqW;
import Y.ACListenerS16S0200000_2;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class BaseCreateGroupEntrance extends EnterRelationEntrance {
    public View rootView;
    public String subTitle;
    public TextView subTitleTv;
    public String title;
    public TextView titleTv;

    public void cellClick(View view, InterfaceC1838970xqW interfaceC1838970xqW) {
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public String getTitle() {
        return this.title;
    }

    public BaseCreateGroupEntrance() {
        super(null, null);
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    @Override // com.ss.android.ugc.aweme.im.service.model.EnterRelationEntrance
    public View getContentView(Context context, InterfaceC1838970xqW interfaceC1838970xqW) {
        ContactParams contactParams;
        LayoutInflater layoutInflaterFrom;
        TextView textView;
        C1839570xrU c1839570xrU;
        Activity activityLIZIZ;
        C1840170xsS pageData;
        Intrinsics.checkNotNullParameter(context, "context");
        TextView textView2 = null;
        if (interfaceC1838970xqW != null && (pageData = interfaceC1838970xqW.getPageData()) != null) {
            contactParams = pageData.LIZ.r;
        } else {
            contactParams = null;
        }
        if (contactParams == null || (c1839570xrU = contactParams.LIZ) == null || !c1839570xrU.LJ || (activityLIZIZ = IMExtensionsKt.LIZIZ(context)) == null || (layoutInflaterFrom = IMMediaAlbumLargeFontExpKt.LIZ(activityLIZIZ)) == null) {
            layoutInflaterFrom = LayoutInflater.from(context);
        }
        View viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d1696, (ViewGroup) null);
        this.rootView = viewInflate;
        if (viewInflate != null) {
            textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bp5);
        } else {
            textView = null;
        }
        this.titleTv = textView;
        View view = this.rootView;
        if (view != null) {
            textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bp4);
        }
        this.subTitleTv = textView2;
        TextView textView3 = this.titleTv;
        if (textView3 != null) {
            textView3.setText(getTitle());
        }
        if (IMExtensionsKt.isNonNullOrEmpty(getSubTitle())) {
            TextView textView4 = this.subTitleTv;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            TextView textView5 = this.subTitleTv;
            if (textView5 != null) {
                textView5.setText(getSubTitle());
            }
        } else {
            TextView textView6 = this.subTitleTv;
            if (textView6 != null) {
                textView6.setVisibility(8);
            }
        }
        View view2 = this.rootView;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS16S0200000_2(this, interfaceC1838970xqW, 719));
        }
        return this.rootView;
    }
}
