package com.ss.android.ugc.pendant_base.pendant_service;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.pendant.mainpage.IPendantOnMainChangeService;
import java.util.TreeMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PendantOnMainChangeServiceImpl implements IPendantOnMainChangeService {
    public static volatile PendantOnMainChangeServiceImpl LIZ;

    public static PendantOnMainChangeServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (PendantOnMainChangeServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new PendantOnMainChangeServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public PendantOnMainChangeServiceImpl() {
        new TreeMap();
        final String str = "";
        final String str2 = "";
        final boolean z = false;
        final Aweme aweme = null;
        final boolean z2 = true;
        new Object(aweme, str, str2, z, z, z2) { // from class: X.0UdF
            public String LIZ;
            public String LIZIZ;
            public boolean LIZJ;
            public Aweme LIZLLL;
            public boolean LJ;
            public boolean LJFF;

            public final String toString() {
                String aid;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[prePage=");
                sb.append(this.LIZ);
                sb.append(", curPage=");
                sb.append(this.LIZIZ);
                sb.append(", taskPageVisible=");
                sb.append(this.LIZJ);
                sb.append(", curAweme=");
                Aweme aweme2 = this.LIZLLL;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                sb.append(", pinchSelect=");
                sb.append(this.LJ);
                sb.append(", canShowPendant=");
                sb.append(this.LJFF);
                sb.append(']');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(str, "prePage");
                Intrinsics.checkNotNullParameter(str2, "curPage");
                this.LIZ = str;
                this.LIZIZ = str2;
                this.LIZJ = z;
                this.LIZLLL = aweme;
                this.LJ = z;
                this.LJFF = z2;
            }
        };
        new Object() { // from class: X.03uX
        };
    }
}
