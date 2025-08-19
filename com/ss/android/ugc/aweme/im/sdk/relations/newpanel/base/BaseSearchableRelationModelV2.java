package com.ss.android.ugc.aweme.im.sdk.relations.newpanel.base;

import X.InterfaceC1840830xtW;
import X.InterfaceC1840840xtX;
import X.InterfaceC1840850xtY;
import X.InterfaceC383400Etr;
import Y.AConsumerS123S0100000_36;
import Y.AOSubscribeS84S1100000_13;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1021S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class BaseSearchableRelationModelV2 implements InterfaceC1840850xtY<IMContact>, InterfaceC1840830xtW {
    public InterfaceC1840840xtX<IMContact> a;
    public InterfaceC1840850xtY<IMContact> b;
    public InterfaceC383400Etr<IMContact> c;
    public Disposable d;

    public void LIZIZ() {
    }

    public abstract List<IMContact> LIZJ();

    @Override // X.InterfaceC1840850xtY
    public final void D2(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        InterfaceC1840850xtY<IMContact> interfaceC1840850xtY = this.b;
        if (interfaceC1840850xtY != null) {
            interfaceC1840850xtY.D2(t2);
        }
    }

    public final void LJ(final String keyword) {
        Disposable disposable;
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        InterfaceC383400Etr<IMContact> interfaceC383400Etr = this.c;
        if (interfaceC383400Etr != null) {
            interfaceC383400Etr.LIZ(keyword, new ALambdaS1021S0100000_36(this, 6), LIZJ());
            return;
        }
        final ALambdaS1021S0100000_36 aLambdaS1021S0100000_36 = new ALambdaS1021S0100000_36(this, 7);
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (IMContact iMContact : LIZJ()) {
            if (!hashSet.contains(iMContact.getSingleId())) {
                hashSet.add(iMContact.getSingleId());
                arrayList.add(iMContact);
            }
        }
        Disposable disposable2 = this.d;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.d) != null) {
            disposable.dispose();
        }
        this.d = Observable.create(new AOSubscribeS84S1100000_13(arrayList, keyword, 1)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new Function1<List<IMContact>, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.base.BaseSearchableRelationModelV2$defaultDoSearch$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<IMContact> list) {
                aLambdaS1021S0100000_36.invoke(keyword, list, null);
                return Unit.INSTANCE;
            }
        }, 66), new AConsumerS123S0100000_36((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.relations.newpanel.base.BaseSearchableRelationModelV2$defaultDoSearch$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                aLambdaS1021S0100000_36.invoke(keyword, null, th);
                return Unit.INSTANCE;
            }
        }, 66));
    }

    @Override // X.InterfaceC1840850xtY
    public final void LLI(String keyword, List list) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        InterfaceC1840850xtY<IMContact> interfaceC1840850xtY = this.b;
        if (interfaceC1840850xtY != null) {
            interfaceC1840850xtY.LLI(keyword, list);
        }
    }

    public final void LIZLLL(String str, List<? extends IMContact> list, Throwable th) {
        Integer numValueOf;
        if (th != null) {
            InterfaceC1840850xtY<IMContact> interfaceC1840850xtY = this.b;
            if (interfaceC1840850xtY != null) {
                interfaceC1840850xtY.D2(th);
            }
            IMModuleTag iMModuleTag = IMModuleTag.SHARE_SEARCH;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSearchError: keyword=");
            sb.append(str);
            sb.append(" found ");
            sb.append(th.getMessage());
            IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            return;
        }
        InterfaceC1840850xtY<IMContact> interfaceC1840850xtY2 = this.b;
        if (interfaceC1840850xtY2 != null) {
            interfaceC1840850xtY2.LLI(str, list);
        }
        IMModuleTag iMModuleTag2 = IMModuleTag.SHARE_SEARCH;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onSearchResult: keyword=");
        sb2.append(str);
        sb2.append(" found ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb2.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
    }
}
