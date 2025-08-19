package com.ss.android.ugc.aweme.watchlater.ui.panel;

import X.C1499105n8;
import X.C1B9D;
import X.C564870Lys;
import X.InterfaceC1700700uFV;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder;
import com.ss.android.ugc.aweme.o.c2feed.core.defaultimpl.AbsCard;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;

/* loaded from: classes6.dex */
public abstract class WatchLaterVideoBaseCard extends AbsCard implements InterfaceC1700700uFV {
    public final FragmentActivity d;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 742));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 743));
    public String g = "";

    public abstract boolean LJFF(Aweme aweme);

    public abstract void LJI(C1B9D c1b9d, C2ItemViewHolder c2ItemViewHolder);

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public int layoutId() {
        return R.layout.__res_0x7f0d44eb;
    }

    public final C1499105n8 LIZLLL() {
        return (C1499105n8) this.e.getValue();
    }

    public final C564870Lys LJ() {
        return (C564870Lys) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    public boolean isMeetCondition(C2Model c2Model) {
        return c2Model instanceof C1B9D;
    }

    public WatchLaterVideoBaseCard(FragmentActivity fragmentActivity) {
        this.d = fragmentActivity;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0224  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0290  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x02fa  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0330  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x036e  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x038f  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x03a3  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x0455  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x0484  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x04ae  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x04bc  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x04c7 A[PHI: r0
      0x04c7: PHI (r0v2 long) = (r0v1 long), (r0v1 long), (r0v41 long) binds: [B:155:0x02f8, B:283:0x04c3, B:284:0x04c5] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04ca  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x04cd  */
    /* JADX WARN: Removed duplicated region for block: B:288:0x04d0  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x04da  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0521 A[PHI: r15
      0x0521: PHI (r15v8 java.lang.String) = (r15v6 java.lang.String), (r15v9 java.lang.String) binds: [B:317:0x0529, B:313:0x051f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0534 A[PHI: r15
      0x0534: PHI (r15v7 java.lang.String) = (r15v8 java.lang.String), (r15v9 java.lang.String) binds: [B:315:0x0525, B:313:0x051f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0556 A[PHI: r13
      0x0556: PHI (r13v9 int) = (r13v8 int), (r13v14 int) binds: [B:335:0x0552, B:71:0x0176] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:363:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0183 A[PHI: r13 r15
      0x0183: PHI (r13v10 int) = (r13v9 int), (r13v13 int), (r13v13 int) binds: [B:338:0x0557, B:74:0x017d, B:76:0x0181] A[DONT_GENERATE, DONT_INLINE]
      0x0183: PHI (r15v3 int) = (r15v2 int), (r15v13 int), (r15v13 int) binds: [B:338:0x0557, B:74:0x017d, B:76:0x0181] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c5  */
    @Override // com.ss.android.ugc.aweme.o.c2feed.core.presenter.IC2Card
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindData(com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model r36, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder r37) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watchlater.ui.panel.WatchLaterVideoBaseCard.onBindData(com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model, com.ss.android.ugc.aweme.o.c2feed.core.C2ItemViewHolder):void");
    }
}
