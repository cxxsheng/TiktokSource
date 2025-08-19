package com.ss.android.ugc.aweme.services.composer.editor;

import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.composer.common.Slab;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceFrom;
import com.ss.android.ugc.aweme.tools.biz.render.InfiniResourceMode;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class TextComposer implements Slab, Serializable {
    public int contentHeight;
    public NativeTextTemplate target;
    public InfiniResourceMode type = InfiniResourceMode.NONE;
    public InfiniResourceFrom from = InfiniResourceFrom.NONE;
    public List<String> text = CollectionsKt__CollectionsJVMKt.listOf("");
    public float textSize = 28.0f;
    public List<? extends TextExtraStruct> extraList = CollectionsKt__CollectionsKt.emptyList();

    public final int getContentHeight() {
        return this.contentHeight;
    }

    public final List<TextExtraStruct> getExtraList() {
        return this.extraList;
    }

    public final InfiniResourceFrom getFrom() {
        return this.from;
    }

    public final NativeTextTemplate getTarget() {
        return this.target;
    }

    public final List<String> getText() {
        return this.text;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final InfiniResourceMode getType() {
        return this.type;
    }

    public final void setContentHeight(int i) {
        this.contentHeight = i;
    }

    public final void setTarget(NativeTextTemplate nativeTextTemplate) {
        this.target = nativeTextTemplate;
    }

    public final void setTextSize(float f) {
        this.textSize = f;
    }

    public final void setExtraList(List<? extends TextExtraStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.extraList = list;
    }

    public final void setFrom(InfiniResourceFrom infiniResourceFrom) {
        Intrinsics.checkNotNullParameter(infiniResourceFrom, "<set-?>");
        this.from = infiniResourceFrom;
    }

    public final void setText(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.text = list;
    }

    public final void setType(InfiniResourceMode infiniResourceMode) {
        Intrinsics.checkNotNullParameter(infiniResourceMode, "<set-?>");
        this.type = infiniResourceMode;
    }
}
