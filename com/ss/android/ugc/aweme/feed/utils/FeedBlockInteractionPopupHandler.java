package com.ss.android.ugc.aweme.feed.utils;

import X.AbstractC1279570jIG;
import X.C090E;
import X.C12IG;
import X.C2243331CkS;
import X.C2243481Ckh;
import X.C23615097a;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogButtonConsumeStyle;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewDialogStyle;
import com.ss.android.ugc.aweme.api.popview.DynamicPopViewIconStyle;
import com.ss.android.ugc.aweme.api.popview.NativeDynamicPopViewStyle;
import com.ss.android.ugc.aweme.feed.model.ButtonInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class FeedBlockInteractionPopupHandler extends AbstractC1279570jIG {
    public final NonNullPopupInfo LIZIZ;

    @Override // X.AbstractC1279570jIG, com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final Map<String, String> LLIIZ() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushMessage.KEY_CONTENT, this.LIZIZ.getBody().getContent()), TuplesKt.to("source", this.LIZIZ.getFrom().getValue()));
    }

    @Override // X.AbstractC1279570jIG
    public final C2243331CkS LIZ() {
        int value;
        NativeDynamicPopViewStyle nativeDynamicPopViewStyle = NativeDynamicPopViewStyle.CENTER;
        DynamicPopViewIconStyle dynamicPopViewIconStyle = DynamicPopViewIconStyle.ICON_STYLE;
        Integer numValueOf = Integer.valueOf(R.drawable.__res_0x7f082651);
        String title = this.LIZIZ.getBody().getTitle();
        String content = this.LIZIZ.getBody().getContent();
        List<ButtonInfo> buttons = this.LIZIZ.getBody().getButtons();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(buttons, 10));
        for (ButtonInfo buttonInfo : buttons) {
            String text = buttonInfo.getText();
            String url = buttonInfo.getUrl();
            int action = buttonInfo.getAction();
            if (action != 1) {
                if (action != 2) {
                    value = DynamicPopViewDialogStyle.NEGATIVE.getValue();
                } else {
                    value = DynamicPopViewDialogStyle.POSITIVE.getValue();
                }
            } else {
                value = DynamicPopViewDialogStyle.NEGATIVE.getValue();
            }
            arrayList.add(new C12IG(text, url, value, 0, DynamicPopViewDialogButtonConsumeStyle.NOTHING.getValue()));
        }
        return new C2243331CkS(nativeDynamicPopViewStyle, dynamicPopViewIconStyle, numValueOf, title, content, arrayList);
    }

    public FeedBlockInteractionPopupHandler(NonNullPopupInfo popupInfo) {
        Intrinsics.checkNotNullParameter(popupInfo, "popupInfo");
        this.LIZIZ = popupInfo;
    }

    @Override // com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler
    public final void LLILLL(C2243481Ckh param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C23615097a.LIZ(C090E.b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new FeedBlockInteractionPopupHandler$onPopViewShow$1(null), 2);
    }
}
