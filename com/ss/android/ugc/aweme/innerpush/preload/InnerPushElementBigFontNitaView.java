package com.ss.android.ugc.aweme.innerpush.preload;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.bytedance.nita.view.NitaViewFactory;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes42.dex */
public final class InnerPushElementBigFontNitaView extends AbsGlobalNitaView {
    public final NitaViewFactory factory;

    @Override // com.bytedance.nita.api.INitaView
    public int theme() {
        return 0;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public String viewTag() {
        return "inner_push_big_font_element_view";
    }

    @Override // com.bytedance.nita.api.INitaView
    public NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    public InnerPushElementBigFontNitaView() {
        this(null);
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public NitaViewFactory viewFactory() {
        NitaViewFactory nitaViewFactory = this.factory;
        if (nitaViewFactory == null) {
            return super.viewFactory();
        }
        return nitaViewFactory;
    }

    @Override // com.bytedance.nita.api.INitaView
    public int[] layoutResIds() {
        return new int[]{R.layout.__res_0x7f0d1d50, R.layout.__res_0x7f0d1d49, R.layout.__res_0x7f0d1d4d, R.layout.__res_0x7f0d1d4f, R.layout.__res_0x7f0d1d49, R.layout.__res_0x7f0d1d4a, R.layout.__res_0x7f0d1d4b, R.layout.__res_0x7f0d1d4e};
    }

    public InnerPushElementBigFontNitaView(NitaViewFactory nitaViewFactory) {
        this.factory = nitaViewFactory;
    }
}
