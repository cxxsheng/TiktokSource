package com.ss.android.ugc.aweme.homepage.commonsubscribe.presenter.impl;

import X.C0FUE;
import X.C0FUP;
import X.C0FUQ;
import X.C0FUV;
import X.C390130FBg;
import X.C394760FTb;
import X.C395020FUb;
import Y.ACListenerS21S0200000_8;
import Y.ACListenerS45S0100000_8;
import android.view.View;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribePop;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTask;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ui.view.CommonSubscribeSubcategoryChannelView;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS481S0200000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class NoticeXPopPanelPresenter extends C0FUP {
    public boolean LIZJ;
    public CommonSubscribeSubcategoryChannelView LIZLLL;
    public DuxButton LJ;
    public DuxButton LJFF;

    @Override // X.C0FUP
    public final int LIZ() {
        return R.layout.__res_0x7f0d154d;
    }

    public final void LIZJ() {
        CommonSubscribePanelTask commonSubscribePanelTask;
        CommonSubscribePanelTask commonSubscribePanelTask2 = this.LIZIZ.LIZJ;
        if ((commonSubscribePanelTask2 != null && !commonSubscribePanelTask2.LIZIZ()) || ((commonSubscribePanelTask = this.LIZIZ.LIZJ) != null && commonSubscribePanelTask.LIZJ())) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this.LIZ.LIZ(), this.LIZ.LIZ().getString(R.string.__res_0x7f111d78), null, null, 0, true, null, false, 220, null);
        }
    }

    public final void LIZLLL(C390130FBg c390130FBg) {
        CommonSubscribePanelTask commonSubscribePanelTask;
        CommonSubscribePanelTask commonSubscribePanelTask2 = this.LIZIZ.LIZJ;
        boolean z = true;
        if ((commonSubscribePanelTask2 == null || commonSubscribePanelTask2.LIZIZ()) && ((commonSubscribePanelTask = this.LIZIZ.LIZJ) == null || !commonSubscribePanelTask.LIZJ())) {
            z = false;
        }
        this.LIZ.LIZJ().Yk1().setValue(c390130FBg);
        this.LIZ.LIZJ().Zk1().setValue("click_positive_btn");
        if (!z) {
            return;
        }
        DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this.LIZ.LIZ(), this.LIZ.LIZ().getString(R.string.__res_0x7f111d83), null, null, 0, true, null, false, 220, null);
    }

    @Override // X.C0FUP
    public final void LIZIZ(View view) {
        ServiceAccount serviceAccount;
        List<Subcategory> subcategoryList;
        Subcategory subcategory;
        String str;
        DuxButton duxButton;
        String str2;
        Intrinsics.checkNotNullParameter(view, "view");
        SubscribePop subscribePop = this.LIZIZ.LIZ;
        if (subscribePop != null && (serviceAccount = subscribePop.getServiceAccount()) != null && (subcategoryList = serviceAccount.getSubcategoryList()) != null && (subcategory = (Subcategory) CollectionsKt___CollectionsKt.firstOrNull((List) subcategoryList)) != null) {
            this.LIZJ = !C394760FTb.LIZJ(subcategory);
            DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title);
            if (duxTextView != null) {
                String string = this.LIZ.LIZIZ().getString(R.string.__res_0x7f111d7b);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                Object[] objArr = new Object[1];
                String name = subcategory.getName();
                if (name == null) {
                    name = "";
                }
                objArr[0] = name;
                String str3 = String.format(string, Arrays.copyOf(objArr, 1));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                duxTextView.setText(str3);
                if (!this.LIZIZ.LIZLLL) {
                    C395020FUb.LIZ.getClass();
                    C395020FUb.LIZ(duxTextView);
                }
            }
            CommonSubscribeSubcategoryChannelView commonSubscribeSubcategoryChannelView = (CommonSubscribeSubcategoryChannelView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dcf);
            this.LIZLLL = commonSubscribeSubcategoryChannelView;
            if (commonSubscribeSubcategoryChannelView != null) {
                this.LIZIZ.getClass();
                commonSubscribeSubcategoryChannelView.H1(subcategory, "common_subscribe_popup", this.LIZIZ.LIZLLL, new ALambdaS481S0200000_8(this, subcategory, 52));
                commonSubscribeSubcategoryChannelView.L1(subcategory, false);
            }
            DuxButton duxButton2 = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl__res_0x7f0a157d);
            this.LJ = duxButton2;
            if (duxButton2 != null) {
                duxButton2.setEnabled(true ^ this.LIZJ);
                if (this.LIZJ) {
                    str2 = "允许";
                } else {
                    str2 = "确认";
                }
                duxButton2.setText(str2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS21S0200000_8(this, subcategory, 10));
            }
            DuxButton duxButton3 = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cnr);
            this.LJFF = duxButton3;
            if (duxButton3 != null) {
                if (this.LIZJ) {
                    str = "拒绝";
                } else {
                    str = "取消";
                }
                duxButton3.setText(str);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new ACListenerS45S0100000_8(this, 11));
                if (!this.LIZIZ.LIZLLL && (duxButton = this.LJFF) != null) {
                    C395020FUb.LIZ.getClass();
                    C395020FUb.LIZIZ(duxButton);
                }
            }
            ((LiveData) this.LIZ.LIZJ().a.getValue()).observe(this.LIZ.LIZIZ(), new C0FUE(new ALambdaS892S0100000_8(this, BalanceExecutionNormalLow.ID)));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticeXPopPanelPresenter(C0FUQ panelContext, C0FUV panelParams) {
        super(panelContext, panelParams);
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
    }
}
