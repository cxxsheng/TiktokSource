package com.ss.android.ugc.aweme.closefriends.notes;

import X.AbstractC1407010mbo;
import X.C103D;
import X.C1406990mbm;
import X.C1534050pui;
import X.C802830VUo;
import X.C8284035j;
import Y.AConsumerS117S0100000_30;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.closefriends.colorring.UcColorRingDataProvider;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class NotesDataCenter {
    public static final Set<AbstractC1407010mbo> LIZ = new LinkedHashSet();
    public static final NotesDataRepository<NotesInfo> LIZIZ = new NotesDataRepository<>();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(141));
    public static final C1534050pui LIZLLL = new C1534050pui();
    public static boolean LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;

    public static void LIZ() {
        NotesDataRepository<NotesInfo> notesDataRepository = LIZIZ;
        notesDataRepository.LIZJ().clear();
        notesDataRepository.LIZIZ().clear();
        ((ConcurrentHashSet) LIZJ.getValue()).clear();
        LIZLLL.LIZ.clear();
        LJ = false;
    }

    public static void LIZJ() {
        String key = AccountProxyService.userService().getCurUserId();
        NotesDataRepository<NotesInfo> notesDataRepository = LIZIZ;
        Intrinsics.checkNotNull(key);
        notesDataRepository.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        notesDataRepository.LIZJ().remove(key);
        Set<AbstractC1407010mbo> set = LIZ;
        ArrayList arrayList = new ArrayList();
        for (AbstractC1407010mbo abstractC1407010mbo : set) {
            if (Intrinsics.areEqual(abstractC1407010mbo.LIZ, key)) {
                arrayList.add(abstractC1407010mbo);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC1407010mbo) it.next()).LIZ(new C1406990mbm(key, (NotesInfo) null, UpdateOpType.DELETE, 6));
        }
    }

    static {
        Observable<IPublishStateChangeEvent> onPublishStateChangeEvent;
        Observable<IPublishStateChangeEvent> observableObserveOn;
        Observable<IPublishStateChangeEvent> observableObservePublishSuccess;
        Observable<IMomentPublishModel> observableObservePublishFakeSuccess;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(212));
        LJFF = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(142));
        LJI = lazy2;
        AccountProxyService.userService().addUserChangeListener((C103D) lazy2.getValue());
        if (C8284035j.LIZ()) {
            IMomentPublishManager iMomentPublishManager = (IMomentPublishManager) lazy.getValue();
            if (iMomentPublishManager != null && (observableObservePublishFakeSuccess = iMomentPublishManager.observePublishFakeSuccess()) != null) {
                final AFLambdaS387S0000000_29 aFLambdaS387S0000000_29 = AFLambdaS387S0000000_29.get$arr$(54);
                Observable<IMomentPublishModel> observableFilter = observableObservePublishFakeSuccess.filter(new Predicate(aFLambdaS387S0000000_29) { // from class: X.0mer
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS387S0000000_29, "function");
                        this.a = aFLambdaS387S0000000_29;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                });
                if (observableFilter != null) {
                    observableFilter.subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS387S0000000_29.get$arr$(55), 567), new AConsumerS117S0100000_30((Function1) AFLambdaS358S0000000_6.get$arr$(266), 567));
                }
            }
            IMomentPublishManager iMomentPublishManager2 = (IMomentPublishManager) lazy.getValue();
            if (iMomentPublishManager2 != null && (observableObservePublishSuccess = iMomentPublishManager2.observePublishSuccess()) != null) {
                final AFLambdaS387S0000000_29 aFLambdaS387S0000000_292 = AFLambdaS387S0000000_29.get$arr$(56);
                Observable<IPublishStateChangeEvent> observableFilter2 = observableObservePublishSuccess.filter(new Predicate(aFLambdaS387S0000000_292) { // from class: X.0mer
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS387S0000000_292, "function");
                        this.a = aFLambdaS387S0000000_292;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                });
                if (observableFilter2 != null) {
                    observableFilter2.subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS387S0000000_29.get$arr$(57), 567), new AConsumerS117S0100000_30((Function1) AFLambdaS358S0000000_6.get$arr$(267), 567));
                }
            }
            IMomentPublishManager iMomentPublishManager3 = (IMomentPublishManager) lazy.getValue();
            if (iMomentPublishManager3 != null && (onPublishStateChangeEvent = iMomentPublishManager3.getOnPublishStateChangeEvent()) != null) {
                final AFLambdaS387S0000000_29 aFLambdaS387S0000000_293 = AFLambdaS387S0000000_29.get$arr$(52);
                Observable<IPublishStateChangeEvent> observableFilter3 = onPublishStateChangeEvent.filter(new Predicate(aFLambdaS387S0000000_293) { // from class: X.0mer
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS387S0000000_293, "function");
                        this.a = aFLambdaS387S0000000_293;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                });
                if (observableFilter3 != null && (observableObserveOn = observableFilter3.observeOn(AndroidSchedulers.mainThread())) != null) {
                    observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS387S0000000_29.get$arr$(53), 567), new AConsumerS117S0100000_30((Function1) AFLambdaS358S0000000_6.get$arr$(265), 567));
                }
            }
        }
        if (C8284035j.LIZ()) {
            UcColorRingDataProvider.LIZ().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS387S0000000_29.get$arr$(58), 567), new AConsumerS117S0100000_30((Function1) AFLambdaS358S0000000_6.get$arr$(268), 567));
        }
    }

    public static boolean LIZLLL(IMomentPublishModel iMomentPublishModel) {
        String sourceType;
        String sourceType2 = null;
        if (iMomentPublishModel != null) {
            sourceType = iMomentPublishModel.getSourceType();
        } else {
            sourceType = null;
        }
        if (!Intrinsics.areEqual(sourceType, "notes")) {
            if (iMomentPublishModel != null) {
                sourceType2 = iMomentPublishModel.getSourceType();
            }
            if (!Intrinsics.areEqual(sourceType2, "voice")) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static IMomentPublishModel LJFF(String str) {
        Object next;
        Iterator it = ((ConcurrentHashSet) LIZJ.getValue()).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((IMomentPublishModel) next).getPublishId(), str)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (IMomentPublishModel) next;
    }

    public static NotesInfo LIZIZ(String str) {
        NotesInfo next;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        Long createTime;
        Long createTime2;
        Iterator<NotesInfo> it = LIZIZ.LIZIZ().iterator();
        NotesInfo notesInfoLJI = null;
        long jLongValue4 = 0;
        if (!it.hasNext()) {
            next = null;
        } else {
            next = it.next();
            if (it.hasNext()) {
                Long createTime3 = next.getCreateTime();
                if (createTime3 != null) {
                    jLongValue = createTime3.longValue();
                } else {
                    jLongValue = 0;
                }
                do {
                    NotesInfo next2 = it.next();
                    Long createTime4 = next2.getCreateTime();
                    if (createTime4 != null) {
                        jLongValue2 = createTime4.longValue();
                    } else {
                        jLongValue2 = 0;
                    }
                    if (jLongValue < jLongValue2) {
                        next = next2;
                        jLongValue = jLongValue2;
                    }
                } while (it.hasNext());
            }
        }
        NotesInfo notesInfo = next;
        NotesInfo notesInfoLIZ = LIZIZ.LIZ(str);
        if (notesInfoLIZ != null) {
            notesInfoLJI = LJI(notesInfoLIZ, str);
        }
        if (notesInfo != null && (createTime2 = notesInfo.getCreateTime()) != null) {
            jLongValue3 = createTime2.longValue();
        } else {
            jLongValue3 = 0;
        }
        if (notesInfoLJI != null && (createTime = notesInfoLJI.getCreateTime()) != null) {
            jLongValue4 = createTime.longValue();
        }
        if (jLongValue3 < jLongValue4) {
            return notesInfoLJI;
        }
        return notesInfo;
    }

    public static NotesInfo LJI(NotesInfo notesInfo, String key) {
        long jLongValue;
        Long textTtl = notesInfo.getTextTtl();
        long jLongValue2 = 0;
        if (textTtl == null || textTtl.longValue() != 0) {
            long jLIZ = C802830VUo.LIZ();
            Long createTime = notesInfo.getCreateTime();
            if (createTime != null) {
                jLongValue = createTime.longValue();
            } else {
                jLongValue = 0;
            }
            Long textTtl2 = notesInfo.getTextTtl();
            if (textTtl2 != null) {
                jLongValue2 = textTtl2.longValue();
            }
            if (jLIZ > jLongValue + jLongValue2) {
                NotesDataRepository<NotesInfo> notesDataRepository = LIZIZ;
                notesDataRepository.getClass();
                Intrinsics.checkNotNullParameter(key, "key");
                notesDataRepository.LIZJ().remove(key);
                return null;
            }
            return notesInfo;
        }
        return notesInfo;
    }

    public static void LJ(String uid, String aid, boolean z) {
        String itemId;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(aid, "aid");
        NotesInfo notesInfoLIZ = LIZIZ.LIZ(uid);
        if (notesInfoLIZ != null && (itemId = notesInfoLIZ.getItemId()) != null && Intrinsics.areEqual(itemId, aid)) {
            notesInfoLIZ.setHasDigg(z);
        }
    }
}
