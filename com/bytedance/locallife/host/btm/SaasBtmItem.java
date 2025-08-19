package com.bytedance.locallife.host.btm;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SaasBtmItem {
    public Boolean LIZIZ;
    public boolean LIZJ;
    public String LIZ = "";
    public final SaasPageFinder LIZLLL = new SaasPageFinder();
    public int LJ = 10;

    public static final class SaasBtmItemBuilder {
        public final SaasBtmItem LIZ;

        public final SaasBtmItem build() {
            return this.LIZ;
        }

        public SaasBtmItemBuilder() {
            this("", null);
        }

        public final SaasBtmItemBuilder setAddBtmChain(boolean z) {
            this.LIZ.LIZJ = z;
            return this;
        }

        public final SaasBtmItemBuilder setBtmChainLength(int i) {
            this.LIZ.LJ = i;
            return this;
        }

        public final SaasBtmItemBuilder withBtmPage(Object obj) {
            this.LIZ.LIZLLL.LIZIZ = obj;
            return this;
        }

        public final SaasBtmItemBuilder withView(View view) {
            this.LIZ.LIZLLL.LIZJ = view;
            return this;
        }

        public SaasBtmItemBuilder(String btm, Boolean bool) {
            Intrinsics.checkNotNullParameter(btm, "btm");
            SaasBtmItem saasBtmItem = new SaasBtmItem();
            this.LIZ = saasBtmItem;
            saasBtmItem.LIZ = btm;
            saasBtmItem.LIZIZ = bool;
        }
    }
}
