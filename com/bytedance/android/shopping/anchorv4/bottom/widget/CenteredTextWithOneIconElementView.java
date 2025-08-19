package com.bytedance.android.shopping.anchorv4.bottom.widget;

import X.C0XNL;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.android.shopping.anchorv4.voavhs.base.elements.TextElementView;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ExtensionsKt;
import com.bytedance.android.shopping.anchorv4.voavhs.base.extensions.ImageExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class CenteredTextWithOneIconElementView extends FrameLayout {
    public TextWithOneIconElement a;
    public final Lazy b;
    public final Lazy c;

    private final SimpleDraweeView getIconView() {
        return (SimpleDraweeView) this.c.getValue();
    }

    private final TextElementView getMessageView() {
        return (TextElementView) this.b.getValue();
    }

    public final void LIZ(TextWithOneIconElement textWithOneIconElement) {
        ExtensionsKt.LJIIIZ(this, textWithOneIconElement.getBackground());
        TextElementView messageView = getMessageView();
        if (messageView != null) {
            messageView.LJIJJ(textWithOneIconElement.getContent());
        }
        ImageModel icon = textWithOneIconElement.getIcon();
        if (icon != null) {
            SimpleDraweeView iconView = getIconView();
            if (iconView != null) {
                iconView.setVisibility(0);
            }
            SimpleDraweeView iconView2 = getIconView();
            if (iconView2 != null) {
                ImageExtensionsKt.LIZLLL(iconView2, icon, null);
            }
        }
        this.a = textWithOneIconElement;
    }

    public final void LIZIZ(String it) {
        TextElement content;
        TextElement textElementCopy;
        Intrinsics.checkNotNullParameter(it, "it");
        TextWithOneIconElement textWithOneIconElement = this.a;
        if (textWithOneIconElement != null && (content = textWithOneIconElement.getContent()) != null && (textElementCopy = content.copy(content.action, content.fontStyle, it, content.link, content.highlights, content.statusId, content.states, content.tag, content.textGravity, content.truncate)) != null) {
            getMessageView().LJIJJ(textElementCopy);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc1.bot.w.CenteredTextWithOneIconElementView", "com_bytedance_android_shopping_anchorv4_bottom_widget_CenteredTextWithOneIconElementView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CenteredTextWithOneIconElementView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(new Function0<TextElementView>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.widget.CenteredTextWithOneIconElementView$messageView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ TextElementView invoke() {
                return (TextElementView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.art);
            }
        });
        this.c = LazyKt__LazyJVMKt.lazy(new Function0<SimpleDraweeView>() { // from class: com.bytedance.android.shopping.anchorv4.bottom.widget.CenteredTextWithOneIconElementView$iconView$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ SimpleDraweeView invoke() {
                return (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.this$0, R.id.arp);
            }
        });
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0cc1, this);
    }
}
