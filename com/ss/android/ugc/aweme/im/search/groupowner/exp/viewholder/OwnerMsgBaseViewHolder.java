package com.ss.android.ugc.aweme.im.search.groupowner.exp.viewholder;

import X.C0FF8;
import X.C1750780vYH;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class OwnerMsgBaseViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public Message d;
    public final Lazy e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OwnerMsgBaseViewHolder(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(view, 581));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(view, 582));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(view, 583));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 305));
        this.e = lazy;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, (View.OnClickListener) lazy.getValue());
    }

    public void h2(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.d = msg;
        ((TextView) this.c.getValue()).setText(TimeUtils.getCreateTimeDescriptionForSessionList(this.itemView.getContext(), C1750780vYH.LIZ(msg)));
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = String.valueOf(msg.getSender());
        c0ff8.LIZ.LIZIZ = msg.getSecSender();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "OwnerMsgBaseViewHolder-bindCommon";
        IMUserRepository.LJIILJJIL(userRequestParam, new ALambdaS475S0200000_2(this, msg, 37));
    }
}
