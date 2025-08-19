package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.text;

import X.C05I4;
import X.C0MXX;
import X.C559630LqQ;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SmartAssistantCellUI extends AbsCellUI<SmartAssistantState> {
    public C0MXX smartAssistantTypeStub;
    public ViewStub viewStub;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.lcu;
    }

    public final C0MXX getSmartAssistantTypeStub() {
        return this.smartAssistantTypeStub;
    }

    public final void setSmartAssistantTypeStub(C0MXX c0mxx) {
        this.smartAssistantTypeStub = c0mxx;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ViewStub viewStub = new ViewStub(context);
        this.viewStub = viewStub;
        viewStub.setLayoutResource(R.layout.__res_0x7f0d1ba7);
        ViewStub viewStub2 = this.viewStub;
        if (viewStub2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewStub");
            return null;
        }
        return viewStub2;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((SmartAssistantState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(SmartAssistantState state, int i, List<? extends Object> payloads) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!state.getCanShow()) {
            C0MXX c0mxx = this.smartAssistantTypeStub;
            if (c0mxx != null) {
                c0mxx.setVisibility(8);
                return;
            }
            return;
        }
        String type = state.getType();
        if (type != null) {
            if (this.smartAssistantTypeStub == null) {
                ViewStub viewStub = this.viewStub;
                if (viewStub == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewStub");
                    viewStub = null;
                }
                this.smartAssistantTypeStub = new C0MXX(viewStub);
            }
            if (!Intrinsics.areEqual(type, "3") && !Intrinsics.areEqual(type, ProfileManager.VERSION) && !Intrinsics.areEqual(type, "2")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Illegal type: ");
                sb.append(type);
                C559630LqQ.LJI(new IllegalStateException(StringBuilderCache.release(sb)), false, false, 12);
                C0MXX c0mxx2 = this.smartAssistantTypeStub;
                if (c0mxx2 != null) {
                    c0mxx2.setVisibility(8);
                }
            }
            C0MXX c0mxx3 = this.smartAssistantTypeStub;
            if (c0mxx3 != null) {
                c0mxx3.setVisibility(0);
            }
            C0MXX c0mxx4 = this.smartAssistantTypeStub;
            if (c0mxx4 != null) {
                c0mxx4.LIZJ(type, state.getSmartAssistantUsage());
                return;
            }
            return;
        }
        C0MXX c0mxx5 = this.smartAssistantTypeStub;
        if (c0mxx5 == null) {
            return;
        }
        c0mxx5.setVisibility(8);
    }
}
