package com.ss.android.ugc.aweme.im.business.menusettingpage.viewholder;

import X.C1726380uuv;
import Y.ACListenerS42S0100000_4;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public class MenuBaseViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public C1726380uuv b;

    public void j2() {
    }

    public JsonObject i2() {
        return new JsonObject();
    }

    public void h2(C1726380uuv c1726380uuv) {
        this.b = c1726380uuv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MenuBaseViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 329));
        View itemView = this.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS42S0100000_4(this, 341));
    }
}
