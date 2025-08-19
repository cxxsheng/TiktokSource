package com.ss.android.ugc.aweme.homepage.commonsubscribe.presenter.impl;

import X.C0FUB;
import X.C0FUD;
import X.C0FUP;
import X.C0FUQ;
import X.C0FUV;
import X.C394760FTb;
import X.C395020FUb;
import Y.ACListenerS45S0100000_8;
import android.view.View;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToastV2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.ServiceAccount;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.Subcategory;
import com.ss.android.ugc.aweme.api.commonsubscribe.api.bean.SubscribePop;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.paneltask.CommonSubscribePanelTask;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class NoticePopPanelPresenter extends C0FUP {
    public boolean LIZJ;
    public DuxButton LIZLLL;
    public DuxButton LJ;

    @Override // X.C0FUP
    public final int LIZ() {
        return R.layout.__res_0x7f0d154c;
    }

    public final void LIZJ() {
        CommonSubscribePanelTask commonSubscribePanelTask;
        CommonSubscribePanelTask commonSubscribePanelTask2 = this.LIZIZ.LIZJ;
        if ((commonSubscribePanelTask2 != null && !commonSubscribePanelTask2.LIZIZ()) || ((commonSubscribePanelTask = this.LIZIZ.LIZJ) != null && commonSubscribePanelTask.LIZJ())) {
            DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, this.LIZ.LIZ(), this.LIZ.LIZ().getString(R.string.__res_0x7f111d78), null, null, 0, true, null, false, 220, null);
        }
    }

    @Override // X.C0FUP
    public final void LIZIZ(View view) {
        List<Subcategory> subcategoryList;
        boolean z;
        String str;
        DuxButton duxButton;
        String str2;
        RecyclerView recyclerView;
        DuxTextView duxTextView;
        ServiceAccount serviceAccount;
        Intrinsics.checkNotNullParameter(view, "view");
        SubscribePop subscribePop = this.LIZIZ.LIZ;
        if (subscribePop != null && (serviceAccount = subscribePop.getServiceAccount()) != null) {
            subcategoryList = serviceAccount.getSubcategoryList();
        } else {
            subcategoryList = null;
        }
        if (subcategoryList != null) {
            if (!(subcategoryList instanceof Collection) || !subcategoryList.isEmpty()) {
                Iterator<T> it = subcategoryList.iterator();
                while (it.hasNext()) {
                    if (!(!C394760FTb.LIZJ((Subcategory) it.next()))) {
                        z = false;
                        break;
                    }
                }
            }
            z = true;
        } else {
            z = false;
            break;
        }
        this.LIZJ = z;
        if (!this.LIZIZ.LIZLLL && (duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)) != null) {
            C395020FUb.LIZ.getClass();
            C395020FUb.LIZ(duxTextView);
        }
        if (subcategoryList != null && !subcategoryList.isEmpty() && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wql)) != null) {
            recyclerView.setAdapter(new C0FUB(subcategoryList, this));
            recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
            recyclerView.setNestedScrollingEnabled(false);
        }
        DuxButton duxButton2 = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cl__res_0x7f0a157d);
        this.LIZLLL = duxButton2;
        if (duxButton2 != null) {
            duxButton2.setEnabled(!this.LIZJ);
            if (this.LIZJ) {
                str2 = "允许";
            } else {
                str2 = "确认";
            }
            duxButton2.setText(str2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS45S0100000_8(this, 9));
        }
        DuxButton duxButton3 = (DuxButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cnr);
        this.LJ = duxButton3;
        if (duxButton3 != null) {
            if (this.LIZJ) {
                str = "拒绝";
            } else {
                str = "取消";
            }
            duxButton3.setText(str);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton3, new ACListenerS45S0100000_8(this, 10));
            if (!this.LIZIZ.LIZLLL && (duxButton = this.LJ) != null) {
                C395020FUb.LIZ.getClass();
                C395020FUb.LIZIZ(duxButton);
            }
        }
        ((LiveData) this.LIZ.LIZJ().a.getValue()).observe(this.LIZ.LIZIZ(), new C0FUD(new ALambdaS892S0100000_8(this, 157)));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(X.C390130FBg r15) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.commonsubscribe.presenter.impl.NoticePopPanelPresenter.LIZLLL(X.0FBg):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoticePopPanelPresenter(C0FUQ panelContext, C0FUV panelParams) {
        super(panelContext, panelParams);
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
    }
}
