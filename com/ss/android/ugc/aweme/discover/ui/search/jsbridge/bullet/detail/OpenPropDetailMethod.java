package com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail;

import X.C0YDN;
import X.C874530YCi;
import X.C892520Yt5;
import X.InterfaceC537170KvI;
import X.InterfaceC874540YCj;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;

/* loaded from: classes15.dex */
public final class OpenPropDetailMethod implements InterfaceC874540YCj {
    public final ContextProviderFactory LIZ;
    public final XContextProviderFactory LIZIZ;

    @Override // X.InterfaceC874540YCj
    public final XContextProviderFactory LIZLLL() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC874540YCj
    public final ContextProviderFactory getContextProviderFactory() {
        return this.LIZ;
    }

    @Override // X.InterfaceC874540YCj
    public final C892520Yt5 LIZ() {
        return C874530YCi.LIZLLL(this);
    }

    @Override // X.InterfaceC874540YCj
    public final void LIZIZ(InterfaceC537170KvI interfaceC537170KvI, CompletionBlock<C0YDN> completionBlock) {
        C874530YCi.LJI(interfaceC537170KvI, completionBlock);
    }

    public OpenPropDetailMethod(ContextProviderFactory contextProviderFactory, XContextProviderFactory xContextProviderFactory) {
        this.LIZ = contextProviderFactory;
        this.LIZIZ = xContextProviderFactory;
    }

