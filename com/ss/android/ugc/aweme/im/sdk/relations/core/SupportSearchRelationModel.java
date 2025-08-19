package com.ss.android.ugc.aweme.im.sdk.relations.core;

import X.InterfaceC1845390y0s;
import Y.AConsumerS123S0100000_36;
import Y.AFunctionS468S0100000_36;
import Y.AOSubscribeS81S1100000_8;
import Y.AOSubscribeS84S1100000_13;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.ALambdaS161S1100000_36;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class SupportSearchRelationModel extends BaseRelationModel {
    public int h;
    public int i;
    public String j;
    public InterfaceC1845390y0s k;
    public final Lazy l;

    public final void LJIIJJI() {
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Integer num5;
        Integer num6 = this.b.LJIILL;
        if ((num6 != null && num6.intValue() == 1) || (((num = this.b.LJIILL) != null && num.intValue() == 47) || (((num2 = this.b.LJIILL) != null && num2.intValue() == 24) || (((num3 = this.b.LJIILL) != null && num3.intValue() == 50) || (((num4 = this.b.LJIILL) != null && num4.intValue() == 31) || ((num5 = this.b.LJIILL) != null && num5.intValue() == 28)))))) {
            String str = this.j;
            if (str != null && str.length() != 0) {
                String str2 = this.j;
                Intrinsics.checkNotNull(str2);
                Disposable disposableSubscribe = Observable.create(new AOSubscribeS84S1100000_13(this, str2, 0)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS161S1100000_36(this, str2, 16), 60), new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 382), 60));
                ((CompositeDisposable) this.l.getValue()).clear();
                ((CompositeDisposable) this.l.getValue()).add(disposableSubscribe);
                return;
            }
            return;
        }
        String str3 = this.j;
        if (str3 != null && str3.length() != 0) {
            List<IMContact> listLIZ = LIZ();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZ) {
                if (obj instanceof IMUser) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                IMContact iMContact = (IMContact) it.next();
                Intrinsics.checkNotNull(iMContact, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.service.model.IMUser");
                arrayList2.add(iMContact);
            }
            String str4 = this.j;
            Intrinsics.checkNotNull(str4);
            this.j = null;
            Disposable disposableSubscribe2 = Observable.create(new AOSubscribeS81S1100000_8(arrayList2, str4, 2)).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS468S0100000_36(new ALambdaS892S0100000_8(this, 280), 6)).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS161S1100000_36(this, str4, 15), 60), new AConsumerS123S0100000_36((Function1) new ALambdaS920S0100000_36(this, 381), 60));
            ((CompositeDisposable) this.l.getValue()).clear();
            ((CompositeDisposable) this.l.getValue()).add(disposableSubscribe2);
        }
    }

    public final void search(String str) {
        if (str != null && str.length() != 0) {
            this.j = str;
            LJIIJJI();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportSearchRelationModel(String source, RelationFilterParams parameters) {
        super(source, parameters);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        this.h = UserPublishActiveness.INVALID_VALUE;
        this.i = UserPublishActiveness.INVALID_VALUE;
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(641));
    }
}
