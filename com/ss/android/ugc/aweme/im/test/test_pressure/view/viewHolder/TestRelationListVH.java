package com.ss.android.ugc.aweme.im.test.test_pressure.view.viewHolder;

import X.C054C;
import X.C0M88;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.test.test_constants.RelationSelectScene;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class TestRelationListVH extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final C054C d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestRelationListVH(View itemView, FragmentActivity fragmentActivity, RelationSelectScene scene) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 334));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 336));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(itemView, 335));
        if (fragmentActivity != null) {
            if (scene == RelationSelectScene.SEND_MSG) {
                this.d = (C054C) ViewModelProviders.of(fragmentActivity).get(C0M88.class);
            } else {
                if (scene != RelationSelectScene.CREATE_GROUP) {
                    return;
                }
                this.d = (C054C) ViewModelProviders.of(fragmentActivity).get(C054C.class);
            }
        }
    }
}
