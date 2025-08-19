package com.ss.android.ugc.aweme.discover.model.commodity.select;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushClient;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class BaseSelectItemView {
    public final String TAG = "BaseSelectItemView";
    public RenderItem mRenderItem;
    public boolean mStateIsSelected;
    public int position;
    public boolean tempUnselect;

    public void LJFF(RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
    }

    public void LJI() {
    }

    public void LJII() {
    }

    public void LJIIIIZZ(SelectItemStatus selectItemStatus) {
    }

    public void LJIIZILJ(int i, RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
    }

    public abstract void LJIJ();

    public final RenderItem LIZ() {
        return this.mRenderItem;
    }

    public final boolean LIZIZ() {
        return this.mStateIsSelected;
    }

    public final int LIZJ() {
        return this.position;
    }

    public final boolean LIZLLL() {
        return this.tempUnselect;
    }

    public final void LJIIJJI() {
        LJ("selectItem");
        this.mStateIsSelected = true;
        LJIJ();
    }

    public final void LJIILL() {
        LJ(MiPushClient.COMMAND_UNREGISTER);
        RenderItem renderItem = this.mRenderItem;
        if (renderItem != null) {
            renderItem.setRenderView(null);
        }
    }

    public final void LJIILLIIL() {
        LJ("unselectItem");
        this.mStateIsSelected = false;
        LJIJ();
    }

    public void onPutCachedPool() {
        this.mRenderItem = null;
        this.mStateIsSelected = false;
        this.position = 0;
        this.tempUnselect = false;
    }

    public final void LJIIL(RenderItem renderItem) {
        this.mRenderItem = renderItem;
    }

    public final void LJIILIIL(boolean z) {
        this.mStateIsSelected = z;
    }

    public final void LJIILJJIL(int i) {
        this.position = i;
    }

    public void LJIIIZ(List<? extends SelectItemStatus> subSelectItemStatus) {
        Intrinsics.checkNotNullParameter(subSelectItemStatus, "subSelectItemStatus");
        LJ("onChildrenSelectStatusChanged");
    }

    public void LJIIJ(RenderItem renderItem) {
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        LJ("renderUIView");
        this.mRenderItem = renderItem;
        LJ(MiPushClient.COMMAND_REGISTER);
        RenderItem renderItem2 = this.mRenderItem;
        if (renderItem2 != null) {
            renderItem2.setRenderView(this);
        }
    }

    public final void LJ(String funcName) {
        String dataId;
        Intrinsics.checkNotNullParameter(funcName, "funcName");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(funcName);
        sb.append(" \ndataId: ");
        RenderItem renderItem = this.mRenderItem;
        String text = null;
        if (renderItem != null) {
            dataId = renderItem.getDataId();
        } else {
            dataId = null;
        }
        sb.append(dataId);
        sb.append("\n text: ");
        RenderItem renderItem2 = this.mRenderItem;
        if (renderItem2 != null) {
            text = renderItem2.getText();
        }
        sb.append(text);
        sb.append("\n state: ");
        sb.append(this.mStateIsSelected);
        StringBuilderCache.release(sb);
    }
}
