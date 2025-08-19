package com.ss.android.ugc.aweme.invite.multiselect;

import X.C15CD;
import X.C1847860y4r;
import X.C20529915Ew;
import X.C20605015dF;
import X.C500380Jd3;
import X.InterfaceC20605115dG;
import Y.AComparatorS92S0000000_42;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactService;
import com.ss.android.ugc.aweme.invite.model.InvitePanelConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS69S1300000_42;

/* loaded from: classes38.dex */
public final class MultiSelectPanelModel {
    public final InvitePanelConfig LIZ;
    public final Context LIZIZ;
    public C15CD LIZJ;
    public List<C20605015dF> LIZLLL;
    public List<C20605015dF> LJ;
    public final CompositeDisposable LJFF = new CompositeDisposable();
    public final Map<String, Disposable> LJI = new HashMap();
    public final List<C20605015dF> LJII = new ArrayList();
    public final MultiSelectPanelModel$searchCallback$1 LJIIIIZZ;
    public final InterfaceC20605115dG LJIIIZ;
    public IUserActiveViewModel LJIIJ;

    public final void LIZIZ(long j) {
        List<C20605015dF> list = this.LIZLLL;
        List<C20605015dF> list2 = this.LJ;
        if (list != null && list2 != null) {
            this.LIZLLL = null;
            this.LJ = null;
            ArrayList arrayList = (ArrayList) this.LJII;
            arrayList.clear();
            arrayList.addAll(list);
            arrayList.addAll(list2);
            long jCurrentTimeMillis = System.currentTimeMillis() - j;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch ");
            sb.append(((ArrayList) this.LJII).size());
            sb.append(" recent contacts and recommended users cost ");
            sb.append(jCurrentTimeMillis);
            sb.append(" ms");
            C20529915Ew.LIZ(StringBuilderCache.release(sb));
            C15CD c15cd = this.LIZJ;
            if (c15cd != null) {
                c15cd.onRefreshResult(this.LJII);
            }
        }
    }

    public MultiSelectPanelModel(InvitePanelConfig invitePanelConfig, Context context) {
        C1847860y4r c1847860y4rLJJLIIIIJ;
        IExternalContactService contactService;
        this.LIZ = invitePanelConfig;
        this.LIZIZ = context;
        MultiSelectPanelModel$searchCallback$1 multiSelectPanelModel$searchCallback$1 = new MultiSelectPanelModel$searchCallback$1(this);
        this.LJIIIIZZ = multiSelectPanelModel$searchCallback$1;
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (contactService = iIMServiceCreateIIMServicebyMonsterPlugin.getContactService()) != null) {
            c1847860y4rLJJLIIIIJ = contactService.LJJLIIIIJ(multiSelectPanelModel$searchCallback$1);
        } else {
            c1847860y4rLJJLIIIIJ = null;
        }
        this.LJIIIZ = c1847860y4rLJJLIIIIJ;
    }

    public final void LIZ(final List list, final Function1 function1) {
        IUserActiveViewModel iUserActiveViewModelLIZJ;
        IImUserActiveService userActiveStatusService;
        final ArrayList arrayList = new ArrayList();
        if (list.isEmpty()) {
            function1.invoke(arrayList);
            return;
        }
        for (Object obj : list) {
            C20605015dF c20605015dF = new C20605015dF();
            c20605015dF.LIZ = 4;
            c20605015dF.LIZJ = obj;
            arrayList.add(c20605015dF);
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.invite.multiselect.MultiSelectPanelModel$convertResult$returnResult$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetch active status of ");
                sb.append(list.size());
                sb.append(" users cost ");
                sb.append(jCurrentTimeMillis2);
                sb.append(" ms");
                C20529915Ew.LIZ(StringBuilderCache.release(sb));
                function1.invoke(arrayList);
                return Unit.INSTANCE;
            }
        };
        if (this.LJIIJ == null) {
            IIMService iIMService = IMProxy.get();
            if (iIMService != null && (userActiveStatusService = iIMService.getUserActiveStatusService()) != null) {
                iUserActiveViewModelLIZJ = userActiveStatusService.LIZJ(this.LIZIZ, UserActiveFetchScene.SHARE_PULL);
            } else {
                iUserActiveViewModelLIZJ = null;
            }
            this.LJIIJ = iUserActiveViewModelLIZJ;
        }
        IUserActiveViewModel iUserActiveViewModel = this.LJIIJ;
        if (iUserActiveViewModel != null) {
            String strLIZ = C500380Jd3.LIZ();
            ((HashMap) this.LJI).put(strLIZ, Observable.interval(2L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS69S1300000_42(this, (MultiSelectPanelModel) strLIZ, (String) arrayList, (List<C20605015dF>) function0, (Function0<Unit>) 3), 65)));
            iUserActiveViewModel.r81(list, UserActiveFetchScene.SHARE_PULL, 0, new ALambdaS69S1300000_42(this, (MultiSelectPanelModel) strLIZ, (String) arrayList, (List<C20605015dF>) function0, (Function0<Unit>) 2));
        } else {
            if (arrayList.size() > 1) {
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS92S0000000_42(1));
            }
            function0.invoke();
        }
    }
}
