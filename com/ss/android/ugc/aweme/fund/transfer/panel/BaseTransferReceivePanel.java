package com.ss.android.ugc.aweme.fund.transfer.panel;

import X.C0FF8;
import X.C1749980vWz;
import X.C2196908cO;
import X.C23435090c;
import Y.ACListenerS21S0300000_20;
import Y.ACListenerS57S0200000_46;
import android.os.Build;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.fund.redpacket.utils.RedPacketUtils;
import com.ss.android.ugc.aweme.fund.transfer.TransferReceiveActivity;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferDetailResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferReceiveViewModel;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.text.SimpleDateFormat;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS170S1100000_46;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class BaseTransferReceivePanel {
    public final TransferReceiveActivity LIZ;
    public final ViewGroup LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Lazy LJIILJJIL;
    public final Lazy LJIILL;
    public final Lazy LJIILLIIL;
    public final Lazy LJIIZILJ;
    public final Lazy LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;
    public final Lazy LJIJJLI;
    public final Lazy LJIL;
    public final Lazy LJJ;
    public final Lazy LJJI;
    public TransferDetailResponse LJJIFFI;
    public int LJJII;
    public final Function1<String, Function1<View, Unit>> LJJIII;

    public abstract int LJII();

    public void LIZIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LIZIZ);
        this.LIZIZ.setVisibility(8);
    }

    public final DuxTextView LJFF() {
        return (DuxTextView) this.LJIIL.getValue();
    }

    public final DuxImageView LJI() {
        return (DuxImageView) this.LJI.getValue();
    }

    public final DuxTextView LJIIIIZZ() {
        return (DuxTextView) this.LJIIIIZZ.getValue();
    }

    public final RelativeLayout LJIIJJI() {
        return (RelativeLayout) this.LJIJ.getValue();
    }

    public final TransferReceiveViewModel LJIIL() {
        return (TransferReceiveViewModel) this.LJJI.getValue();
    }

    public final <T extends View> T LIZLLL(int i) {
        T t2 = (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.LIZIZ, i);
        Intrinsics.checkNotNullExpressionValue(t2, "findViewById(...)");
        return t2;
    }

    public final void LIZJ(String str) {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = str;
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "TransferReceivePanel-enterPersonDetail";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS170S1100000_46(this, str, 19));
    }

    public final String LJIIIZ(String str) {
        long createUid;
        String conversationId;
        TransferDetailResponse transferDetailResponse = this.LJJIFFI;
        if (transferDetailResponse != null) {
            createUid = transferDetailResponse.getCreateUid();
        } else {
            createUid = 0;
        }
        TransferReceiveParams transferReceiveParams = LJIIL().a;
        if (transferReceiveParams != null) {
            conversationId = transferReceiveParams.getConversationId();
        } else {
            conversationId = null;
        }
        return C1749980vWz.LIZ(createUid, conversationId, str);
    }

    public static String LJ(long j) {
        String str = "";
        if (j <= 0) {
            return "";
        }
        try {
            str = new SimpleDateFormat("yyyy年MM月dd日HH:mm:ss", Locale.getDefault()).format(Long.valueOf(j * 1000));
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.tra.pa.bas225", "forti", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJIIJ(java.lang.String r5) {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.fund.transfer.model.TransferDetailResponse r0 = r4.LJJIFFI
            if (r0 == 0) goto L3f
            boolean r1 = r0.isGroup()
            r0 = 1
            if (r1 != r0) goto L3f
        Lb:
            r3 = 0
            if (r0 == 0) goto L34
            com.ss.android.ugc.aweme.fund.transfer.model.TransferDetailResponse r0 = r4.LJJIFFI
            if (r0 == 0) goto L3d
            long r0 = r0.getTargetUid()
        L16:
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L1a:
            if (r0 == 0) goto L31
            long r1 = r0.longValue()
        L20:
            com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferReceiveViewModel r0 = r4.LJIIL()
            com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams r0 = r0.a
            if (r0 == 0) goto L2c
            java.lang.String r3 = r0.getConversationId()
        L2c:
            java.lang.String r0 = X.C1749980vWz.LIZ(r1, r3, r5)
            return r0
        L31:
            r1 = 0
            goto L20
        L34:
            com.ss.android.ugc.aweme.fund.transfer.model.TransferDetailResponse r0 = r4.LJJIFFI
            if (r0 == 0) goto L3d
            long r0 = r0.getUserUid()
            goto L16
        L3d:
            r0 = r3
            goto L1a
        L3f:
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel.LJIIJ(java.lang.String):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJIILIIL(TransferReceiveParams params) {
        Integer numValueOf;
        int transferStatus;
        long amount;
        String strLIZJ;
        long createTime;
        RelativeLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(params, "params");
        ViewGroup.LayoutParams layoutParams2 = ((View) this.LIZJ.getValue()).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams.topMargin = UIUtils.getStatusBarHeight(this.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) this.LIZJ.getValue(), marginLayoutParams);
        TransferReceiveViewModel transferReceiveViewModelLJIIL = LJIIL();
        transferReceiveViewModelLJIIL.a = params;
        Long lValueOf = null;
        transferReceiveViewModelLJIIL.al1().setValue(params.getDetailResponse());
        TransferDetailResponse value = transferReceiveViewModelLJIIL.al1().getValue();
        if (value != null) {
            numValueOf = Integer.valueOf(value.getTransferStatus());
        } else {
            numValueOf = null;
        }
        transferReceiveViewModelLJIIL.gl1(numValueOf);
        TransferDetailResponse detailResponse = params.getDetailResponse();
        this.LJJIFFI = detailResponse;
        if (detailResponse != null) {
            transferStatus = detailResponse.getTransferStatus();
        } else {
            transferStatus = -1;
        }
        this.LJJII = transferStatus;
        int i = 0;
        for (AppCompatTextView appCompatTextView : CollectionsKt__CollectionsKt.listOf((Object[]) new DuxTextView[]{LJFF(), this.LJIILIIL.getValue()})) {
            RedPacketUtils.LIZ.getClass();
            appCompatTextView.setTypeface(RedPacketUtils.LIZJ, 0);
        }
        ((TextView) this.LIZLLL.getValue()).getPaint().setFakeBoldText(true);
        ViewGroup.LayoutParams layoutParams3 = ((View) this.LJFF.getValue()).getLayoutParams();
        if ((layoutParams3 instanceof RelativeLayout.LayoutParams) && (layoutParams = (RelativeLayout.LayoutParams) layoutParams3) != null) {
            TransferReceiveActivity context = this.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            layoutParams.height = (UIUtils.getScreenWidth(context) * 182) / 375;
        }
        C2196908cO.LIZ(this.LIZ, new ALambdaS930S0100000_46(this, 454));
        TransferDetailResponse transferDetailResponse = this.LJJIFFI;
        if (transferDetailResponse != null) {
            amount = transferDetailResponse.getAmount();
        } else {
            amount = 0;
        }
        if (amount > 0) {
            DuxTextView duxTextViewLJFF = LJFF();
            RedPacketUtils redPacketUtils = RedPacketUtils.LIZ;
            TransferDetailResponse transferDetailResponse2 = this.LJJIFFI;
            if (transferDetailResponse2 != null) {
                lValueOf = Long.valueOf(transferDetailResponse2.getAmount());
            }
            redPacketUtils.getClass();
            duxTextViewLJFF.setText(RedPacketUtils.LIZJ(lValueOf));
            LJFF().setVisibility(0);
            ((View) this.LJIILIIL.getValue()).setVisibility(0);
            if (Build.VERSION.SDK_INT > 26) {
                LJFF().setFocusable(1);
            }
            DuxTextView duxTextViewLJFF2 = LJFF();
            StringBuilder sb = StringBuilderCache.get();
            sb.append((Object) LJFF().getText());
            sb.append(C23435090c.LIZJ(R.string.__res_0x7f114761));
            duxTextViewLJFF2.setContentDescription(StringBuilderCache.release(sb));
        } else {
            LJFF().setVisibility(8);
            ((View) this.LJIILIIL.getValue()).setVisibility(8);
        }
        TextView textView = (TextView) this.LJIILL.getValue();
        TransferDetailResponse transferDetailResponse3 = this.LJJIFFI;
        if (transferDetailResponse3 == null || (strLIZJ = transferDetailResponse3.getTitle()) == null || strLIZJ.length() == 0) {
            strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f114c11);
        }
        textView.setText(strLIZJ);
        TransferDetailResponse transferDetailResponse4 = this.LJJIFFI;
        if (transferDetailResponse4 != null) {
            createTime = transferDetailResponse4.getCreateTime();
        } else {
            createTime = 0;
        }
        String strLJ = LJ(createTime);
        View view = (View) this.LJIILLIIL.getValue();
        TransferDetailResponse transferDetailResponse5 = this.LJJIFFI;
        if (transferDetailResponse5 != null && transferDetailResponse5.getCreateTime() > 0 && StringExtKt.isNotNullOrEmpty(strLJ)) {
            ((TextView) this.LJIIZILJ.getValue()).setText(strLJ);
        } else {
            i = 8;
        }
        view.setVisibility(i);
        DuxImageView duxImageView = (DuxImageView) this.LJ.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS21S0300000_20(duxImageView, this, params, 21));
        ((View) this.LJ.getValue()).setContentDescription(C23435090c.LIZJ(R.string.__res_0x7f113a8f));
        DuxImageView duxImageView2 = (DuxImageView) this.LJII.getValue();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView2, new ACListenerS57S0200000_46(duxImageView2, this, 11));
    }

    public final void LJIILJJIL(int i, Long l) {
        long jLongValue;
        int i2;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        String strLJ = LJ(jLongValue);
        View view = (View) this.LJIJJLI.getValue();
        if (l != null && l.longValue() > 0 && StringExtKt.isNotNullOrEmpty(strLJ)) {
            ((TextView) this.LJIL.getValue()).setText(strLJ);
            ((TextView) this.LJJ.getValue()).setText(C23435090c.LIZJ(i));
            i2 = 0;
        } else {
            i2 = 8;
        }
        view.setVisibility(i2);
    }

    public BaseTransferReceivePanel(TransferReceiveActivity ctx, ViewGroup container) throws Throwable {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(container, "container");
        this.LIZ = ctx;
        this.LIZIZ = container;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 708));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 709));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 695));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 699));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 697));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 698));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 707));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 705));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 706));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 696));
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 693));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 694));
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 700));
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 701));
        this.LJIILLIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 713));
        this.LJIIZILJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 714));
        this.LJIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 711));
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 710));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 712));
        this.LJIJJLI = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 703));
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 704));
        this.LJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 702));
        this.LJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 435));
        this.LJJII = -1;
        this.LJJIII = new ALambdaS930S0100000_46(this, 456);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(ctx), LJII(), container, true);
    }

    public final void LIZ(DuxTextView nameTv, String displayName, String suffixText) {
        Intrinsics.checkNotNullParameter(nameTv, "nameTv");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        Intrinsics.checkNotNullParameter(suffixText, "suffixText");
        int screenWidth = UIUtils.getScreenWidth(this.LIZ) - ((int) UIUtils.dip2Px(this.LIZ, 32.0f * 2));
        float fMeasureText = nameTv.getPaint().measureText(displayName);
        float fMeasureText2 = nameTv.getPaint().measureText(suffixText);
        float f = screenWidth;
        if ((f - fMeasureText) - fMeasureText2 < 0.0f) {
            nameTv.setWidth((int) (f - fMeasureText2));
            nameTv.setSingleLine(true);
            nameTv.setEllipsize(TextUtils.TruncateAt.END);
        }
        nameTv.setText(displayName);
        ((TextView) this.LJIIIZ.getValue()).setText(suffixText);
        if (Build.VERSION.SDK_INT > 26) {
            ((LinearLayout) this.LJIIJ.getValue()).setFocusable(1);
            View view = (View) this.LJIIJ.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(displayName);
            sb.append(suffixText);
            view.setContentDescription(StringBuilderCache.release(sb));
        }
    }
}
