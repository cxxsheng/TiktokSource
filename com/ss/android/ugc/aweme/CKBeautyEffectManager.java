package com.ss.android.ugc.aweme;

import X.AbstractC1373880lkN;
import X.C1356390lIA;
import X.C1373850lkK;
import X.C1373860lkL;
import X.C1373890lkO;
import X.C1373900lkP;
import X.C1373910lkQ;
import X.C1373920lkR;
import X.C1373930lkS;
import X.C1373940lkT;
import X.C1391850mDM;
import X.C700880RUl;
import X.InterfaceC1373870lkM;
import X.InterfaceC1392410mEG;
import X.InterfaceC701000RUx;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.als.LogicComponent;
import com.bytedance.als.ui.state.MutableStateContainer;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes24.dex */
public final class CKBeautyEffectManager {
    public final InterfaceC701000RUx LIZ;
    public final LifecycleOwner LIZIZ;
    public final InterfaceC1373870lkM LIZJ;
    public final C1391850mDM LIZLLL;
    public final MutableStateContainer<C1356390lIA> LJ;

    public final void LIZ(AbstractC1373880lkN<C700880RUl> abstractC1373880lkN) {
        List<Function1<Function0<Unit>, Boolean>> listLJIIIIZZ = this.LIZ.LJIIIIZZ();
        if (!(listLJIIIIZZ instanceof Collection) || !listLJIIIIZZ.isEmpty()) {
            Iterator<T> it = listLJIIIIZZ.iterator();
            while (it.hasNext()) {
                if (((Boolean) ((Function1) it.next()).invoke(AFLambdaS327S0000000_29.get$arr$(153))).booleanValue()) {
                    return;
                }
            }
        }
        if (abstractC1373880lkN instanceof C1373900lkP) {
            C1373900lkP c1373900lkP = (C1373900lkP) abstractC1373880lkN;
            for (C700880RUl c700880RUl : c1373900lkP.LIZ) {
                InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PreFetchBeautyData-Step hhhhh: changedDataList:AddData.newData: ");
                sb.append(c700880RUl.LIZ);
                sb.append(' ');
                sb.append(c700880RUl.LJ);
                sb.append(' ');
                sb.append(c700880RUl.LJFF);
                CKBeautyLog.LIZ(StringBuilderCache.release(sb));
            }
            this.LIZJ.LIZLLL(c1373900lkP.LIZ);
            return;
        }
        if (abstractC1373880lkN instanceof C1373910lkQ) {
            C1373910lkQ c1373910lkQ = (C1373910lkQ) abstractC1373880lkN;
            for (C700880RUl c700880RUl2 : c1373910lkQ.LIZ) {
                InterfaceC1392410mEG interfaceC1392410mEG2 = CKBeautyLog.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("PreFetchBeautyData-Step hhhhh: changedDataList:RemoveData.oldData: ");
                sb2.append(c700880RUl2.LIZ);
                sb2.append(' ');
                sb2.append(c700880RUl2.LJ);
                sb2.append(' ');
                sb2.append(c700880RUl2.LJFF);
                CKBeautyLog.LIZ(StringBuilderCache.release(sb2));
            }
            this.LIZJ.LIZJ(c1373910lkQ.LIZ);
            return;
        }
        if (abstractC1373880lkN instanceof C1373890lkO) {
            C1373890lkO c1373890lkO = (C1373890lkO) abstractC1373880lkN;
            for (C700880RUl c700880RUl3 : c1373890lkO.LIZIZ) {
                InterfaceC1392410mEG interfaceC1392410mEG3 = CKBeautyLog.LIZ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("PreFetchBeautyData-Step hhhhh: changedDataList:ReplaceData.newData: ");
                sb3.append(c700880RUl3.LIZ);
                sb3.append(' ');
                sb3.append(c700880RUl3.LJ);
                sb3.append(' ');
                sb3.append(c700880RUl3.LJFF);
                CKBeautyLog.LIZ(StringBuilderCache.release(sb3));
            }
            for (C700880RUl c700880RUl4 : c1373890lkO.LIZ) {
                InterfaceC1392410mEG interfaceC1392410mEG4 = CKBeautyLog.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("PreFetchBeautyData-Step hhhhh: changedDataList:ReplaceData.oldData: ");
                sb4.append(c700880RUl4.LIZ);
                sb4.append(' ');
                sb4.append(c700880RUl4.LJ);
                sb4.append(' ');
                sb4.append(c700880RUl4.LJFF);
                CKBeautyLog.LIZ(StringBuilderCache.release(sb4));
            }
            this.LIZJ.LJIIIIZZ(c1373890lkO.LIZ, c1373890lkO.LIZIZ);
            return;
        }
        if (abstractC1373880lkN instanceof C1373930lkS) {
            C1373930lkS c1373930lkS = (C1373930lkS) abstractC1373880lkN;
            for (C700880RUl c700880RUl5 : c1373930lkS.LIZ) {
                InterfaceC1392410mEG interfaceC1392410mEG5 = CKBeautyLog.LIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("PreFetchBeautyData-Step hhhhh: changedDataList:SetData.newData: ");
                sb5.append(c700880RUl5.LIZ);
                sb5.append(' ');
                sb5.append(c700880RUl5.LJ);
                sb5.append(' ');
                sb5.append(c700880RUl5.LJFF);
                CKBeautyLog.LIZ(StringBuilderCache.release(sb5));
            }
            this.LIZJ.LJFF(c1373930lkS.LIZ, this.LIZLLL.LJJI);
            return;
        }
        if (abstractC1373880lkN instanceof C1373940lkT) {
            C1373940lkT c1373940lkT = (C1373940lkT) abstractC1373880lkN;
            for (C700880RUl c700880RUl6 : c1373940lkT.LIZ) {
                InterfaceC1392410mEG interfaceC1392410mEG6 = CKBeautyLog.LIZ;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("PreFetchBeautyData-Step hhhhh: changedDataList:UpdateData.newData: ");
                sb6.append(c700880RUl6.LIZ);
                sb6.append(' ');
                sb6.append(c700880RUl6.LJ);
                sb6.append(' ');
                sb6.append(c700880RUl6.LJFF);
                CKBeautyLog.LIZ(StringBuilderCache.release(sb6));
            }
            this.LIZJ.LJI(c1373940lkT.LIZ);
            return;
        }
        if (abstractC1373880lkN instanceof C1373920lkR) {
            for (C700880RUl c700880RUl7 : ((C1373920lkR) abstractC1373880lkN).LIZ) {
                InterfaceC1392410mEG interfaceC1392410mEG7 = CKBeautyLog.LIZ;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("PreFetchBeautyData-Step hhhhh: changedDataList:ResetData.newData: ");
                sb7.append(c700880RUl7.LIZ);
                sb7.append(' ');
                sb7.append(c700880RUl7.LJ);
                sb7.append(' ');
                sb7.append(c700880RUl7.LJFF);
                CKBeautyLog.LIZ(StringBuilderCache.release(sb7));
            }
            this.LIZJ.LJII();
            return;
        }
        if (abstractC1373880lkN instanceof C1373850lkK) {
            this.LJ.LIZLLL(new ALambdaS502S0200000_29(this, (CKBeautyEffectManager) abstractC1373880lkN, (AbstractC1373880lkN<C700880RUl>) 7));
            this.LJ.LIZLLL(AFLambdaS387S0000000_29.get$arr$(21));
        } else {
            if (!(abstractC1373880lkN instanceof C1373860lkL)) {
                throw new NoWhenBranchMatchedException();
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new CKBeautyEffectManager$dispatchChangedData$11(this, abstractC1373880lkN, null), 3, null);
        }
    }

    public CKBeautyEffectManager(DefaultBeautyEffectDataImpl effectData, LogicComponent lifeCycleOwner, InterfaceC1373870lkM effectOperation, C1391850mDM abConfig) {
        Intrinsics.checkNotNullParameter(effectData, "effectData");
        Intrinsics.checkNotNullParameter(lifeCycleOwner, "lifeCycleOwner");
        Intrinsics.checkNotNullParameter(effectOperation, "effectOperation");
        Intrinsics.checkNotNullParameter(abConfig, "abConfig");
        this.LIZ = effectData;
        this.LIZIZ = lifeCycleOwner;
        this.LIZJ = effectOperation;
        this.LIZLLL = abConfig;
        this.LJ = new MutableStateContainer<>(new C1356390lIA(0));
    }
}
