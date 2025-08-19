package com.ss.android.ugc.aweme.profile.videocover.presenter;

import X.C1049310dIs;
import X.C108Q;
import X.C1355440lGd;
import X.C1683700to5;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS61S0100000_24;
import android.text.TextUtils;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.ui.widget.PreviewBoxView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;

/* loaded from: classes18.dex */
public final class EditVideoCoverOperationPresenter extends QPresenter implements C108Q {
    public TextView a;
    public TextView b;
    public PreviewBoxView c;
    public C1683700to5 d;
    public final UserPresenter e = new UserPresenter();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 671));

    @Override // X.C108Q
    public final void onAllUpdateFinish(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1683700to5 c1683700to5;
        C1355440lGd c1355440lGd;
        NextLiveData<Boolean> nextLiveData;
        if (qModel instanceof C1683700to5) {
            c1683700to5 = (C1683700to5) qModel;
        } else {
            c1683700to5 = null;
        }
        this.d = c1683700to5;
        if (c1683700to5 != null && (c1355440lGd = c1683700to5.b) != null && c1355440lGd.LIZIZ == 3) {
            this.a = (TextView) getQuery().find(R.id.tv_cancel).viewNullable();
            this.b = (TextView) getQuery().find(R.id.tv_confirm).viewNullable();
            this.c = (PreviewBoxView) getQuery().find(R.id._4_h_res_0x7f0acae6).viewNullable();
            TextView textView = this.a;
            if (textView != null) {
                textView.setVisibility(0);
            }
            TextView textView2 = this.b;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            PreviewBoxView previewBoxView = this.c;
            if (previewBoxView != null) {
                previewBoxView.setVisibility(0);
            }
            C1049310dIs c1049310dIs = (C1049310dIs) this.f.getValue();
            if (c1049310dIs != null && (nextLiveData = c1049310dIs.d) != null) {
                nextLiveData.postValue(Boolean.FALSE);
            }
            PreviewBoxView previewBoxView2 = this.c;
            if (previewBoxView2 != null) {
                previewBoxView2.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.TextReverse3);
                previewBoxView2.j = 0.8f;
                previewBoxView2.c = 0;
            }
            PreviewBoxView previewBoxView3 = this.c;
            if (previewBoxView3 != null) {
                previewBoxView3.LIZIZ();
            }
            TextView textView3 = this.a;
            if (textView3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS40S0100000_2(this, 3598));
            }
            TextView textView4 = this.b;
            if (textView4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView4, new ACListenerS61S0100000_24(this, 130));
            }
            this.e.bindView(this);
        }
    }

    @Override // X.C108Q
    public final void onUserUpdateFailed(Exception exc, int i) {
        NextLiveData<Boolean> nextLiveData;
        C1049310dIs c1049310dIs = (C1049310dIs) this.f.getValue();
        if (c1049310dIs != null && (nextLiveData = c1049310dIs.c) != null) {
            nextLiveData.postValue(Boolean.FALSE);
        }
        this.e.showUpdateCoverToast(false, exc);
    }

    @Override // X.C108Q
    public final void onHitIllegalMsg(String str, boolean z) {
        if (!hasBind() || TextUtils.isEmpty(str)) {
            return;
        }
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
        if (z) {
            getQContext().activity().finish();
        }
    }

    @Override // X.C108Q
    public final void onUserInfoReviewResult(int i, User user, String str, boolean z, int i2) {
        NextLiveData<Boolean> nextLiveData;
        C1049310dIs c1049310dIs = (C1049310dIs) this.f.getValue();
        if (c1049310dIs != null && (nextLiveData = c1049310dIs.c) != null) {
            nextLiveData.postValue(Boolean.FALSE);
        }
        if (i != 0) {
            if (i != 1 && i != 2) {
                return;
            }
            onHitIllegalMsg(str, z);
            return;
        }
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f117060).show();
        getQContext().activity().setResult(-1);
        getQContext().activity().finish();
    }
}
