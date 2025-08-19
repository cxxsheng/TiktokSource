package com.ss.android.ugc.aweme.im.test.test_pressure.view.viewHolder;

import X.C054C;
import X.C0M88;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.test.test_constants.ConversationSelectScene;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class TestConversationListVH extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final C054C d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestConversationListVH(View itemView, FragmentActivity fragmentActivity, ConversationSelectScene scene) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 333));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(itemView, 512));
        if (fragmentActivity != null) {
            if (scene == ConversationSelectScene.SEND_MSG) {
                this.d = (C054C) ViewModelProviders.of(fragmentActivity).get(C0M88.class);
            } else {
                if (scene != ConversationSelectScene.DELETE_CON) {
                    return;
                }
                this.d = (C054C) ViewModelProviders.of(fragmentActivity).get(C054C.class);
            }
        }
    }
}
