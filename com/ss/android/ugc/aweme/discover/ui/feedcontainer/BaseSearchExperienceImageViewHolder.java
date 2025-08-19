package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import X.C10838045p;
import X.C869740XxR;
import Y.ATListenerS449S0200000_21;
import android.os.Message;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public class BaseSearchExperienceImageViewHolder extends AbsSearchViewHolder implements WeakHandler.IHandler {
    public Aweme h;
    public int i;
    public final Lazy j;
    public final C10838045p k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public MotionEvent f9500m;
    public final WeakHandler n;
    public C869740XxR o;
    public final ATListenerS449S0200000_21 p;

    public void A2(C869740XxR c869740XxR) {
        throw null;
    }

    public void LJJIL() {
        throw null;
    }

    public void t2(Aweme aweme) {
        throw null;
    }

    public String u2() {
        throw null;
    }

    public String v2() {
        return "";
    }

    public BaseSearchBottomBlock x2() {
        throw null;
    }

    public final LongPressLayout w2() {
        Object value = this.l.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LongPressLayout) value;
    }

    public final SmartImageView z2() {
        Object value = this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SmartImageView) value;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 0) {
            A2(this.o);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.adapter.AbsSearchViewHolder, android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewAttachedToWindow(v);
        LJJIL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseSearchExperienceImageViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        new BaseSearchBottomBlock(itemView);
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 534));
        this.k = new C10838045p(UnitUtils.dp2px(4.0d));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(itemView, 533));
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "BaseSearchExperienceImageViewHolder_<init>_mainHandler");
        this.n = weakHandler;
        this.p = new ATListenerS449S0200000_21(this, itemView, 1);
        z2().setPlaceholderImage(R.color.__res_0x7f060040);
    }

    /* JADX WARN: Removed duplicated region for block: B:98:0x0254 A[PHI: r0
      0x0254: PHI (r0v40 com.ss.android.ugc.aweme.base.model.UrlModel) = 
      (r0v37 com.ss.android.ugc.aweme.base.model.UrlModel)
      (r0v49 com.ss.android.ugc.aweme.base.model.UrlModel)
      (r0v50 com.ss.android.ugc.aweme.base.model.UrlModel)
     binds: [B:97:0x0252, B:93:0x0246, B:89:0x023a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r7v2, types: [X.0Y02, X.0Y5o] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void s2(X.C869740XxR r15, int r16, java.lang.String r17, final X.InterfaceC872790Y5q r18) {
        /*
            Method dump skipped, instructions count: 779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.BaseSearchExperienceImageViewHolder.s2(X.0XxR, int, java.lang.String, X.0Y5q):void");
    }
}
