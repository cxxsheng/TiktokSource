package com.ss.android.ugc.aweme.search.vision.result.v1.model;

import X.C1183050gma;
import X.C1199820hDd;
import X.InterfaceC1198620hBh;
import X.InterfaceC1198660hBl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofit;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.OuterCardLayer;
import com.ss.android.ugc.aweme.discover.commodity.api.v3.PageData;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.result.v1.model.PhotoSearchRepoV1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class PhotoSearchRepoV1 implements InterfaceC1198620hBh<ECSearchCommodityResponse> {
    public final Lazy LIZ;
    public PhotoEnterModel LIZIZ;
    public C1183050gma LIZJ;
    public final PhotoSearchApiV1 LIZLLL;
    public final Lazy LJ;
    public InterfaceC1198660hBl<ECSearchCommodityResponse> LJFF;
    public ECSearchCommodityResponse LJI;

    @Override // X.InterfaceC1198620hBh
    public final void onComplete() {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hBW
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C1199820hDd.LJI = System.currentTimeMillis();
                    PhotoSearchRepoV1 photoSearchRepoV1 = this.a;
                    InterfaceC1198660hBl<ECSearchCommodityResponse> interfaceC1198660hBl = photoSearchRepoV1.LJFF;
                    if (interfaceC1198660hBl != null) {
                        ECSearchCommodityResponse eCSearchCommodityResponse = photoSearchRepoV1.LJI;
                        Intrinsics.checkNotNull(eCSearchCommodityResponse);
                        interfaceC1198660hBl.onComplete(eCSearchCommodityResponse);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.mo.PhotoSearchRepoV1$onComplete$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C1199820hDd.LJI = System.currentTimeMillis();
                    InterfaceC1198660hBl<ECSearchCommodityResponse> interfaceC1198660hBl2 = this.a.LJFF;
                    if (interfaceC1198660hBl2 != null) {
                        interfaceC1198660hBl2.onException(e);
                    }
                }
            }
        });
    }

    public PhotoSearchRepoV1() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(872));
        this.LIZ = lazy;
        this.LIZLLL = (PhotoSearchApiV1) ((IRetrofit) lazy.getValue()).create(PhotoSearchApiV1.class);
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1014));
    }

    @Override // X.InterfaceC1198620hBh
    public final void onFailed(final Throwable th) {
        if (th == null) {
            return;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hBf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC1198660hBl<ECSearchCommodityResponse> interfaceC1198660hBl = this.a.LJFF;
                if (interfaceC1198660hBl != null) {
                    interfaceC1198660hBl.onException(th);
                }
            }
        });
    }

    @Override // X.InterfaceC1198620hBh
    public final void onNext(ECSearchCommodityResponse eCSearchCommodityResponse) {
        PageData pageDataLJJLIIIJLLLLLLLZ;
        OuterCardLayer outerCardLayer;
        final ECSearchCommodityResponse eCSearchCommodityResponse2 = eCSearchCommodityResponse;
        if (eCSearchCommodityResponse2 != null && (pageDataLJJLIIIJLLLLLLLZ = eCSearchCommodityResponse2.LJJLIIIJLLLLLLLZ()) != null && (outerCardLayer = pageDataLJJLIIIJLLLLLLLZ.getOuterCardLayer()) != null && outerCardLayer.getBoxDetection() != null) {
            C1199820hDd.LJII = System.currentTimeMillis();
        } else {
            C1199820hDd.LJIIIIZZ = System.currentTimeMillis();
        }
        if (eCSearchCommodityResponse2 != null) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0hBN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str;
                    PageData pageDataLJJLIIIJLLLLLLLZ2;
                    OuterCardLayer outerCardLayer2;
                    try {
                        ECSearchCommodityResponse eCSearchCommodityResponse3 = eCSearchCommodityResponse2;
                        if (eCSearchCommodityResponse3 == null || (pageDataLJJLIIIJLLLLLLLZ2 = eCSearchCommodityResponse3.LJJLIIIJLLLLLLLZ()) == null || (outerCardLayer2 = pageDataLJJLIIIJLLLLLLLZ2.getOuterCardLayer()) == null || outerCardLayer2.getBoxDetection() == null) {
                            PhotoSearchRepoV1 photoSearchRepoV1 = this;
                            ECSearchCommodityResponse eCSearchCommodityResponse4 = eCSearchCommodityResponse2;
                            photoSearchRepoV1.LJI = eCSearchCommodityResponse4;
                            if (eCSearchCommodityResponse4 == null || eCSearchCommodityResponse4.status_code != 0) {
                                ECSearchCommodityResponse eCSearchCommodityResponse5 = this.LJI;
                                if (eCSearchCommodityResponse5 == null || (str = eCSearchCommodityResponse5.status_msg) == null) {
                                    str = "";
                                }
                                throw new RuntimeException(str);
                            }
                        }
                        InterfaceC1198660hBl<ECSearchCommodityResponse> interfaceC1198660hBl = this.LJFF;
                        if (interfaceC1198660hBl != null) {
                            interfaceC1198660hBl.onSuccess(eCSearchCommodityResponse2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis.res.v1.mo.PhotoSearchRepoV1$onNext$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        C1199820hDd.LJI = System.currentTimeMillis();
                        InterfaceC1198660hBl<ECSearchCommodityResponse> interfaceC1198660hBl2 = this.LJFF;
                        if (interfaceC1198660hBl2 != null) {
                            interfaceC1198660hBl2.onException(e);
                        }
                    }
                }
            });
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(47:0|2|(1:4)(1:8)|5|(1:7)(1:9)|164|10|(1:12)|(2:168|13)|18|(1:20)|21|(1:23)|24|(7:170|25|(3:29|(2:31|33)(1:32)|(2:35|(2:(2:39|37)|172))(2:40|(3:44|(2:47|45)|173)))|48|(3:50|(3:52|(1:54)|55)(1:56)|(4:58|(1:60)|61|(1:63)))|64|(4:66|(1:68)(1:74)|69|(3:71|(2:73|76)(1:75)|(1:78))))|81|166|82|(3:86|(4:89|(3:176|91|179)(3:175|92|178)|177|87)|174)|93|(1:95)|96|(1:98)|101|(1:155)(1:105)|106|(1:108)|109|(1:111)(1:154)|(1:113)|114|(1:118)|119|(1:121)|122|(1:124)|125|(1:127)|128|(2:131|(5:133|(3:135|(1:152)(1:139)|(2:181|141)(1:151))|180|153|(6:143|(1:145)|146|(1:148)|149|150))(2:153|(0)))|156|(1:158)|159|(1:161)|162|163|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x0200, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, "c.s.a.u.aw.sea.vis.res.v1.mo.pho20", "bureta", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01ff, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02b0  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x032c  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00df A[Catch: Exception -> 0x01a1, TryCatch #3 {Exception -> 0x01a1, blocks: (B:25:0x00c7, B:27:0x00cb, B:29:0x00d1, B:35:0x00df, B:37:0x00ea, B:39:0x00f0, B:40:0x00fe, B:42:0x010d, B:44:0x0113, B:45:0x0117, B:47:0x011d, B:48:0x012b, B:50:0x0131, B:52:0x0137, B:55:0x013c, B:58:0x014a, B:60:0x0152, B:61:0x015a, B:63:0x0162, B:64:0x016a, B:66:0x0173, B:68:0x0177, B:69:0x017b, B:71:0x0187, B:78:0x0195), top: B:170:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00fe A[Catch: Exception -> 0x01a1, TryCatch #3 {Exception -> 0x01a1, blocks: (B:25:0x00c7, B:27:0x00cb, B:29:0x00d1, B:35:0x00df, B:37:0x00ea, B:39:0x00f0, B:40:0x00fe, B:42:0x010d, B:44:0x0113, B:45:0x0117, B:47:0x011d, B:48:0x012b, B:50:0x0131, B:52:0x0137, B:55:0x013c, B:58:0x014a, B:60:0x0152, B:61:0x015a, B:63:0x0162, B:64:0x016a, B:66:0x0173, B:68:0x0177, B:69:0x017b, B:71:0x0187, B:78:0x0195), top: B:170:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0131 A[Catch: Exception -> 0x01a1, TryCatch #3 {Exception -> 0x01a1, blocks: (B:25:0x00c7, B:27:0x00cb, B:29:0x00d1, B:35:0x00df, B:37:0x00ea, B:39:0x00f0, B:40:0x00fe, B:42:0x010d, B:44:0x0113, B:45:0x0117, B:47:0x011d, B:48:0x012b, B:50:0x0131, B:52:0x0137, B:55:0x013c, B:58:0x014a, B:60:0x0152, B:61:0x015a, B:63:0x0162, B:64:0x016a, B:66:0x0173, B:68:0x0177, B:69:0x017b, B:71:0x0187, B:78:0x0195), top: B:170:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0173 A[Catch: Exception -> 0x01a1, TryCatch #3 {Exception -> 0x01a1, blocks: (B:25:0x00c7, B:27:0x00cb, B:29:0x00d1, B:35:0x00df, B:37:0x00ea, B:39:0x00f0, B:40:0x00fe, B:42:0x010d, B:44:0x0113, B:45:0x0117, B:47:0x011d, B:48:0x012b, B:50:0x0131, B:52:0x0137, B:55:0x013c, B:58:0x014a, B:60:0x0152, B:61:0x015a, B:63:0x0162, B:64:0x016a, B:66:0x0173, B:68:0x0177, B:69:0x017b, B:71:0x0187, B:78:0x0195), top: B:170:0x00c7 }] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c8 A[Catch: Exception -> 0x01ff, TryCatch #1 {Exception -> 0x01ff, blocks: (B:82:0x01aa, B:84:0x01ae, B:86:0x01b4, B:87:0x01c2, B:89:0x01c8, B:91:0x01d6, B:92:0x01da, B:93:0x01e6, B:95:0x01ea, B:96:0x01ef, B:98:0x01f9), top: B:166:0x01aa }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ea A[Catch: Exception -> 0x01ff, TryCatch #1 {Exception -> 0x01ff, blocks: (B:82:0x01aa, B:84:0x01ae, B:86:0x01b4, B:87:0x01c2, B:89:0x01c8, B:91:0x01d6, B:92:0x01da, B:93:0x01e6, B:95:0x01ea, B:96:0x01ef, B:98:0x01f9), top: B:166:0x01aa }] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01f9 A[Catch: Exception -> 0x01ff, TRY_LEAVE, TryCatch #1 {Exception -> 0x01ff, blocks: (B:82:0x01aa, B:84:0x01ae, B:86:0x01b4, B:87:0x01c2, B:89:0x01c8, B:91:0x01d6, B:92:0x01da, B:93:0x01e6, B:95:0x01ea, B:96:0x01ef, B:98:0x01f9), top: B:166:0x01aa }] */
    /* JADX WARN: Type inference failed for: r15v0 */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final bolts.Task<com.bytedance.android.chunkstreamprediction.network.ChunkDataStream<com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse>> LIZ(com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest r54, java.lang.String r55, X.InterfaceC1198730hBs r56) {
        /*
            Method dump skipped, instructions count: 935
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.v1.model.PhotoSearchRepoV1.LIZ(com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest, java.lang.String, X.0hBs):bolts.Task");
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004c A[PHI: r1 r2 r6
      0x004c: PHI (r1v1 kotlin.Pair) = (r1v8 kotlin.Pair), (r1v17 kotlin.Pair) binds: [B:23:0x004a, B:21:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x004c: PHI (r2v0 java.lang.String) = (r2v5 java.lang.String), (r2v11 java.lang.String) binds: [B:23:0x004a, B:21:0x0046] A[DONT_GENERATE, DONT_INLINE]
      0x004c: PHI (r6v1 boolean) = (r6v3 boolean), (r6v10 boolean) binds: [B:23:0x004a, B:21:0x0046] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0061 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:72:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest r11, java.lang.String r12, X.InterfaceC1198660hBl<com.ss.android.ugc.aweme.discover.commodity.api.v3.ECSearchCommodityResponse> r13, X.InterfaceC1198730hBs r14) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.vision.result.v1.model.PhotoSearchRepoV1.LIZIZ(com.ss.android.ugc.aweme.search.vision.model.data.SearchPhotoRequest, java.lang.String, X.0hBl, X.0hBs):void");
    }
}
