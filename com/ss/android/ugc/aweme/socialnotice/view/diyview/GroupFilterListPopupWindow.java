package com.ss.android.ugc.aweme.socialnotice.view.diyview;

import X.C2241911CiA;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.PopupWindow;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.IMProxy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class GroupFilterListPopupWindow extends PopupWindow {
    public RecyclerView LIZ;
    public View LIZIZ;
    public final Lazy LIZJ;
    public int LIZLLL;

    public final C2241911CiA LIZ() {
        return (C2241911CiA) this.LIZJ.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GroupFilterListPopupWindow(Context context) throws Throwable {
        Drawable drawableMutate;
        GradientDrawable gradientDrawable;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(633));
        this.LIZLLL = -1;
        GradientDrawable gradientDrawable2 = null;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d0553, null, false);
        setContentView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.LIZ = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.io5);
        this.LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.b0w);
        setWidth(-1);
        setHeight(-2);
        setBackgroundDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.transparent)));
        setFocusable(true);
        setAnimationStyle(R.style.__res_0x7f120b1a);
        View view = this.LIZIZ;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS40S0100000_2(this, 4023));
        }
        RecyclerView recyclerView = this.LIZ;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(context, 1, false));
        }
        LIZ().setShowFooter(false);
        RecyclerView recyclerView2 = this.LIZ;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(LIZ());
        }
        if (IMProxy.get().getExperimentService().LLIIII()) {
            int iLLFZ = IMProxy.get().getExperimentService().LLFZ();
            RecyclerView recyclerView3 = this.LIZ;
            if (recyclerView3 != null) {
                Drawable background = recyclerView3.getBackground();
                if (background != null) {
                    drawableMutate = background.mutate();
                } else {
                    drawableMutate = null;
                }
                if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                    gradientDrawable.setColor(iLLFZ);
                    gradientDrawable2 = gradientDrawable;
                }
                recyclerView3.setBackground(gradientDrawable2);
            }
        }
    }
}
