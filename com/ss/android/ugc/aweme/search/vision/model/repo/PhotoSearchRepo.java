package com.ss.android.ugc.aweme.search.vision.model.repo;

import X.C1183050gma;
import X.C1197550h9y;
import X.C1199820hDd;
import X.InterfaceC1198620hBh;
import X.InterfaceC1198660hBl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.repo.PhotoSearchRepo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PhotoSearchRepo implements InterfaceC1198620hBh<C1197550h9y> {
    public final Lazy LIZ;
    public PhotoEnterModel LIZIZ;
    public C1183050gma LIZJ;
    public final PhotoSearchApi LIZLLL;
    public final Lazy LJ;
    public InterfaceC1198660hBl<C1197550h9y> LJFF;
    public C1197550h9y LJI;

    @Override // X.InterfaceC1198620hBh
    public final void onComplete() {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hBV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1199820hDd.LJI = System.currentTimeMillis();
                    PhotoSearchRepo photoSearchRepo = this.a;
                    InterfaceC1198660hBl<C1197550h9y> interfaceC1198660hBl = photoSearchRepo.LJFF;
                    if (interfaceC1198660hBl != null) {
                        C1197550h9y c1197550h9y = photoSearchRepo.LJI;
                        Intrinsics.checkNotNull(c1197550h9y);
                        interfaceC1198660hBl.onComplete(c1197550h9y);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.mo.rep3.PhotoSearchRepo$onComplete$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C1199820hDd.LJI = System.currentTimeMillis();
                    InterfaceC1198660hBl<C1197550h9y> interfaceC1198660hBl2 = this.a.LJFF;
                    if (interfaceC1198660hBl2 != null) {
                        interfaceC1198660hBl2.onException(e);
                    }
                }
            }
        });
    }

    public PhotoSearchRepo() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(849));
        this.LIZ = lazy;
        this.LIZLLL = (PhotoSearchApi) ((IRetrofit) lazy.getValue()).create(PhotoSearchApi.class);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 982));
    }

    @Override // X.InterfaceC1198620hBh
    public final void onFailed(final Throwable th) {
        if (th == null) {
            return;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hBe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1198660hBl<C1197550h9y> interfaceC1198660hBl = this.a.LJFF;
                if (interfaceC1198660hBl != null) {
                    interfaceC1198660hBl.onException(th);
                }
            }
        });
    }

    @Override // X.InterfaceC1198620hBh
    public final void onNext(C1197550h9y c1197550h9y) {
        final C1197550h9y c1197550h9y2 = c1197550h9y;
        if (c1197550h9y2 != null && c1197550h9y2.LJIIZILJ() != null) {
            C1199820hDd.LJII = System.currentTimeMillis();
        } else {
            C1199820hDd.LJIIIIZZ = System.currentTimeMillis();
        }
        if (c1197550h9y2 != null) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hBM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String statusMsg;
                    Integer statusCode;
                    try {
                        if (c1197550h9y2.LJIIZILJ() == null) {
                            PhotoSearchRepo photoSearchRepo = this;
                            C1197550h9y c1197550h9y3 = c1197550h9y2;
                            c1197550h9y3.LJIIL();
                            photoSearchRepo.LJI = c1197550h9y3;
                            C1197550h9y c1197550h9y4 = this.LJI;
                            if (c1197550h9y4 == null || (statusCode = c1197550h9y4.getStatusCode()) == null || statusCode.intValue() != 0) {
                                C1197550h9y c1197550h9y5 = this.LJI;
                                if (c1197550h9y5 == null || (statusMsg = c1197550h9y5.getStatusMsg()) == null) {
                                    statusMsg = "";
                                }
                                throw new RuntimeException(statusMsg);
                            }
                        }
                        InterfaceC1198660hBl<C1197550h9y> interfaceC1198660hBl = this.LJFF;
                        if (interfaceC1198660hBl != null) {
                            interfaceC1198660hBl.onSuccess(c1197550h9y2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.mo.rep3.PhotoSearchRepo$onNext$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        C1199820hDd.LJI = System.currentTimeMillis();
                        InterfaceC1198660hBl<C1197550h9y> interfaceC1198660hBl2 = this.LJFF;
                        if (interfaceC1198660hBl2 != null) {
                            interfaceC1198660hBl2.onException(e);
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(43:0|2|(1:4)(1:8)|5|(1:7)(1:9)|158|10|(1:12)|(2:162|13)|18|(1:20)|21|(1:23)|24|(7:164|25|(3:29|(2:31|33)(1:32)|(2:35|(2:(2:39|37)|166))(2:40|(3:44|(2:47|45)|167)))|48|(3:50|(3:52|(1:54)|55)(1:56)|(4:58|(1:60)|61|(1:63)))|64|(4:66|(1:68)(1:74)|69|(3:71|(2:73|76)(1:75)|(1:78))))|81|160|82|(3:86|(4:89|(3:170|91|173)(3:169|92|172)|171|87)|168)|95|(1:149)(1:99)|100|(1:102)|103|(1:105)(1:148)|(1:107)|108|(1:112)|113|(1:115)|116|(1:118)|119|(1:121)|122|(2:125|(5:127|(3:129|(1:146)(1:133)|(2:175|135)(1:145))|174|147|(6:137|(1:139)|140|(1:142)|143|144))(2:147|(0)))|150|(1:152)|153|(1:155)|156|157|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x01e6, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01e7, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, "c.s.a.u.aw.sea.vis.mo.rep3.pho19", "bureta", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0205  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0313  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0316  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00df A[Catch: Exception -> 0x01a1, TryCatch #3 {Exception -> 0x01a1, blocks: (B:25:0x00c7, B:27:0x00cb, B:29:0x00d1, B:35:0x00df, B:37:0x00ea, B:39:0x00f0, B:40:0x00fe, B:42:0x010d, B:44:0x0113, B:45:0x0117, B:47:0x011d, B:48:0x012b, B:50:0x0131, B:52:0x0137, B:55:0x013c, B:58:0x014a, B:60:0x0152, B:61:0x015a, B:63:0x0162, B:64:0x016a, B:66:0x0173, B:68:0x0177, B:69:0x017b, B:71:0x0187, B:78:0x0195), top: B:164:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fe A[Catch: Exception -> 0x01a1, TryCatch #3 {Exception -> 0x01a1, blocks: (B:25:0x00c7, B:27:0x00cb, B:29:0x00d1, B:35:0x00df, B:37:0x00ea, B:39:0x00f0, B:40:0x00fe, B:42:0x010d, B:44:0x0113, B:45:0x0117, B:47:0x011d, B:48:0x012b, B:50:0x0131, B:52:0x0137, B:55:0x013c, B:58:0x014a, B:60:0x0152, B:61:0x015a, B:63:0x0162, B:64:0x016a, B:66:0x0173, B:68:0x0177, B:69:0x017b, B:71:0x0187, B:78:0x0195), top: B:164:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0131 A[Catch: Exception -> 0x01a1, TryCatch #3 {Exception -> 0x01a1, blocks: (B:25:0x00c7, B:27:0x00cb, B:29:0x00d1, B:35:0x00df, B:37:0x00ea, B:39:0x00f0, B:40:0x00fe, B:42:0x010d, B:44:0x0113, B:45:0x0117, B:47:0x011d, B:48:0x012b, B:50:0x0131, B:52:0x0137, B:55:0x013c, B:58:0x014a, B:60:0x0152, B:61:0x015a, B:63:0x0162, B:64:0x016a, B:66:0x0173, B:68:0x0177, B:69:0x017b, B:71:0x0187, B:78:0x0195), top: B:164:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0173 A[Catch: Exception -> 0x01a1, TryCatch #3 {Exception -> 0x01a1, blocks: (B:25:0x00c7, B:27:0x00cb, B:29:0x00d1, B:35:0x00df, B:37:0x00ea, B:39:0x00f0, B:40:0x00fe, B:42:0x010d, B:44:0x0113, B:45:0x0117, B:47:0x011d, B:48:0x012b, B:50:0x0131, B:52:0x0137, B:55:0x013c, B:58:0x014a, B:60:0x0152, B:61:0x015a, B:63:0x0162, B:64:0x016a, B:66:0x0173, B:68:0x0177, B:69:0x017b, B:71:0x0187, B:78:0x0195), top: B:164:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c8 A[Catch: Exception -> 0x01e6, TryCatch #1 {Exception -> 0x01e6, blocks: (B:82:0x01aa, B:84:0x01ae, B:86:0x01b4, B:87:0x01c2, B:89:0x01c8, B:91:0x01d6, B:92:0x01da), top: B:160:0x01aa }] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final bolts.Task<com.bytedance.android.chunkstreamprediction.network.ChunkDataStream<X.C1197550h9y>> LIZ(com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest r53, java.lang.String r54, X.InterfaceC1198730hBs r55) {
        /*
            Method dump skipped, instructions count: 925
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.model.repo.PhotoSearchRepo.LIZ(com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest, java.lang.String, X.0hBs):bolts.Task");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c A[PHI: r1 r2 r6
      0x004c: PHI (r1v1 kotlin.Pair) = (r1v8 kotlin.Pair), (r1v17 kotlin.Pair) binds: [B:23:0x004a, B:21:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x004c: PHI (r2v0 java.lang.String) = (r2v5 java.lang.String), (r2v11 java.lang.String) binds: [B:23:0x004a, B:21:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x004c: PHI (r6v1 boolean) = (r6v3 boolean), (r6v10 boolean) binds: [B:23:0x004a, B:21:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest r11, java.lang.String r12, X.InterfaceC1198660hBl<X.C1197550h9y> r13, X.InterfaceC1198730hBs r14) {
        /*
            Method dump skipped, instructions count: 386
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.model.repo.PhotoSearchRepo.LIZIZ(com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest, java.lang.String, X.0hBl, X.0hBs):void");
    }
}
