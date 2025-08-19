package com.ss.android.ugc.aweme.sticker.panel.guide;

import X.C0RS2;
import X.C0RVG;
import X.C0RVH;
import X.C0RVI;
import X.C400430FgE;
import X.C431790Gpi;
import X.C700240RRz;
import X.C702270RZu;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1003S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DefaultStickerGuideFactory implements C0RVI {
    public static final Companion LJI = new Companion();
    public final Function0<Gson> LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final List<Function3<Effect, ExtraParams, Gson, C0RVH>> LIZLLL;
    public IStickerGuideMob LJ;
    public C702270RZu LJFF;

    @Override // X.C0RVI
    public final C0RVH LIZ(Effect effect) {
        boolean z;
        ExtraParams extraParams;
        UrlModel urlModel;
        C702270RZu c702270RZu;
        if (effect == null) {
            return new C0RVG();
        }
        Gson gsonInvoke = this.LIZ.invoke();
        String extra = effect.getExtra();
        if (extra != null && extra.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        C0RVH c0rvh = null;
        if (!z) {
            try {
                extraParams = (ExtraParams) gsonInvoke.fromJson(extra, ExtraParams.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pa.gu.def45", "cstigu", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            extraParams = null;
        }
        Iterator it = ((ArrayList) this.LIZLLL).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C0RVH c0rvh2 = (C0RVH) ((Function3) it.next()).invoke(effect, extraParams, gsonInvoke);
            if (c0rvh2 != null) {
                c0rvh = c0rvh2;
                break;
            }
        }
        if (this.LIZIZ) {
            if (c0rvh == null) {
                C400430FgE c400430FgELIZ = C431790Gpi.LIZ(effect);
                String str = c400430FgELIZ.LIZ;
                if ((str != null && str.length() != 0) || ((urlModel = c400430FgELIZ.LIZIZ) != null && !urlModel.getUrlList().isEmpty())) {
                    if (this.LIZJ && (c702270RZu = this.LJFF) != null) {
                        c702270RZu.g = c400430FgELIZ;
                        TextView textView = c702270RZu.d;
                        if (textView != null) {
                            textView.setText("");
                        }
                        c702270RZu.h = true;
                        return this.LJFF;
                    }
                    C702270RZu c702270RZu2 = new C702270RZu(c400430FgELIZ);
                    this.LJFF = c702270RZu2;
                    return c702270RZu2;
                }
                return c0rvh;
            }
            return c0rvh;
        }
        if (c0rvh == null) {
            return new C702270RZu(C431790Gpi.LIZ(effect));
        }
        return c0rvh;
    }

    @Override // X.C0RVI
    public final C0RVH LIZIZ(Effect effect, C700240RRz c700240RRz, C0RS2 c0rs2) {
        return new C0RVG();
    }

    public static final class Companion {
        @JvmStatic
        public final DefaultStickerGuideFactory create(Function0<Gson> gsonSupplier, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(gsonSupplier, "gsonSupplier");
            return new DefaultStickerGuideFactory(gsonSupplier, z, z2);
        }
    }

    public DefaultStickerGuideFactory(Function0 function0, boolean z, boolean z2) {
        this.LIZ = function0;
        this.LIZIZ = z;
        this.LIZJ = z2;
        ArrayList arrayList = new ArrayList();
        this.LIZLLL = arrayList;
        arrayList.add(new ALambdaS1003S0100000_16(this, 11));
        arrayList.add(new ALambdaS1003S0100000_16(this, 12));
    }
}
