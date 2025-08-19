package defpackage;

import X.C1200500hEj;
import X.C1205190hMI;
import X.C960420azV;
import X.C960990b0Q;
import X.InterfaceC1203340hJJ;
import X.InterfaceC1204120hKZ;
import X.InterfaceC1204910hLq;
import X.InterfaceC1209230hSo;
import Y.AObjectS164S0100000_26;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.history.QueryState;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.SearchAiStreamControlManageVM;
import com.ss.android.ugc.aweme.search.ai.specificbiz.utils.AnswerUtilsKt;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.EventBus;

/* loaded from: classes20.dex */
public final class SearchAiStreamControlVM implements InterfaceC1209230hSo {
    public final AiCardClientDataHolder LIZ;
    public final MutableLiveData<String> LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public String LJ;
    public final Set<String> LJFF;
    public boolean LJI;
    public boolean LJII;
    public String LJIIIIZZ;
    public final Lazy LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public final AObjectS164S0100000_26 LJIILJJIL;
    public SearchAiStreamControlManageVM LJIILL;
    public InterfaceC1203340hJJ LJIILLIIL;
    public final AObjectS164S0100000_26 LJIIZILJ;
    public MutableLiveData LJIJ;
    public boolean LJIJI;
    public final NextLiveData<Boolean> LJIJJ;
    public boolean LJIJJLI;

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d8, code lost:
    
        r0 = r14.LJIJ;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00da, code lost:
    
