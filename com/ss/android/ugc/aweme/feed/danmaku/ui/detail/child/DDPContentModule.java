package com.ss.android.ugc.aweme.feed.danmaku.ui.detail.child;

import X.C829080WXn;
import X.InterfaceC830620WbR;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DDPAbsModule;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class DDPContentModule extends DDPAbsModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "DDPContentModule";
    }

    public DDPContentModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.ui.detail.common.DDPAbsModule
    public final void LJIJJLI() {
        String text;
        InterfaceC830620WbR interfaceC830620WbR;
        Query queryFind = LJIIZILJ().find(R.id.e5y);
        C829080WXn c829080WXn = this.b;
        if (c829080WXn != null && (interfaceC830620WbR = c829080WXn.b) != null) {
            text = interfaceC830620WbR.getText();
        } else {
            text = null;
        }
        queryFind.text(text);
        TextView textView = (TextView) queryFind.viewNullable();
        if (textView != null) {
            EmojiViewHelper.checkEmoji(textView);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d113a, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
