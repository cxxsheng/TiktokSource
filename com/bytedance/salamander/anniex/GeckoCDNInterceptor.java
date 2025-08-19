package com.bytedance.salamander.anniex;

import X.C0IIZ;
import X.C1F60;
import X.C1F6A;
import X.C1F6C;
import X.C2305381F5p;
import X.C2305391F5q;
import X.C2305401F5r;
import X.C2305421F5t;
import X.C2305481F5z;
import X.C2305711F6w;
import X.C471200ITb;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.adapter.SLThread;
import com.bytedance.salamander.anniex.RedirectException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class GeckoCDNInterceptor implements C1F60 {
    public C1F6C LIZ;
    public C2305421F5t LIZIZ;
    public boolean LIZJ;
    public final GeckoCDNSource LIZLLL;
    public final C2305711F6w LJ;
    public Long LJFF;

    public final void LIZJ() {
        C1F6A.LIZ.LIZIZ("AnnieXRedirectTag", "start refresh");
        GeckoCDNSource geckoCDNSource = this.LIZLLL;
        final C2305711F6w c2305711F6w = this.LJ;
        final C1F6C c1f6c = this.LIZ;
        if (c1f6c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diskStorage");
            c1f6c = null;
        }
        final ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(this, 106);
        geckoCDNSource.LIZIZ(new C0IIZ<C2305421F5t>(c2305711F6w, c1f6c, aLambdaS934S0100000_50) { // from class: X.1F5v
            public final C2305711F6w LIZ;
            public final C1F6C LIZIZ;
            public final Function1<? super C2305421F5t, Unit> LIZJ;

            @Override // X.C0IIZ
            public final void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                C1F6G c1f6g = C1F6A.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshCache failed: ");
                String message = throwable.getMessage();
                if (message == null) {
                    message = "";
                }
                sb.append(message);
                c1f6g.LIZ("AnnieXRedirectTag", StringBuilderCache.release(sb));
            }

            @Override // X.C0IIZ
            public final void LIZ(C2305421F5t data) throws InterruptedException {
                Intrinsics.checkNotNullParameter(data, "data");
                C2305711F6w c2305711F6w2 = this.LIZ;
                C2305711F6w c2305711F6w3 = null;
                if (c2305711F6w2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lock");
                    c2305711F6w2 = null;
                }
                c2305711F6w2.LIZ();
                C1F6C c1f6c2 = this.LIZIZ;
                if (c1f6c2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diskStorage");
                    c1f6c2 = null;
                }
                c1f6c2.getClass();
                SLThread.Companion companion = SLThread.LIZ;
                ALambdaS934S0100000_50 aLambdaS934S0100000_502 = new ALambdaS934S0100000_50(data, 109);
                C471200ITb c471200ITb = C471200ITb.LIZLLL;
                Intrinsics.checkNotNull(c471200ITb, "null cannot be cast to non-null type com.bytedance.salamander.adapter.Queue");
                companion.runOnThread(0.0d, c471200ITb, aLambdaS934S0100000_502);
                Function1<? super C2305421F5t, Unit> function1 = this.LIZJ;
                if (function1 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("updateCache");
                    function1 = null;
                }
                function1.invoke(data);
                C2305711F6w c2305711F6w4 = this.LIZ;
                if (c2305711F6w4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lock");
                } else {
                    c2305711F6w3 = c2305711F6w4;
                }
                c2305711F6w3.LIZIZ();
            }

            {
                Intrinsics.checkNotNullParameter(c2305711F6w, "lock");
                Intrinsics.checkNotNullParameter(c1f6c, "diskStorage");
                Intrinsics.checkNotNullParameter(aLambdaS934S0100000_50, "updateCache");
                this.LIZ = c2305711F6w;
                this.LIZIZ = c1f6c;
                this.LIZJ = aLambdaS934S0100000_50;
            }
        });
    }

    public final void LJ() {
        if (!this.LIZJ) {
            return;
        }
        try {
            LIZJ();
            SLThread.Companion companion = SLThread.LIZ;
            ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(this, 107);
            C471200ITb c471200ITb = C471200ITb.LIZLLL;
            Intrinsics.checkNotNull(c471200ITb, "null cannot be cast to non-null type com.bytedance.salamander.adapter.Queue");
            Intrinsics.checkNotNull(this.LJFF);
            companion.runOnThread(r0.longValue(), c471200ITb, aLambdaS934S0100000_50);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sal1.ann1.GeckoCDNInterceptor", "taskExecute", "java/lang/Throwable", ProfileManager.VERSION);
            this.LIZJ = false;
        }
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            SLThread.Companion companion = SLThread.LIZ;
            ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(this, 108);
            C471200ITb c471200ITb = C471200ITb.LIZJ;
            C471200ITb c471200ITb2 = C471200ITb.LIZLLL;
            Intrinsics.checkNotNull(c471200ITb2, "null cannot be cast to non-null type com.bytedance.salamander.adapter.Queue");
            companion.runOnThread(0.0d, c471200ITb2, aLambdaS934S0100000_50);
            return;
        }
        LJ();
    }

    public GeckoCDNInterceptor(C1F6C diskStorage, String str) {
        Intrinsics.checkNotNullParameter(diskStorage, "diskStorage");
        GeckoCDNSource geckoCDNSource = new GeckoCDNSource();
        this.LIZLLL = geckoCDNSource;
        this.LJ = new C2305711F6w();
        this.LIZ = diskStorage;
        geckoCDNSource.LIZ = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x007d  */
    @Override // X.C1F60
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C2305381F5p r19, kotlin.jvm.functions.Function1<? super X.C2305481F5z, kotlin.Unit> r20, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super java.lang.String, kotlin.Unit> r21) throws org.json.JSONException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.salamander.anniex.GeckoCDNInterceptor.LIZ(X.1F5p, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2):void");
    }

    public final void LIZIZ(final C2305381F5p c2305381F5p, final Function1<? super C2305481F5z, Unit> function1, final Function2<? super Integer, ? super String, Unit> function2, String str) {
        C2305391F5q c2305391F5q = c2305381F5p.LJFF;
        if (c2305391F5q != null && c2305391F5q.LIZ != null) {
            Intrinsics.checkNotNull(c2305391F5q);
            C2305401F5r c2305401F5r = c2305391F5q.LIZ;
            c2305401F5r.getClass();
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            c2305401F5r.LIZLLL = str;
        }
        GeckoCDNSource geckoCDNSource = this.LIZLLL;
        final C2305711F6w c2305711F6w = this.LJ;
        final C1F6C c1f6c = this.LIZ;
        if (c1f6c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("diskStorage");
            c1f6c = null;
        }
        final ALambdaS934S0100000_50 aLambdaS934S0100000_50 = new ALambdaS934S0100000_50(this, 105);
        geckoCDNSource.LIZIZ(new C0IIZ<C2305421F5t>(c2305711F6w, c1f6c, c2305381F5p, function1, function2, aLambdaS934S0100000_50) { // from class: X.1F5u
            public final C2305711F6w LIZ;
            public final C1F6C LIZIZ;
            public final C2305381F5p LIZJ;
            public final Function1<? super C2305481F5z, Unit> LIZLLL;
            public final Function2<? super Integer, ? super String, Unit> LJ;
            public final Function1<? super C2305421F5t, Unit> LJFF;

            @Override // X.C0IIZ
            public final void onError(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                Function2<? super Integer, ? super String, Unit> function22 = this.LJ;
                if (function22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fail");
                    function22 = null;
                }
                RedirectException.Companion.getClass();
                Integer numValueOf = Integer.valueOf(RedirectException.NO_SOURCE_CONFIG);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Gecko CDN request fail, ");
                String message = throwable.getMessage();
                if (message == null) {
                    message = "";
                }
                sb.append(message);
                function22.invoke(numValueOf, StringBuilderCache.release(sb));
            }

            @Override // X.C0IIZ
            public final void LIZ(C2305421F5t data) throws JSONException, InterruptedException {
                C2305401F5r c2305401F5r2;
                Intrinsics.checkNotNullParameter(data, "data");
                C2305711F6w c2305711F6w2 = this.LIZ;
                Function2<? super Integer, ? super String, Unit> function22 = null;
                Function1<? super C2305481F5z, Unit> function12 = null;
                if (c2305711F6w2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lock");
                    c2305711F6w2 = null;
                }
                c2305711F6w2.LIZ();
                C1F6C c1f6c2 = this.LIZIZ;
                if (c1f6c2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("diskStorage");
                    c1f6c2 = null;
                }
                c1f6c2.getClass();
                SLThread.Companion companion = SLThread.LIZ;
                ALambdaS934S0100000_50 aLambdaS934S0100000_502 = new ALambdaS934S0100000_50(data, 109);
                C471200ITb c471200ITb = C471200ITb.LIZLLL;
                Intrinsics.checkNotNull(c471200ITb, "null cannot be cast to non-null type com.bytedance.salamander.adapter.Queue");
                companion.runOnThread(0.0d, c471200ITb, aLambdaS934S0100000_502);
                Function1<? super C2305421F5t, Unit> function13 = this.LJFF;
                if (function13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("updateCache");
                    function13 = null;
                }
                function13.invoke(data);
                C2305711F6w c2305711F6w3 = this.LIZ;
                if (c2305711F6w3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("lock");
                    c2305711F6w3 = null;
                }
                c2305711F6w3.LIZIZ();
                C2305381F5p c2305381F5p2 = this.LIZJ;
                if (c2305381F5p2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("info");
                    c2305381F5p2 = null;
                }
                C2305481F5z c2305481F5zLIZ = data.LIZ(c2305381F5p2);
                C2305381F5p c2305381F5p3 = this.LIZJ;
                if (c2305381F5p3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("info");
                    c2305381F5p3 = null;
                }
                C2305391F5q c2305391F5q2 = c2305381F5p3.LJFF;
                if (c2305391F5q2 != null) {
                    c2305401F5r2 = c2305391F5q2.LIZ;
                } else {
                    c2305401F5r2 = null;
                }
                String str2 = "";
                if (c2305401F5r2 != null) {
                    C2305381F5p c2305381F5p4 = this.LIZJ;
                    if (c2305381F5p4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("info");
                        c2305381F5p4 = null;
                    }
                    C2305391F5q c2305391F5q3 = c2305381F5p4.LJFF;
                    Intrinsics.checkNotNull(c2305391F5q3);
                    C2305401F5r c2305401F5r3 = c2305391F5q3.LIZ;
                    String str3 = data.LIZJ;
                    if (str3 == null) {
                        str3 = "";
                    }
                    c2305401F5r3.getClass();
                    c2305401F5r3.LJ = str3;
                }
                int i = c2305481F5zLIZ.LIZIZ;
                RedirectException.Companion.getClass();
                if (i == RedirectException.NO_ERROR) {
                    Function1<? super C2305481F5z, Unit> function14 = this.LIZLLL;
                    if (function14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("success");
                    } else {
                        function12 = function14;
                    }
                    function12.invoke(c2305481F5zLIZ);
                    return;
                }
                Function2<? super Integer, ? super String, Unit> function23 = this.LJ;
                if (function23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("fail");
                } else {
                    function22 = function23;
                }
                Integer numValueOf = Integer.valueOf(c2305481F5zLIZ.LIZIZ);
                String str4 = c2305481F5zLIZ.LIZJ;
                if (str4 != null) {
                    str2 = str4;
                }
                function22.invoke(numValueOf, str2);
            }

            {
                Intrinsics.checkNotNullParameter(c2305711F6w, "lock");
                Intrinsics.checkNotNullParameter(c1f6c, "diskStorage");
                Intrinsics.checkNotNullParameter(c2305381F5p, "info");
                Intrinsics.checkNotNullParameter(function1, "success");
                Intrinsics.checkNotNullParameter(function2, "fail");
                Intrinsics.checkNotNullParameter(aLambdaS934S0100000_50, "updateCache");
                this.LIZ = c2305711F6w;
                this.LIZIZ = c1f6c;
                this.LIZJ = c2305381F5p;
                this.LIZLLL = function1;
                this.LJ = function2;
                this.LJFF = aLambdaS934S0100000_50;
            }
        });
    }
}