    @Override // X.InterfaceC874540YCj
    public final void LIZJ(String str, InterfaceC537170KvI interfaceC537170KvI, CompletionBlock completionBlock) {
        C874530YCi.LJ(str, interfaceC537170KvI, completionBlock);
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x023e: INVOKE 
      (r14v0 ?? I:com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenPropDetailMethod)
      (r0v5 ?? I:java.lang.String)
      (r4v0 ?? I:X.0KvI)
      (r5 I:com.bytedance.ies.xbridge.model.idl.CompletionBlock)
     VIRTUAL call: com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenPropDetailMethod.LIZJ(java.lang.String, X.0KvI, com.bytedance.ies.xbridge.model.idl.CompletionBlock):void A[MD:(java.lang.String, X.0KvI, com.bytedance.ies.xbridge.model.idl.CompletionBlock):void (m)] (LINE:50856510), block:B:142:0x023e */
    /* JADX WARN: Removed duplicated region for block: B:136:0x020f A[Catch: Exception -> 0x0215, TryCatch #0 {Exception -> 0x0215, blocks: (B:6:0x0008, B:8:0x0010, B:9:0x0018, B:19:0x002a, B:21:0x002e, B:23:0x0034, B:24:0x003e, B:27:0x0048, B:29:0x0050, B:31:0x0054, B:33:0x005d, B:35:0x0061, B:36:0x0064, B:38:0x0074, B:39:0x0076, B:41:0x007c, B:43:0x0088, B:48:0x0091, B:50:0x0095, B:52:0x009d, B:53:0x00a0, B:55:0x00bb, B:57:0x00c4, B:59:0x00ca, B:62:0x00d1, B:64:0x00d5, B:70:0x00f1, B:65:0x00da, B:67:0x00e4, B:69:0x00e8, B:72:0x0101, B:74:0x0107, B:76:0x010f, B:77:0x0112, B:79:0x011a, B:83:0x0122, B:84:0x0124, B:86:0x012c, B:88:0x0134, B:90:0x013a, B:94:0x0147, B:99:0x0155, B:101:0x0162, B:102:0x0166, B:104:0x016d, B:106:0x0173, B:108:0x017f, B:113:0x018f, B:114:0x0193, B:116:0x01a3, B:117:0x01b0, B:119:0x01b9, B:120:0x01c1, B:122:0x01c7, B:124:0x01d3, B:128:0x01f1, B:130:0x01fb, B:132:0x0202, B:134:0x0208, B:125:0x01e5, B:127:0x01eb, B:131:0x01fe, B:136:0x020f, B:26:0x0042), top: B:144:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050 A[Catch: Exception -> 0x0215, TryCatch #0 {Exception -> 0x0215, blocks: (B:6:0x0008, B:8:0x0010, B:9:0x0018, B:19:0x002a, B:21:0x002e, B:23:0x0034, B:24:0x003e, B:27:0x0048, B:29:0x0050, B:31:0x0054, B:33:0x005d, B:35:0x0061, B:36:0x0064, B:38:0x0074, B:39:0x0076, B:41:0x007c, B:43:0x0088, B:48:0x0091, B:50:0x0095, B:52:0x009d, B:53:0x00a0, B:55:0x00bb, B:57:0x00c4, B:59:0x00ca, B:62:0x00d1, B:64:0x00d5, B:70:0x00f1, B:65:0x00da, B:67:0x00e4, B:69:0x00e8, B:72:0x0101, B:74:0x0107, B:76:0x010f, B:77:0x0112, B:79:0x011a, B:83:0x0122, B:84:0x0124, B:86:0x012c, B:88:0x0134, B:90:0x013a, B:94:0x0147, B:99:0x0155, B:101:0x0162, B:102:0x0166, B:104:0x016d, B:106:0x0173, B:108:0x017f, B:113:0x018f, B:114:0x0193, B:116:0x01a3, B:117:0x01b0, B:119:0x01b9, B:120:0x01c1, B:122:0x01c7, B:124:0x01d3, B:128:0x01f1, B:130:0x01fb, B:132:0x0202, B:134:0x0208, B:125:0x01e5, B:127:0x01eb, B:131:0x01fe, B:136:0x020f, B:26:0x0042), top: B:144:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0101 A[Catch: Exception -> 0x0215, TryCatch #0 {Exception -> 0x0215, blocks: (B:6:0x0008, B:8:0x0010, B:9:0x0018, B:19:0x002a, B:21:0x002e, B:23:0x0034, B:24:0x003e, B:27:0x0048, B:29:0x0050, B:31:0x0054, B:33:0x005d, B:35:0x0061, B:36:0x0064, B:38:0x0074, B:39:0x0076, B:41:0x007c, B:43:0x0088, B:48:0x0091, B:50:0x0095, B:52:0x009d, B:53:0x00a0, B:55:0x00bb, B:57:0x00c4, B:59:0x00ca, B:62:0x00d1, B:64:0x00d5, B:70:0x00f1, B:65:0x00da, B:67:0x00e4, B:69:0x00e8, B:72:0x0101, B:74:0x0107, B:76:0x010f, B:77:0x0112, B:79:0x011a, B:83:0x0122, B:84:0x0124, B:86:0x012c, B:88:0x0134, B:90:0x013a, B:94:0x0147, B:99:0x0155, B:101:0x0162, B:102:0x0166, B:104:0x016d, B:106:0x0173, B:108:0x017f, B:113:0x018f, B:114:0x0193, B:116:0x01a3, B:117:0x01b0, B:119:0x01b9, B:120:0x01c1, B:122:0x01c7, B:124:0x01d3, B:128:0x01f1, B:130:0x01fb, B:132:0x0202, B:134:0x0208, B:125:0x01e5, B:127:0x01eb, B:131:0x01fe, B:136:0x020f, B:26:0x0042), top: B:144:0x0008 }] */
    @Override // X.InterfaceC874540YCj
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData r15, X.InterfaceC537170KvI r16, com.bytedance.ies.xbridge.model.idl.CompletionBlock<X.C0YDN> r17) {
        /*
            Method dump skipped, instructions count: 581
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenPropDetailMethod.LJ(com.ss.android.ugc.aweme.discover.ui.search.jsbridge.bullet.detail.OpenDetailData, X.0KvI, com.bytedance.ies.xbridge.model.idl.CompletionBlock):void");
    }
}
