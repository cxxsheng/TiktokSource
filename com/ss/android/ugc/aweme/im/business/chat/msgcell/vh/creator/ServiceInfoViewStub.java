package com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.creator;

import X.C1866710yZG;
import Y.ACListenerS29S1100000_2;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewStub;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.views.MaxLinesEllipsizeEndTextView;
import com.ss.android.ugc.exview.ExViewStub;
import kotlin.jvm.internal.ALambdaS197S1100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ServiceInfoViewStub extends ExViewStub {
    public MaxLinesEllipsizeEndTextView a;
    public Long b;
    public String c;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1c12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ServiceInfoViewStub(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.a = (MaxLinesEllipsizeEndTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tv_desc);
    }

    public final void LIZLLL(String str) {
        C1866710yZG.onEventV3("im_c2b_brandinfo_button_click");
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView = this.a;
        if (maxLinesEllipsizeEndTextView != null) {
            maxLinesEllipsizeEndTextView.LJJIIJZLJL(UserPublishActiveness.INVALID_VALUE);
        }
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView2 = this.a;
        if (maxLinesEllipsizeEndTextView2 != null) {
            maxLinesEllipsizeEndTextView2.setUseMeasureWidth(true);
        }
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView3 = this.a;
        if (maxLinesEllipsizeEndTextView3 != null) {
            maxLinesEllipsizeEndTextView3.setFixLastLineSpanPos(true);
        }
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView4 = this.a;
        if (maxLinesEllipsizeEndTextView4 != null) {
            maxLinesEllipsizeEndTextView4.setText(str);
        }
    }

    public final void LIZJ(long j, String str) {
        if (TextUtils.isEmpty(str)) {
            setVisibility(8);
            return;
        }
        setVisibility(0);
        Long l = this.b;
        if (l != null && l.longValue() == j && Intrinsics.areEqual(this.c, str)) {
            return;
        }
        this.b = Long.valueOf(j);
        this.c = str;
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView = this.a;
        if (maxLinesEllipsizeEndTextView != null) {
            maxLinesEllipsizeEndTextView.LJJIIJZLJL(2);
        }
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView2 = this.a;
        if (maxLinesEllipsizeEndTextView2 != null) {
            maxLinesEllipsizeEndTextView2.setUseMeasureWidth(true);
        }
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView3 = this.a;
        if (maxLinesEllipsizeEndTextView3 != null) {
            maxLinesEllipsizeEndTextView3.setFixLastLineSpanPos(true);
        }
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView4 = this.a;
        if (maxLinesEllipsizeEndTextView4 != null) {
            maxLinesEllipsizeEndTextView4.setEndText("...更多");
        }
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView5 = this.a;
        if (maxLinesEllipsizeEndTextView5 != null) {
            maxLinesEllipsizeEndTextView5.setEndClickableColor(R.color.__res_0x7f060187);
        }
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView6 = this.a;
        if (maxLinesEllipsizeEndTextView6 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(maxLinesEllipsizeEndTextView6, new ACListenerS29S1100000_2(this, str, 23));
        }
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView7 = this.a;
        if (maxLinesEllipsizeEndTextView7 != null) {
            maxLinesEllipsizeEndTextView7.setClickEndTextCallBack(new ALambdaS197S1100000_21(this, str, 13));
        }
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView8 = this.a;
        if (maxLinesEllipsizeEndTextView8 != null) {
            maxLinesEllipsizeEndTextView8.setText(str);
        }
        MaxLinesEllipsizeEndTextView maxLinesEllipsizeEndTextView9 = this.a;
        if (maxLinesEllipsizeEndTextView9 != null) {
            maxLinesEllipsizeEndTextView9.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }
}
