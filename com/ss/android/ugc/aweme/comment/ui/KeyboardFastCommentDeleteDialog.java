package com.ss.android.ugc.aweme.comment.ui;

import X.C1317804yz;
import X.C1317904z0;
import X.InterfaceC1294504vE;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.api.CommentRealApi;
import com.ss.android.ugc.aweme.comment.model.FastCommentDeleteResponse;
import com.ss.android.ugc.aweme.framework.services.IRetrofit;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class KeyboardFastCommentDeleteDialog extends DialogFragment {
    public final InterfaceC1294504vE callback;
    public Disposable disposable;
    public final String enterFrom;
    public final String enterMethod;
    public final long textId;
    public DmtTextView tvDelete;

    public final void sendDeleteFastComment() {
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        IRetrofit iRetrofit = CommentApi.LIZ;
        ((CommentRealApi) CommentApi.LIZ.create(CommentRealApi.class)).deleteFastComment(this.textId).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<FastCommentDeleteResponse>() { // from class: X.05IZ
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.disposable = d;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                if (e instanceof ApiServerException) {
                    DmtToast.makeNegativeToast(this.a.getContext(), ((ApiServerException) e).getErrorMsg()).show();
                }
            }

            @Override // io.reactivex.Observer
            public final void onNext(FastCommentDeleteResponse fastCommentDeleteResponse) {
                FastCommentDeleteResponse res = fastCommentDeleteResponse;
                Intrinsics.checkNotNullParameter(res, "res");
                if (res.status_code != 0) {
                    return;
                }
                this.a.getClass();
                throw null;
            }
        });
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context context = getContext();
        Intrinsics.checkNotNull(context);
        return new BottomSheetDialog(context, R.style.Theme_Design_Light_BottomSheetDialog);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(view);
        float f = Constants.LJIIIZ;
        c1317904z0LIZ.LIZIZ(f, f, 0.0f, 0.0f);
        c1317904z0LIZ.LIZJ();
        DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._136_res_0x7f0ab67d);
        this.tvDelete = dmtTextView;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 1621));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_cancel);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1622));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d041d, viewGroup, false);
    }

    public KeyboardFastCommentDeleteDialog(long j, String str, String str2, InterfaceC1294504vE callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.textId = j;
        this.enterFrom = str;
        this.enterMethod = str2;
    }
}
