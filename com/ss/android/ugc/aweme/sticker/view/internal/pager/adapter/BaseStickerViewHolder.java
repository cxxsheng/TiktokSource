package com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter;

import X.InterfaceC1826760xWp;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class BaseStickerViewHolder<DATA> extends RecyclerView.ViewHolder {
    public int categoryPosition;
    public DATA data;
    public InterfaceC1826760xWp iconLoadSuccessCallback;
    public CommonDataState state;

    public void bindDataActual(DATA data, int i) {
    }

    public void bindStateActual(DATA data, CommonDataState state, Integer num) {
        Intrinsics.checkNotNullParameter(state, "state");
    }

    public void enableItemTouchScale(boolean z, float f) {
    }

    public final int getCategoryPosition() {
        return this.categoryPosition;
    }

    public final DATA getData() {
        return this.data;
    }

    public final InterfaceC1826760xWp getLoadIconCallback() {
        return this.iconLoadSuccessCallback;
    }

    public final CommonDataState getState() {
        return this.state;
    }

    public final void setCategoryPosition(int i) {
        this.categoryPosition = i;
    }

    public final void setLoadIconCallback(InterfaceC1826760xWp interfaceC1826760xWp) {
        this.iconLoadSuccessCallback = interfaceC1826760xWp;
    }

    public final void setState(CommonDataState commonDataState) {
        Intrinsics.checkNotNullParameter(commonDataState, "<set-?>");
        this.state = commonDataState;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseStickerViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.state = CommonDataState.UNKNOWN;
        this.categoryPosition = -1;
    }

    public void bindWithPayloads(DATA data, CommonDataState state, Integer num) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.data = data;
        this.state = state;
        bindStateActual(data, state, num);
    }

    public static /* synthetic */ void enableItemTouchScale$default(BaseStickerViewHolder baseStickerViewHolder, boolean z, float f, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                f = 1.1f;
            }
            baseStickerViewHolder.enableItemTouchScale(z, f);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: enableItemTouchScale");
    }

    public void bind(DATA data, CommonDataState state, Integer num, int i, int i2) {
        Intrinsics.checkNotNullParameter(state, "state");
        this.data = data;
        this.state = state;
        this.categoryPosition = i2;
        bindDataActual(data, i);
        bindStateActual(data, state, num);
    }
}
