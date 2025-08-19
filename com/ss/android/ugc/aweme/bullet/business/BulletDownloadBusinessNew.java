package com.ss.android.ugc.aweme.bullet.business;

import X.InterfaceC1548580qI9;
import X.InterfaceC1555240qSt;
import com.ss.android.ugc.aweme.zhima.BulletBusinessService;
import com.ss.android.ugc.aweme.zhima.IBulletBusiness;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletDownloadBusinessNew extends BulletBusinessService.Business implements InterfaceC1555240qSt {
    public int LIZIZ;
    public int LIZJ;
    public final Lazy LIZLLL;

    @Override // X.InterfaceC1555240qSt
    public final void LIZIZ() {
        InterfaceC1548580qI9 interfaceC1548580qI9 = (InterfaceC1548580qI9) this.LIZLLL.getValue();
        if (interfaceC1548580qI9 != null) {
            interfaceC1548580qI9.unBind();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BulletDownloadBusinessNew(IBulletBusiness bulletBusiness) {
        super(bulletBusiness);
        Intrinsics.checkNotNullParameter(bulletBusiness, "bulletBusiness");
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(261));
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01eb  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0243  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0273  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x02e9  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x0336  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x033e  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x03d1  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x03d9  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x03ed  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x03fe  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0450  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x046b  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0474  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:350:0x0495  */
    /* JADX WARN: Removed duplicated region for block: B:351:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:354:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x04ad  */
    /* JADX WARN: Removed duplicated region for block: B:358:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x04bd  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x04c5  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:366:0x04d5  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x04f2  */
    /* JADX WARN: Removed duplicated region for block: B:376:0x050f  */
    /* JADX WARN: Removed duplicated region for block: B:378:0x0517  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x051d  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x0523  */
    /* JADX WARN: Removed duplicated region for block: B:383:0x0526  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x052e  */
    /* JADX WARN: Removed duplicated region for block: B:387:0x0536  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0147  */
    @Override // X.InterfaceC1555240qSt
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(final com.bytedance.ies.bullet.kit.web.SSWebView r19) {
        /*
            Method dump skipped, instructions count: 1372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bullet.business.BulletDownloadBusinessNew.LJ(com.bytedance.ies.bullet.kit.web.SSWebView):void");
    }
}
