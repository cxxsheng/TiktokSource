package com.ss.android.ugc.aweme.search.ai.commonbiz.typewriter;

import X.C0LS1;
import X.C1200500hEj;
import X.C547350LRy;
import X.C547360LRz;
import android.app.Activity;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.ai.typewriter.BaseTypeWriter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes6.dex */
public final class DynamicTypeAlgorithm extends BaseTypeWriter<C547360LRz> {
    public static final CoroutineScope LJIILL = CoroutineScopeKt.plus(CoroutineScopeKt.MainScope(), Dispatchers.getMain().getImmediate());
    public static final double LJIILLIIL;
    public static final C547360LRz LJIIZILJ;
    public final Function0<Unit> LIZJ;
    public final String LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public String LJIIJJI;
    public Double LJIIL;
    public boolean LJIILIIL;
    public final C547360LRz LJIILJJIL;

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.BaseTypeWriter
    public final C547360LRz LIZIZ() {
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.BaseTypeWriter
    public final int LIZJ() {
        return this.LJIIIZ;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.BaseTypeWriter
    public final void LIZ() {
        this.LJIIIIZZ = true;
        LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.BaseTypeWriter
    public final void LJ() {
        if (!this.LJI) {
            BuildersKt__Builders_commonKt.launch$default(LJIILL, null, null, new DynamicTypeAlgorithm$pause$1(this, null), 3, null);
        }
        this.LJI = true;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.BaseTypeWriter
    public final void LJFF() {
        this.LJI = false;
        BuildersKt__Builders_commonKt.launch$default(LJIILL, null, null, new DynamicTypeAlgorithm$resume$1(this, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.BaseTypeWriter
    public final void LJIIIIZZ() {
        this.LJFF = true;
        Function0<Unit> function0 = this.LIZJ;
        if (function0 != null) {
            function0.invoke();
        }
        BuildersKt__Builders_commonKt.launch$default(LJIILL, null, null, new DynamicTypeAlgorithm$stop$1(this, null), 3, null);
    }

    public final void LJIIIZ() {
        if (this.LJIIIIZZ && !this.LJII) {
            Function0<Unit> function0 = this.LIZJ;
            if (function0 != null) {
                function0.invoke();
            }
            BuildersKt__Builders_commonKt.launch$default(LJIILL, null, null, new DynamicTypeAlgorithm$checkDestroy$1(this, null), 3, null);
        }
    }

    public final String LJIIJ() {
        int i = this.LJIIIZ;
        if (i >= 0 && i < this.LJIIJJI.length()) {
            String strSubstring = this.LJIIJJI.substring(0, i + 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return this.LJIIJJI;
    }

    static {
        double refreshRate;
        WindowManager windowManager;
        Display defaultDisplay;
        C0LS1.LIZ.getClass();
        C547350LRy c547350LRy = C0LS1.LIZIZ;
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if (currentActivity != null && (windowManager = currentActivity.getWindowManager()) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
            refreshRate = 1000 / defaultDisplay.getRefreshRate();
        } else {
            refreshRate = 0.0d;
        }
        LJIILLIIL = refreshRate + c547350LRy.LJIIIIZZ();
        LJIIZILJ = new C547360LRz(c547350LRy.LJIIIZ(), c547350LRy.LIZIZ(), c547350LRy.LJI(), c547350LRy.LJFF(), c547350LRy.LJ(), c547350LRy.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.BaseTypeWriter
    public final void LJI(int i) {
        this.LJIIIZ = i;
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Path cross not found for [B:47:0x00e2, B:53:0x010c], limit reached: 102 */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x010b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x020c  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:77:0x01b2 -> B:13:0x003a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJIIJJI(kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 555
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.typewriter.DynamicTypeAlgorithm.LJIIJJI(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DynamicTypeAlgorithm(String id, Function0<Unit> function0) {
        super(id);
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZJ = function0;
        this.LIZLLL = "DynamicTypeAlgorithm";
        this.LJIIJJI = "";
        this.LJIILJJIL = LJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.search.ai.typewriter.BaseTypeWriter
    public final void LJII(String text, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(text, "text");
        boolean z3 = this.LJIIIIZZ;
        this.LJIIIIZZ = z;
        this.LJIILIIL = z2;
        String str = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start：");
        sb.append(text.length());
        sb.append(" isFinish:");
        sb.append(z);
        sb.append(' ');
        sb.append(this.LJIIIIZZ);
        C1200500hEj.LIZIZ(str, StringBuilderCache.release(sb));
        if (z && (this.LJIIIZ >= text.length() || !z2)) {
            LJIIIZ();
        }
        if (!this.LJ) {
            this.LJ = true;
            BuildersKt__Builders_commonKt.launch$default(LJIILL, null, null, new DynamicTypeAlgorithm$start$1(this, null), 3, null);
        }
        if (text.length() <= this.LJIIJJI.length()) {
            if (z3 || !this.LJIIIIZZ || this.LJIIIZ < this.LJIIJ) {
                return;
            }
            BuildersKt__Builders_commonKt.launch$default(LJIILL, null, null, new DynamicTypeAlgorithm$start$2(this, null), 3, null);
            return;
        }
        if (StringsKt__StringsKt.trim((CharSequence) this.LJIIJJI).toString().length() == 0 && StringsKt__StringsKt.trim((CharSequence) text).toString().length() > 0 && !z2) {
            this.LJIIIZ = text.length() - 1;
            BuildersKt__Builders_commonKt.launch$default(LJIILL, null, null, new DynamicTypeAlgorithm$start$3(this, text, z, null), 3, null);
        }
        this.LJIIJ = RangesKt___RangesKt.coerceAtLeast(this.LJIIJ, text.length() - 1);
        String str2 = this.LJIIJJI;
        if (str2.length() > text.length()) {
            text = str2;
        }
        this.LJIIJJI = text;
        BuildersKt__Builders_commonKt.launch$default(LJIILL, null, null, new DynamicTypeAlgorithm$start$4(this, null), 3, null);
    }
}