        if (r0 == null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00dc, code lost:
    
        r5 = (X.C1205060hM5) r0.getValue();
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00e2, code lost:
    
        if (r5 == null) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e4, code lost:
    
        r0 = r15.getArgs();
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00e8, code lost:
    
        if (r0 == null) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00ea, code lost:
    
        r0 = r0.getId();
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x00f2, code lost:
    
        if (r5.LIZ(r0) != true) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x00f8, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0100, code lost:
    
        r0 = com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.stream.intercept.InterceptResult.PassThrough;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01d3  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0510  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0533  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0543  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x055d  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x0586  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x059b  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x059d  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJ(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 2138
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.SearchAiStreamControlVM.LJ(com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiStreamCommand, boolean):boolean");
    }

    public final boolean LIZJ() {
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        FeedStructModel feedStructModel = this.LIZ.h;
        if (feedStructModel != null) {
            feedStructModel.traverseLeafNode(new ALambdaS499S0200000_26(this, booleanRef, 0));
        }
        return booleanRef.element;
    }

    public final boolean LIZLLL() {
        if (this.LJIJJLI) {
            return true;
        }
        if (this.LJI && this.LIZ.LJI().isEmpty() && this.LIZIZ.getValue() == null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1209230hSo
    public final void LIZIZ() {
        if (this.LJIJI) {
            return;
        }
        C1200500hEj.LIZIZ("SearchAiStreamControlVM", "handlePendingCommand: start");
        this.LJIJI = true;
        int size = this.LIZ.LJI().size();
        int i = 0;
        while (i < size) {
            i++;
            if (this.LIZ.LJI().isEmpty()) {
                break;
            }
            AiStreamCommand aiStreamCommandRemove = this.LIZ.LJI().remove(0);
            if (!LJ(aiStreamCommandRemove, false)) {
                this.LIZ.LJI().add(aiStreamCommandRemove);
            }
        }
        this.LJIJI = false;
        C1200500hEj.LIZIZ("SearchAiStreamControlVM", "handlePendingCommand: end");
        if (LIZLLL()) {
            LJI(true, false);
        }
    }

    @Override // X.InterfaceC1209230hSo
    public final void LIZ(boolean z) {
        if (Intrinsics.areEqual(this.LJIJJ.getValue(), Boolean.valueOf(z))) {
            return;
        }
        this.LJIJJ.setValue(Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LJFF(String str) {
        String str2 = this.LIZJ;
        if (str2 == null) {
            return false;
        }
        if (Intrinsics.areEqual(str2, str)) {
            return true;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        FeedStructModel feedStructModel = this.LIZ.h;
        if (feedStructModel != null) {
            feedStructModel.traverseLeafNode(new ALambdaS499S0200000_26(this, (SearchAiStreamControlVM) objectRef, (Ref.ObjectRef<FeedStructModel>) 1));
        }
        FeedStructModel feedStructModel2 = (FeedStructModel) objectRef.element;
        if (feedStructModel2 == null || !AnswerUtilsKt.LJIIJ(feedStructModel2, str)) {
            return false;
        }
        return true;
    }

    public SearchAiStreamControlVM(AiCardClientDataHolder dataHolder) {
        Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
        this.LIZ = dataHolder;
        MutableLiveData<String> mutableLiveData = new MutableLiveData<>();
        this.LIZIZ = mutableLiveData;
        this.LJFF = new HashSet();
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(2));
        AObjectS164S0100000_26 aObjectS164S0100000_26 = new AObjectS164S0100000_26(this, 1);
        this.LJIILJJIL = aObjectS164S0100000_26;
        this.LJIIZILJ = new AObjectS164S0100000_26(this, 0);
        this.LJIJJ = new NextLiveData<>(Boolean.TRUE);
        mutableLiveData.observeForever(aObjectS164S0100000_26);
    }

    public final void LJIIJ(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStreamComplete, searchId=");
        sb.append(this.LIZ.c);
        C1200500hEj.LIZIZ("SearchAiStreamControlVM", StringBuilderCache.release(sb));
        this.LJI = true;
        this.LIZ.C = true;
        this.LJII = z;
        EventBus.getDefault().post(new C1205190hMI(this.LIZ.c));
        Iterator<T> it = this.LIZ.LIZJ().iterator();
        while (it.hasNext()) {
            ((InterfaceC1204910hLq) it.next()).LIZIZ();
        }
        if (LIZLLL()) {
            LJI(true, false);
        }
    }

    public final void LJIIIZ(String cardId, C960990b0Q c960990b0Q) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        if (c960990b0Q != null && c960990b0Q.LIZ && Intrinsics.areEqual(this.LJ, cardId)) {
            SearchAiStreamControlManageVM searchAiStreamControlManageVM = this.LJIILL;
            if (searchAiStreamControlManageVM != null) {
                searchAiStreamControlManageVM.gl1(null);
            }
            this.LJ = null;
        }
    }

    public final void LJIIIIZZ(String cardId, C960990b0Q c960990b0Q) {
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderEnd: cardId=");
        sb.append(cardId);
        C1200500hEj.LJII("SearchAiStreamControlVM", StringBuilderCache.release(sb));
        AiCardClientDataHolder aiCardClientDataHolder = this.LIZ;
        ((Map) aiCardClientDataHolder.z.getValue()).put(cardId, Boolean.TRUE);
        if (Intrinsics.areEqual(this.LIZJ, cardId)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onRenderEnd: cardId=");
            sb2.append(cardId);
            sb2.append(" reset _waitForCardRenderFinished");
            C1200500hEj.LIZIZ("SearchAiStreamControlVM", StringBuilderCache.release(sb2));
            this.LIZIZ.setValue(null);
        }
        if (c960990b0Q != null && c960990b0Q.LIZ && Intrinsics.areEqual(this.LJ, cardId)) {
            SearchAiStreamControlManageVM searchAiStreamControlManageVM = this.LJIILL;
            if (searchAiStreamControlManageVM != null) {
                searchAiStreamControlManageVM.gl1(null);
            }
            this.LJ = null;
        }
    }

    public final void LJI(boolean z, boolean z2) {
        InterfaceC1204120hKZ interfaceC1204120hKZLJIJI;
        SearchAiStreamControlManageVM searchAiStreamControlManageVM;
        if (this.LJIJJLI) {
            return;
        }
        C1200500hEj.LIZIZ("SearchAiStreamControlVM", "onAllRenderFinished");
        this.LJIJJLI = true;
        if (!LIZJ()) {
            if (z && (searchAiStreamControlManageVM = this.LJIILL) != null) {
                searchAiStreamControlManageVM.gl1(this.LIZ.c);
            }
            this.LIZ.LJIIL(QueryState.SUCCESS);
            this.LIZ.s = Boolean.TRUE;
        } else {
            this.LIZ.LJIIL(QueryState.SUCCESS);
            this.LIZ.s = Boolean.FALSE;
        }
        AiCardClientDataHolder aiCardClientDataHolder = this.LIZ;
        aiCardClientDataHolder.D = false;
        aiCardClientDataHolder.B = true;
        InterfaceC1203340hJJ interfaceC1203340hJJ = this.LJIILLIIL;
        if (interfaceC1203340hJJ != null && (interfaceC1204120hKZLJIJI = interfaceC1203340hJJ.LJIJI()) != null) {
            interfaceC1204120hKZLJIJI.LJLZ(this.LIZ, z2);
        }
        SearchAiStreamControlManageVM searchAiStreamControlManageVM2 = this.LJIILL;
        if (searchAiStreamControlManageVM2 != null) {
            AiCardClientDataHolder dataHolder = this.LIZ;
            C960420azV c960420azV = new C960420azV(z2, this.LJII);
            Intrinsics.checkNotNullParameter(dataHolder, "dataHolder");
            searchAiStreamControlManageVM2.e.setValue(new Pair<>(dataHolder, c960420azV));
        }
        EventBus.getDefault().post(new Object() { // from class: X.0hMH
        });
        SearchAiStreamControlManageVM searchAiStreamControlManageVM3 = this.LJIILL;
        if (searchAiStreamControlManageVM3 != null) {
            searchAiStreamControlManageVM3.fl1(this.LIZ.c);
        }
    }
}
