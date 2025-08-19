package com.ss.android.ugc.aweme.cmtmanager.adapter;

import X.C1046950dF4;
import X.InterfaceC1046940dF3;
import Y.ACListenerS61S0100000_24;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.experiment.CommentLargeFontFitPhaseThreeExp;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CmtManagerFilterItemViewHolder extends RecyclerView.ViewHolder {
    public final InterfaceC1046940dF3 a;
    public final DuxTextView b;
    public final ViewGroup c;
    public C1046950dF4 d;
    public Function2<? super Boolean, ? super Integer, Unit> e;
    public final Lazy f;

    public static void h2(DuxTextView duxTextView, Boolean bool) {
        boolean zBooleanValue = false;
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            if (duxTextView != null) {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.TextPrimary));
            }
            ViewExtensionFunctionsKt.setBold(duxTextView, true, false);
            if (duxTextView == null) {
                return;
            }
        } else {
            ViewExtensionFunctionsKt.setBold(duxTextView, false, false);
            if (duxTextView == null) {
                return;
            } else {
                duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(UGFileUtilsKt.getContext(), R.color.__res_0x7f060198));
            }
        }
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        duxTextView.setSelected(zBooleanValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmtManagerFilterItemViewHolder(View itemView, InterfaceC1046940dF3 interfaceC1046940dF3) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = interfaceC1046940dF3;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(itemView, 198));
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ior);
        this.b = duxTextView;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS61S0100000_24(this, 14));
        }
        if (CommentLargeFontFitPhaseThreeExp.LIZ() && duxTextView != null) {
            duxTextView.setTextSpec(DuxTextView.TextSpec.P2S);
        }
        this.c = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.iot);
    }
}
