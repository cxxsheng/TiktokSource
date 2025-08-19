package com.ss.android.ugc.aweme.qrcode.userqr.vm;

import X.C20668415nT;
import X.C20700715sg;
import X.C838450Wo4;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.qrcode.data.QRStyleModel;
import com.ss.android.ugc.aweme.qrcode.userqr.ui.UserQRCodeBottomFunctionView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class QRSaveModule {
    public UserQRCodeBottomFunctionView LIZ;
    public Activity LIZIZ;
    public C20700715sg LIZJ;
    public Function0<? extends View> LIZLLL;
    public Function0<Unit> LJ;
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(384));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy((QRSaveModule$mFileName$2) new Function0<String>() { // from class: com.ss.android.ugc.aweme.qrcode.userqr.vm.QRSaveModule$mFileName$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ String invoke() {
            StringBuilder sb = StringBuilderCache.get();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(System.currentTimeMillis());
            sb.append(DigestUtils.md5Hex(StringBuilderCache.release(sb2)));
            sb.append(".png");
            return StringBuilderCache.release(sb);
        }
    });

    public final void LIZ(LifecycleOwner lifecycleOwner, UserQRCodeBottomFunctionView userQRCodeBottomFunctionView, C20700715sg c20700715sg) {
        Context context;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Activity activity = null;
        if (userQRCodeBottomFunctionView != null) {
            context = userQRCodeBottomFunctionView.getContext();
        } else {
            context = null;
        }
        if (context instanceof Activity) {
            activity = (Activity) context;
        }
        if (userQRCodeBottomFunctionView != null && activity != null) {
            this.LIZJ = c20700715sg;
            this.LIZIZ = activity;
            this.LIZ = userQRCodeBottomFunctionView;
            C838450Wo4 c838450Wo4 = new C838450Wo4(R.drawable.__res_0x7f0851e8, userQRCodeBottomFunctionView.getContext().getString(R.string.__res_0x7f1172e1));
            c838450Wo4.LIZJ = new ALambdaS843S0100000_12(this, 290);
            UserQRCodeBottomFunctionView userQRCodeBottomFunctionView2 = this.LIZ;
            if (userQRCodeBottomFunctionView2 != null) {
                userQRCodeBottomFunctionView2.setData(c838450Wo4);
            }
        }
    }

    public final void LIZIZ(User author, String saveMethod, boolean z) {
        String str;
        String str2;
        String str3;
        QrCodeStyleDisplayLooper qrCodeStyleDisplayLooper;
        QRStyleModel qRStyleModelLIZ;
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(saveMethod, "saveMethod");
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        C20700715sg c20700715sg = this.LIZJ;
        if (c20700715sg == null || (str = c20700715sg.a) == null) {
            str = "";
        }
        qrCodeSaveEvent.LJIJJ = str;
        qrCodeSaveEvent.LJIJJLI = LiveAudienceAvatarConfig.DEFAULT;
        qrCodeSaveEvent.LJIL = "shaped";
        if (c20700715sg != null && c20700715sg.b) {
            str2 = "profile_qr_code";
        } else {
            str2 = "qr_code_detail";
        }
        qrCodeSaveEvent.LJJII = str2;
        qrCodeSaveEvent.LJJIFFI = "person";
        if (c20700715sg != null && (qrCodeStyleDisplayLooper = c20700715sg.c) != null && (qRStyleModelLIZ = qrCodeStyleDisplayLooper.LIZ()) != null) {
            qrCodeSaveEvent.LJJIII = qRStyleModelLIZ.getMobName();
        }
        if (AccountProxyService.userService().isLogin()) {
            qrCodeSaveEvent.LIZLLL("is_self_id", ProfileManager.VERSION);
            if (author.isBusinessAccount()) {
                str3 = "B";
            } else {
                str3 = "C";
            }
            qrCodeSaveEvent.LIZLLL("id_type", str3);
            qrCodeSaveEvent.LIZLLL("user_id", AccountProxyService.userService().getCurUserId());
        }
        qrCodeSaveEvent.LIZLLL("author_id", author.getUid());
        qrCodeSaveEvent.LIZLLL("save_method", saveMethod);
        if (!z) {
            qrCodeSaveEvent.LJJIIJZLJL = C20668415nT.LIZ.getSecond();
        }
        qrCodeSaveEvent.post();
    }
}
