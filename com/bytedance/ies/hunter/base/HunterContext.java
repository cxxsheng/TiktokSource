package com.bytedance.ies.hunter.base;

import X.C1678790tgA;
import X.C18EZ;
import X.C1EH0;
import X.C2322871FpS;
import X.C2322911FpW;
import X.C599002Fd;
import X.C786480UmR;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.ies.hunter.ability.IHunterAbility;
import com.bytedance.ies.hunter.ability.TemplateBundleSourceEnum;
import com.bytedance.ies.hunter.base.IHunterView;
import com.bytedance.ies.hunter.data.HunterConfig;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class HunterContext {
    public final Context LIZ;
    public Uri LIZIZ;
    public final C2322911FpW LIZJ;
    public final HunterConfig LIZLLL;
    public final IHunterAbility LJ;
    public final C2322871FpS LJFF;
    public final Integer LJI;
    public final C18EZ LJII;
    public String LJIIIIZZ;
    public TemplateBundleSourceEnum LJIIIZ;
    public String LJIIJ;
    public final List<C786480UmR> LJIIJJI;
    public IHunterUri LJIIL;
    public HunterDynamicData LJIILIIL;
    public HunterContainerView LJIILJJIL;
    public IHunterView LJIILL;
    public IHunterView.LoadType LJIILLIIL;
    public C599002Fd LJIIZILJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uri = ");
        sb.append(this.LIZIZ);
        sb.append(", data = ");
        sb.append(this.LIZJ);
        sb.append(", config: ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(IHunterView.LoadType loadType) {
        Intrinsics.checkNotNullParameter(loadType, "<set-?>");
        this.LJIILLIIL = loadType;
    }

    public final void LIZIZ(TemplateBundleSourceEnum templateBundleSourceEnum) {
        Intrinsics.checkNotNullParameter(templateBundleSourceEnum, "<set-?>");
        this.LJIIIZ = templateBundleSourceEnum;
    }

    public /* synthetic */ HunterContext(Context context, Uri uri, C2322911FpW c2322911FpW, HunterConfig hunterConfig, C2322871FpS c2322871FpS, Integer num) {
        this(context, uri, c2322911FpW, hunterConfig, null, c2322871FpS, num);
    }

    public HunterContext(Context context, Uri uri, C2322911FpW c2322911FpW, HunterConfig hunterConfig, IHunterAbility iHunterAbility, C2322871FpS c2322871FpS, Integer num) {
        String strRelease;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = context;
        this.LIZIZ = uri;
        this.LIZJ = c2322911FpW;
        this.LIZLLL = hunterConfig;
        this.LJ = iHunterAbility;
        this.LJFF = c2322871FpS;
        this.LJI = num;
        if (TextUtils.equals(uri.getHost(), "hunter_lynxview")) {
            int port = uri.getPort();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lynxview");
            if (port == -1) {
                strRelease = "";
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(':');
                sb2.append(uri.getPort());
                strRelease = StringBuilderCache.release(sb2);
            }
            sb.append(strRelease);
            uri = uri.buildUpon().authority(StringBuilderCache.release(sb)).build();
            Intrinsics.checkNotNullExpressionValue(uri, "uri.buildUpon().authority(authority).build()");
        }
        this.LIZIZ = uri;
        if (hunterConfig != null) {
            if (hunterConfig.LIZIZ == null) {
                hunterConfig.LIZIZ = new C1EH0(uri);
            }
            if (hunterConfig.LIZJ == null) {
                hunterConfig.LIZJ = new C1678790tgA(this.LIZIZ);
            }
        }
        this.LJII = new C18EZ();
        this.LJIIIIZZ = "";
        this.LJIIIZ = TemplateBundleSourceEnum.DEFAULT;
        this.LJIIJ = "";
        this.LJIIJJI = new ArrayList();
        this.LJIILLIIL = IHunterView.LoadType.LOAD_URI;
    }
}
