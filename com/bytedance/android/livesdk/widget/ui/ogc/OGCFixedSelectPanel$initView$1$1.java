package com.bytedance.android.livesdk.widget.ui.ogc;

import X.C1581560r9L;
import X.InterfaceC1581650r9U;
import com.bytedance.android.livesdk.interactivity.api.quickcomment.EmojiDetail;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes27.dex */
public final /* synthetic */ class OGCFixedSelectPanel$initView$1$1 extends FunctionReferenceImpl implements Function1<EmojiDetail, Unit> {
    public OGCFixedSelectPanel$initView$1$1(Object obj) {
        super(1, obj, C1581560r9L.class, "onEmojiClick", "onEmojiClick(Lcom/bytedance/android/livesdk/interactivity/api/quickcomment/EmojiDetail;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EmojiDetail emojiDetail) {
        invoke2(emojiDetail);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(EmojiDetail emojiDetail) {
        C1581560r9L c1581560r9L = (C1581560r9L) this.receiver;
        if (emojiDetail != null) {
            InterfaceC1581650r9U interfaceC1581650r9U = c1581560r9L.d;
            if (interfaceC1581650r9U != null) {
                interfaceC1581650r9U.LIZIZ(emojiDetail, "all");
                return;
            }
            return;
        }
        c1581560r9L.getClass();
    }
}
