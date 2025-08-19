package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewholder.other;

import X.C1435605ct;
import X.C1436405d1;
import X.C1836640xml;
import X.C1849320y7D;
import X.C1866710yZG;
import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel.OtherPublicGroupViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class OtherFansGroupPromptViewHolder extends C1435605ct {
    public static final /* synthetic */ int g = 0;
    public final TextView d;
    public C1836640xml e;
    public final Lazy f;

    @Override // X.C1435605ct
    public final void onAttachedToWindow() {
        Boolean boolLIZ;
        C1436405d1 c1436405d1;
        OtherPublicGroupViewModel otherPublicGroupViewModel = (OtherPublicGroupViewModel) this.f.getValue();
        if (otherPublicGroupViewModel != null) {
            C1836640xml c1836640xml = this.e;
            if (c1836640xml != null && (c1436405d1 = c1836640xml.LJIJI) != null) {
                boolLIZ = c1436405d1.LIZ();
            } else {
                boolLIZ = null;
            }
            if (otherPublicGroupViewModel.I) {
                int i = !Intrinsics.areEqual(boolLIZ, Boolean.TRUE) ? 1 : 0;
                int i2 = otherPublicGroupViewModel.x;
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJIL(i, "can_be_click");
                c1849320y7D.LJJIFFI("card_type", "notice_create_group");
                c1849320y7D.LJJIFFI("group_type", "fans");
                c1849320y7D.LJIL(i2, "show_remain_cnt");
                C1866710yZG.LJFF("show_others_group_list_notice_card", c1849320y7D.builder());
            }
            otherPublicGroupViewModel.I = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OtherFansGroupPromptViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.lai);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 305));
    }

    @Override // X.C1435605ct
    public final void h2(int i, OtherPublicGroup otherPublicGroup) {
        this.a = otherPublicGroup;
        this.b = i;
        TextView reminderButton = this.d;
        Intrinsics.checkNotNullExpressionValue(reminderButton, "reminderButton");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(reminderButton, new ACListenerS40S0100000_2(this, 2773));
        if (otherPublicGroup instanceof C1836640xml) {
            C1836640xml c1836640xml = (C1836640xml) otherPublicGroup;
            this.e = c1836640xml;
            C1436405d1 c1436405d1 = c1836640xml.LJIJI;
            if (c1436405d1 != null) {
                Boolean boolLIZIZ = c1436405d1.LIZIZ();
                Boolean bool = Boolean.TRUE;
                if (Intrinsics.areEqual(boolLIZIZ, bool)) {
                    if (Intrinsics.areEqual(c1436405d1.LIZ(), bool)) {
                        this.d.setText(ResUtilKt.getString(R.string.__res_0x7f113dbc));
                        this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.__res_0x7f060187));
                        this.d.setEnabled(false);
                    } else {
                        this.d.setText(ResUtilKt.getString(R.string.__res_0x7f113dcc));
                        this.d.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.itemView.getContext(), R.color.ConstTextInverse));
                        this.d.setEnabled(true);
                    }
                }
            }
            this.d.setTag(67108864, otherPublicGroup);
            this.d.setTag(67108865, Integer.valueOf(i));
        }
    }
}
