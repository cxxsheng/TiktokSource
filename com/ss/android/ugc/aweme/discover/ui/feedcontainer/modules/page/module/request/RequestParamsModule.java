package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request;

import X.C0Z4H;
import X.C0Z4L;
import X.C0ZDW;
import X.C0ZHL;
import X.C888640Ymp;
import X.C899600ZAt;
import Y.AObjectS77S0200000_21;
import android.text.TextUtils;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.discover.ui.MultiColumnViewModel;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixMultiColumnExperiment;
import com.ss.android.ugc.aweme.search.components.absettings.DefaultSearchKeywordProviderExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public class RequestParamsModule extends BaseModule implements C0Z4L {
    public final RequestParamsConfig d;
    public C899600ZAt g;
    public C0ZDW j;
    public String e = "";
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 711));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 712));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 710));

    public final String J0(String str) {
        if (!DefaultSearchKeywordProviderExperiment.LIZIZ || !TextUtils.isEmpty(str)) {
            return str;
        }
        C899600ZAt c899600ZAt = this.g;
        if (c899600ZAt != null) {
            return c899600ZAt.getEditText();
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        this.g = new C899600ZAt(moduleContext.LIZJ);
    }

    public RequestParamsModule(RequestParamsConfig requestParamsConfig) {
        this.d = requestParamsConfig;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void LLLLLLLZIL(C0ZHL moduleContext) {
        C0Z4H c0z4h;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        IModule iModuleLIZ = moduleContext.LIZLLL.LIZ("network");
        if (iModuleLIZ instanceof C0Z4H) {
            c0z4h = (C0Z4H) iModuleLIZ;
            if (c0z4h != null) {
                c0z4h.LJLJJL(this);
            }
        } else {
            c0z4h = null;
        }
        this.j = C888640Ymp.LIZ(moduleContext.LIZJ);
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS77S0200000_21(moduleContext, this, 29));
        }
        if (MixMultiColumnExperiment.LIZIZ) {
            ViewModelProviders.of(moduleContext.LIZJ).get(MultiColumnViewModel.class);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0283 A[Catch: Exception -> 0x02c4, TryCatch #1 {Exception -> 0x02c4, blocks: (B:100:0x027f, B:102:0x0283, B:103:0x0288, B:105:0x0292, B:106:0x0297, B:107:0x029c), top: B:211:0x027f }] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0292 A[Catch: Exception -> 0x02c4, TryCatch #1 {Exception -> 0x02c4, blocks: (B:100:0x027f, B:102:0x0283, B:103:0x0288, B:105:0x0292, B:106:0x0297, B:107:0x029c), top: B:211:0x027f }] */
    /* JADX WARN: Removed duplicated region for block: B:107:0x029c A[Catch: Exception -> 0x02c4, TRY_LEAVE, TryCatch #1 {Exception -> 0x02c4, blocks: (B:100:0x027f, B:102:0x0283, B:103:0x0288, B:105:0x0292, B:106:0x0297, B:107:0x029c), top: B:211:0x027f }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x039f  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01fe  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x025b A[Catch: Exception -> 0x0276, TryCatch #0 {Exception -> 0x0276, blocks: (B:89:0x0257, B:91:0x025b, B:92:0x0260, B:94:0x0266, B:95:0x026b, B:96:0x0270), top: B:209:0x0257 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0266 A[Catch: Exception -> 0x0276, TryCatch #0 {Exception -> 0x0276, blocks: (B:89:0x0257, B:91:0x025b, B:92:0x0260, B:94:0x0266, B:95:0x026b, B:96:0x0270), top: B:209:0x0257 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0270 A[Catch: Exception -> 0x0276, TRY_LEAVE, TryCatch #0 {Exception -> 0x0276, blocks: (B:89:0x0257, B:91:0x025b, B:92:0x0260, B:94:0x0266, B:95:0x026b, B:96:0x0270), top: B:209:0x0257 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LLLLLZL(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType r27, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType r28, java.util.Map<java.lang.String, java.lang.Object> r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsModule.LLLLLZL(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType, java.util.Map):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void I0(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType r20, java.util.Map r21, X.C1183730gng r22, java.lang.String r23, int r24, int r25) {
        /*
            Method dump skipped, instructions count: 1163
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.request.RequestParamsModule.I0(com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType, java.util.Map, X.0gng, java.lang.String, int, int):void");
    }
}
