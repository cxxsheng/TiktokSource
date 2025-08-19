package com.ss.android.ugc.aweme.feed.viewholder;

import X.C06OY;
import X.C0ZUR;
import X.C0ZVG;
import X.C1627510sLS;
import X.C21629419e5;
import X.C920120ZwV;
import X.InterfaceC2238708j8;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.PreviewViewHolderType;
import com.ss.android.ugc.aweme.feed.widget.DetailPreviewInfoWidget;
import com.ss.android.ugc.aweme.feed.widget.DetailPreviewStatusManager;
import com.ss.android.ugc.aweme.feed.widget.LiveDetailAdCardWidget;
import com.ss.android.ugc.aweme.feed.widget.LiveDetailAdRoomWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewCheckAliveWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewCoverWidget;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewGuideWidget;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class DetailAdLiveViewHolder extends BaseCommonLiveViewHolder {
    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder
    public final void LJIILLIIL(Function1<? super Class<? extends C1627510sLS>, Unit> registerFun) {
        Intrinsics.checkNotNullParameter(registerFun, "registerFun");
        registerFun.invoke(C06OY.class);
        registerFun.invoke(C0ZVG.class);
    }

    @Override // com.ss.android.ugc.aweme.feed.viewholder.BaseCommonLiveViewHolder
    public final void LJIJI(Function1<? super Class<? extends VHWidget>, Unit> registerFun) {
        Intrinsics.checkNotNullParameter(registerFun, "registerFun");
        registerFun.invoke(C0ZUR.class);
        registerFun.invoke(LiveDetailAdRoomWidget.class);
        registerFun.invoke(DetailPreviewStatusManager.class);
        registerFun.invoke(LivePreviewGuideWidget.class);
        registerFun.invoke(LivePreviewCoverWidget.class);
        registerFun.invoke(DetailPreviewInfoWidget.class);
        registerFun.invoke(LiveDetailAdCardWidget.class);
        registerFun.invoke(LivePreviewCheckAliveWidget.class);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetailAdLiveViewHolder(View view, InterfaceC2238708j8<C21629419e5> interfaceC2238708j8, String eventType, Fragment fragment) {
        super(view, fragment, interfaceC2238708j8);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C920120ZwV c920120ZwV = this.j;
        if (c920120ZwV != null) {
            c920120ZwV.z = this.b;
            c920120ZwV.j = eventType;
            c920120ZwV.L1 = this.c;
            c920120ZwV.V1 = this.o;
            c920120ZwV.T1 = this.n;
            c920120ZwV.b2 = this.a;
            PreviewViewHolderType previewViewHolderType = PreviewViewHolderType.DetailAdLiveViewHolder;
            Intrinsics.checkNotNullParameter(previewViewHolderType, "<set-?>");
            c920120ZwV.x1 = previewViewHolderType;
        }
        LJIIJJI();
    }
}
