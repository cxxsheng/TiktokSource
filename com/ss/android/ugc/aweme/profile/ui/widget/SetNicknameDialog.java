package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C108Q;
import X.C539690KzM;
import X.C819590Vyk;
import Y.ACListenerS40S0100000_2;
import Y.ADListenerS696S0100000_2;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.cert.TwiceVerifyManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.presenter.UserPresenter;
import com.ss.android.ugc.aweme.profile.ui.widget.SetNicknameDialog;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public final class SetNicknameDialog extends OneLineInputDialog implements C108Q {
    public String clickFrom;
    public Function2<? super Boolean, ? super String, Unit> mCallback;
    public UserPresenter userPresenter;

    @Override // X.C108Q
    public void onAllUpdateFinish(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.widget.OneLineInputDialog, android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        super.cancel();
    }

    public final String getClickFrom() {
        return this.clickFrom;
    }

    private final void mobSuccess() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("enter_method", this.clickFrom);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_profile_nickname_save", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.widget.SetNicknameDialog", "com.ss.android.ugc.aweme.profile.ui.widget.SetNicknameDialog", "mobSuccess", "()V", "0");
    }

    public final void setCallback(Function2<? super Boolean, ? super String, Unit> function2) {
        this.mCallback = function2;
    }

    public final void setClickFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.clickFrom = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetNicknameDialog(Context context) {
        super(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.userPresenter = new UserPresenter();
        this.clickFrom = "click_nickname";
    }

    @Override // com.ss.android.ugc.aweme.profile.ui.widget.OneLineInputDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((TextView) findViewById(R.id._2qm_res_0x7f0abaaa)).setText(R.string.__res_0x7f117afc);
        ((TextView) findViewById(R.id.hwj)).setHint(R.string.__res_0x7f117afd);
        findViewById(R.id._1jq_res_0x7f0ab346).setVisibility(0);
        ((TextView) findViewById(R.id._1jq_res_0x7f0ab346)).setText(getContext().getString(R.string.__res_0x7f117afe, String.valueOf(maxInputLength())));
        this.userPresenter.bindView(this);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS696S0100000_2(this, 15));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.d5y), new ACListenerS40S0100000_2(this, 3592));
    }

    @Override // X.C108Q
    public void onHitIllegalMsg(String str, boolean z) {
        DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), str).show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, android.app.Activity] */
    @Override // X.C108Q
    public void onUserUpdateFailed(Exception exc, int i) {
        if (isShowing() && getContext() != null) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            Context context = getContext();
            boolean z = context instanceof Activity;
            T t2 = context;
            if (!z) {
                t2 = 0;
            }
            objectRef.element = t2;
            if (t2 == 0) {
                objectRef.element = AppMonitor.INSTANCE.getCurrentActivity();
            }
            if (objectRef.element != 0 && exc != null) {
                if (TwiceVerifyManager.LIZIZ().LIZ((Activity) objectRef.element, exc, new SingleObserver<String>() { // from class: X.05P5
                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                        DmtToast.makeNeutralToast(objectRef.element, R.string.__res_0x7f1170f7).show();
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(String t3) {
                        Intrinsics.checkNotNullParameter(t3, "t");
                        SetNicknameDialog setNicknameDialog = this.a;
                        setNicknameDialog.userPresenter.updateNickName(String.valueOf(((AppCompatEditText) setNicknameDialog.findViewById(R.id.hwj)).getText()));
                    }
                })) {
                    return;
                }
            }
            C819590Vyk.LJFF(getContext(), exc, R.string.__res_0x7f1170f7);
        }
    }

    @Override // X.C108Q
    public void onUserInfoReviewResult(int i, User user, String toast, boolean z, int i2) {
        Intrinsics.checkNotNullParameter(toast, "toast");
        if (i == 2) {
            onHitIllegalMsg(toast, z);
            return;
        }
        if (i == 1) {
            onHitIllegalMsg(toast, z);
        }
        mobSuccess();
        C539690KzM.LIZ(i2, false);
        dismiss();
    }
}
