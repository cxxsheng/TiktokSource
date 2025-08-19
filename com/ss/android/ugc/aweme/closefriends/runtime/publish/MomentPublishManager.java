package com.ss.android.ugc.aweme.closefriends.runtime.publish;

import X.C1771850w6G;
import X.C1773240w8V;
import X.C1773350w8g;
import X.C1773360w8h;
import X.C1773450w8q;
import X.InterfaceC1773250w8W;
import Y.ACallableS422S0100000_35;
import Y.AComparatorS78S0000000_25;
import android.content.Context;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.closefriends.runtime.ab.MomentCameraRemoteSettings;
import com.ss.android.ugc.aweme.closefriends.runtime.data.draft.MomentDraft;
import com.ss.android.ugc.aweme.closefriends.runtime.data.draft.MomentDraftDbStorage;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishManager;
import com.ss.android.ugc.aweme.closefriends.runtime.publish.MomentPublishSerialQueue;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel;
import com.ss.android.ugc.aweme.services.social.closefriends.IPublishStateChangeEvent;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishExtra;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPublishState;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.tools.CukaieManifest;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS333S0000000_35;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MomentPublishManager implements IMomentPublishManager {
    public static final MomentPublishManager LIZ = new MomentPublishManager();
    public static final MomentPublishSerialQueue LIZIZ = new MomentPublishSerialQueue(AFLambdaS387S0000000_29.get$arr$(60));
    public static final PublishSubject<IPublishStateChangeEvent> LIZJ;
    public static final PublishSubject<IMomentPublishModel> LIZLLL;
    public static Function0<Unit> LJ;
    public static final PublishSubject LJFF;

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager
    public final Observable<IPublishStateChangeEvent> getOnPublishStateChangeEvent() {
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager
    public final Observable<IMomentPublishModel> observePublishFakeSuccess() {
        Observable<IMomentPublishModel> observableObserveOn = LIZLLL.observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    static {
        PublishSubject<IPublishStateChangeEvent> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZJ = publishSubjectCreate;
        PublishSubject<IMomentPublishModel> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        LIZLLL = publishSubjectCreate2;
        LJFF = publishSubjectCreate;
        ThreadExtensionKt.LIZLLL(0L, AFLambdaS333S0000000_35.get$arr$(130));
        Task.callInBackground(new Callable() { // from class: X.0w8a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (!C1773300w8b.LIZ) {
                    C1773300w8b.LIZ = true;
                    C1795780wir.LIZ().getAccountService().LIZ(new InterfaceC1774780wAz() { // from class: X.0w8e
                        @Override // X.InterfaceC1774780wAz
                        public final void LIZIZ() {
                        }

                        @Override // X.InterfaceC1774780wAz
                        public final void LIZLLL(C1775560wCF newUser) {
                            Intrinsics.checkNotNullParameter(newUser, "newUser");
                        }

                        @Override // X.InterfaceC1774780wAz
                        public final void LIZ(C1775560wCF user) {
                            Intrinsics.checkNotNullParameter(user, "user");
                            Task.callInBackground(new Callable() { // from class: X.0w8d
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    C1773300w8b.LIZ();
                                    return Unit.INSTANCE;
                                }
                            });
                        }

                        @Override // X.InterfaceC1774780wAz
                        public final void LIZJ(C1775560wCF oldUser, C1775560wCF newUser) {
                            Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                            Intrinsics.checkNotNullParameter(newUser, "newUser");
                            Task.callInBackground(new Callable() { // from class: X.0w8f
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    C1773300w8b.LIZ();
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                    });
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager
    public final Observable<IPublishStateChangeEvent> observePublishFail() {
        Observable<IPublishStateChangeEvent> observableObserveOn = LIZJ.filter(new C1773350w8g(AFLambdaS387S0000000_29.get$arr$(61))).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager
    public final Observable<IPublishStateChangeEvent> observePublishSuccess() {
        Observable<IPublishStateChangeEvent> observableObserveOn = LIZJ.filter(new C1773350w8g(AFLambdaS387S0000000_29.get$arr$(62))).observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        return observableObserveOn;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager
    public final boolean isTaskRunning(IMomentPublishModel iMomentPublishModel) {
        if (getTaskState(iMomentPublishModel) == MomentPublishState.RUNNING) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager
    public final MomentPublishState getTaskState(IMomentPublishModel iMomentPublishModel) {
        String publishId;
        MomentPublishState state;
        if (iMomentPublishModel != null && (publishId = iMomentPublishModel.getPublishId()) != null && publishId.length() != 0) {
            IMomentPublishModel iMomentPublishModelLIZ = LIZ(publishId);
            if (iMomentPublishModelLIZ == null || (state = iMomentPublishModelLIZ.getState()) == null) {
                return MomentPublishState.IDLE;
            }
            return state;
        }
        return MomentPublishState.IDLE;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager
    public final Observable<List<IMomentPublishModel>> loadDraft(final boolean z) {
        Observable<List<IMomentPublishModel>> observableSubscribeOn = Observable.fromCallable(new Callable() { // from class: X.0w8U
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v27, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v1, types: [com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishModel] */
            /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v3, types: [X.0w8S] */
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List<MomentDraft> listEmptyList;
                List listEmptyList2;
                NowCameraFacing nowCameraFacing;
                Object objCreateFailure;
                List<String> listFilterNotNull;
                Object objCreateFailure2;
                List<String> listFilterNotNull2;
                boolean z2;
                Object objCreateFailure3;
                MomentPublishExtra momentPublishExtra;
                boolean z3;
                FilterBean filterBean;
                InterfaceC1773250w8W interfaceC1773250w8WLIZJ = C1773240w8V.LIZJ();
                if (interfaceC1773250w8WLIZJ == null || (listEmptyList = interfaceC1773250w8WLIZJ.LIZLLL()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                if (z) {
                    MomentPublishManager momentPublishManager = MomentPublishManager.LIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis() - TimeUnit.MINUTES.toMillis(MomentCameraRemoteSettings.LIZ().LIZLLL());
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    if (listEmptyList != null) {
                        for (MomentDraft momentDraft : listEmptyList) {
                            if (momentDraft.getUpdateTime() >= jCurrentTimeMillis && !momentDraft.isPublished()) {
                                arrayList2.add(momentDraft);
                            } else {
                                arrayList.add(momentDraft);
                            }
                        }
                    }
                    int iLJ = MomentCameraRemoteSettings.LIZ().LJ();
                    if (arrayList2.size() > iLJ) {
                        if (arrayList2.size() > 1) {
                            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList2, new AComparatorS78S0000000_25(85));
                        }
                        arrayList.addAll(arrayList2.subList(0, arrayList2.size() - iLJ));
                    }
                    arrayList2.clear();
                    if (!arrayList.isEmpty()) {
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            C1773240w8V.LIZIZ((MomentDraft) it.next());
                        }
                        InterfaceC1773250w8W interfaceC1773250w8WLIZJ2 = C1773240w8V.LIZJ();
                        if (interfaceC1773250w8WLIZJ2 != null) {
                            interfaceC1773250w8WLIZJ2.delete(arrayList);
                        }
                    }
                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        arrayList3.add(((MomentDraft) it2.next()).getPublishId());
                    }
                    MomentPublishSerialQueue momentPublishSerialQueue = MomentPublishManager.LIZIZ;
                    momentPublishSerialQueue.getClass();
                    CollectionsKt__MutableCollectionsKt.removeAll(momentPublishSerialQueue.LIZJ, new ALambdaS919S0100000_35(arrayList3, (List<String>) 136));
                    listEmptyList2 = arrayList3;
                } else {
                    listEmptyList2 = CollectionsKt__CollectionsKt.emptyList();
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : listEmptyList) {
                    if (!listEmptyList2.contains(((MomentDraft) obj).getPublishId())) {
                        arrayList4.add(obj);
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadDraft, total:");
                sb.append(listEmptyList.size());
                sb.append(", valid:");
                sb.append(arrayList4.size());
                sb.append(", deleteIds:【");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(listEmptyList2, null, null, null, 0, null, null, 63, null));
                sb.append((char) 12305);
                C1771850w6G.LJIIIIZZ(StringBuilderCache.release(sb));
                List<MomentDraft> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList4, new AComparatorS78S0000000_25(43));
                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                for (MomentDraft momentDraft2 : listSortedWith) {
                    MomentPublishManager momentPublishManager2 = MomentPublishManager.LIZ;
                    ?? LIZ2 = MomentPublishManager.LIZ(momentDraft2.getPublishId());
                    if (LIZ2 == 0) {
                        LIZ2 = new C1773210w8S();
                        String publishId = momentDraft2.getPublishId();
                        Intrinsics.checkNotNullParameter(publishId, "<set-?>");
                        LIZ2.LIZ = publishId;
                        LIZ2.LIZIZ = momentDraft2.getCreateTime();
                        LIZ2.LIZJ = momentDraft2.getUpdateTime();
                        LIZ2.LIZLLL = momentDraft2.getType();
                        LIZ2.LJII = momentDraft2.getFilePath();
                        LIZ2.LJIIIIZZ = momentDraft2.getFilePathSecondary();
                        LIZ2.LJIILLIIL = true;
                        LIZ2.LJ = momentDraft2.getVideoType();
                        LIZ2.LJFF = momentDraft2.getVideoTypeSecondary();
                        LIZ2.LJIIJ = momentDraft2.getCoverFilePath();
                        LIZ2.LJIIJJI = momentDraft2.getCoverFilePathSecondary();
                        LIZ2.LJIILIIL = momentDraft2.getCanvasWidth();
                        LIZ2.LJIIL = momentDraft2.getCanvasHeight();
                        C1769760w2t c1769760w2t = NowCameraFacing.Companion;
                        int cameraFacing = momentDraft2.getCameraFacing();
                        c1769760w2t.getClass();
                        if (cameraFacing != 1) {
                            if (cameraFacing != 2) {
                                nowCameraFacing = NowCameraFacing.Rear;
                            } else {
                                nowCameraFacing = NowCameraFacing.RearWide;
                            }
                        } else {
                            nowCameraFacing = NowCameraFacing.Front;
                        }
                        Intrinsics.checkNotNullParameter(nowCameraFacing, "<set-?>");
                        LIZ2.LJIILJJIL = nowCameraFacing;
                        String sourceType = momentDraft2.getSourceType();
                        Intrinsics.checkNotNullParameter(sourceType, "<set-?>");
                        LIZ2.LJI = sourceType;
                        LIZ2.LJIJI = momentDraft2.getPermissionType();
                        LIZ2.LJIJJ = CollectionsKt___CollectionsKt.toMutableList((Collection) C1795780wir.LIZ().getCommonService().LIZIZ().LIZ(momentDraft2.getPartSeeUserListJson()));
                        LIZ2.LJIJJLI = momentDraft2.getPainted();
                        LIZ2.LJIL = momentDraft2.getTextAdded();
                        FilterBean filterBean2 = null;
                        try {
                            Object objFromJson = CukaieManifest.LJ().fromJson(momentDraft2.getExtraUploadText(), new TypeToken<List<? extends String>>() { // from class: X.01mg
                            }.getType());
                            if (!(objFromJson instanceof List)) {
                                objFromJson = null;
                            }
                            objCreateFailure = (List) objFromJson;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.clo.ru.pu.mom3", "tpubmod", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        List list = (List) objCreateFailure;
                        if (list != null) {
                            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(list);
                        } else {
                            listFilterNotNull = null;
                        }
                        LIZ2.LJJII = listFilterNotNull;
                        try {
                            Object objFromJson2 = CukaieManifest.LJ().fromJson(momentDraft2.getExtraUploadFrames(), new TypeToken<List<? extends String>>() { // from class: X.01mh
                            }.getType());
                            if (!(objFromJson2 instanceof List)) {
                                objFromJson2 = null;
                            }
                            objCreateFailure2 = (List) objFromJson2;
                            Result.m1866constructorimpl(objCreateFailure2);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.clo.ru.pu.mom3", "tpubmod", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure2 = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure2);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure2)) {
                            objCreateFailure2 = null;
                        }
                        List list2 = (List) objCreateFailure2;
                        if (list2 != null) {
                            listFilterNotNull2 = CollectionsKt___CollectionsKt.filterNotNull(list2);
                        } else {
                            listFilterNotNull2 = null;
                        }
                        LIZ2.LJIIIZ = listFilterNotNull2;
                        LIZ2.LJJ = momentDraft2.getActivityVideoType();
                        LIZ2.LJJI = momentDraft2.getActivityExtraJson();
                        LIZ2.LJJIII = momentDraft2.getRetakeCount();
                        LIZ2.setBeautifyId(momentDraft2.getBeautifyId());
                        LIZ2.LJJIIJZLJL = momentDraft2.getEnableFlash();
                        LIZ2.LJJIIZ = momentDraft2.getZoom();
                        if (momentDraft2.getPublishExtraJson().length() == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (z2) {
                            momentPublishExtra = null;
                        } else {
                            try {
                                Object objFromJson3 = CukaieManifest.LJ().fromJson(momentDraft2.getPublishExtraJson(), new TypeToken<MomentPublishExtra>() { // from class: X.0w8Y
                                }.getType());
                                if (!(objFromJson3 instanceof MomentPublishExtra)) {
                                    objFromJson3 = null;
                                }
                                objCreateFailure3 = (MomentPublishExtra) objFromJson3;
                                Result.m1866constructorimpl(objCreateFailure3);
                            } catch (Throwable th3) {
                                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.clo.ru.pu.mom3", "tpubmod", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure3 = ResultKt.createFailure(th3);
                                Result.m1866constructorimpl(objCreateFailure3);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure3)) {
                                objCreateFailure3 = null;
                            }
                            momentPublishExtra = (MomentPublishExtra) objCreateFailure3;
                        }
                        LIZ2.LJJIFFI = momentPublishExtra;
                        LIZ2.LJJIJIIJI = momentDraft2.getFilterList();
                        if (momentDraft2.getFilterExtraJson().length() == 0) {
                            z3 = true;
                        } else {
                            z3 = false;
                        }
                        if (!z3) {
                            try {
                                Object objFromJson4 = CukaieManifest.LJ().fromJson(momentDraft2.getFilterExtraJson(), new TypeToken<FilterBean>() { // from class: X.0w8X
                                }.getType());
                                if (!(objFromJson4 instanceof FilterBean)) {
                                    objFromJson4 = null;
                                }
                                FilterBean filterBean3 = (FilterBean) objFromJson4;
                                Result.m1866constructorimpl(filterBean3);
                                filterBean = filterBean3;
                            } catch (Throwable th4) {
                                CatcherTrace.reportThrowable(th4, "c.s.a.u.aw.clo.ru.pu.mom3", "tpubmod", "java/lang/Throwable", ProfileManager.VERSION);
                                ?? CreateFailure = ResultKt.createFailure(th4);
                                Result.m1866constructorimpl(CreateFailure);
                                filterBean = CreateFailure;
                            }
                            if (!Result.m1872isFailureimpl(filterBean)) {
                                filterBean2 = filterBean;
                            }
                            filterBean2 = filterBean2;
                        }
                        LIZ2.LJJIJ = filterBean2;
                        LIZ2.LJJIJL = 0;
                        LIZ2.LJJIJLIJ = momentDraft2.getNotesMomentText();
                        LIZ2.LJJIL = momentDraft2.getPublishCalendarTime();
                        LIZ2.LJJIZ = momentDraft2.getNotesMomentAudioWave();
                        LIZ2.LJIJ = momentDraft2.getVideoDuration();
                    }
                    arrayList5.add(LIZ2);
                }
                return arrayList5;
            }
        }).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public static IMomentPublishModel LIZ(String publishId) {
        IMomentPublishModel next;
        Object next2;
        MomentPublishSerialQueue momentPublishSerialQueue = LIZIZ;
        momentPublishSerialQueue.getClass();
        Intrinsics.checkNotNullParameter(publishId, "publishId");
        Iterator<IMomentPublishModel> it = momentPublishSerialQueue.LIZJ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getPublishId(), publishId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        IMomentPublishModel iMomentPublishModel = next;
        if (iMomentPublishModel == null) {
            Iterator it2 = ((ArrayList) momentPublishSerialQueue.LIZLLL).iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (Intrinsics.areEqual(((C1773360w8h) next2).LIZ.getPublishId(), publishId)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            C1773360w8h c1773360w8h = (C1773360w8h) next2;
            if (c1773360w8h == null) {
                return null;
            }
            return c1773360w8h.LIZ;
        }
        return iMomentPublishModel;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager
    public final boolean deletePendingTask(IMomentPublishModel iMomentPublishModel) {
        String publishId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("deletePendingTask publishId=");
        if (iMomentPublishModel != null) {
            publishId = iMomentPublishModel.getPublishId();
        } else {
            publishId = null;
        }
        sb.append(publishId);
        C1771850w6G.LJIIIIZZ(StringBuilderCache.release(sb));
        if (iMomentPublishModel == null) {
            return false;
        }
        if (isTaskRunning(iMomentPublishModel)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("deletePendingTask publishId=");
            sb2.append(iMomentPublishModel.getPublishId());
            sb2.append(" task is running, skip");
            C1771850w6G.LJIIIIZZ(StringBuilderCache.release(sb2));
            return false;
        }
        MomentPublishSerialQueue momentPublishSerialQueue = LIZIZ;
        momentPublishSerialQueue.getClass();
        boolean zRemove = momentPublishSerialQueue.LIZJ.remove(iMomentPublishModel);
        MomentDraftDbStorage momentDraftDbStorage = C1773240w8V.LIZ;
        MomentDraft draft = C1773450w8q.LIZ(iMomentPublishModel);
        Intrinsics.checkNotNullParameter(draft, "draft");
        InterfaceC1773250w8W interfaceC1773250w8WLIZJ = C1773240w8V.LIZJ();
        if (interfaceC1773250w8WLIZJ != null) {
            interfaceC1773250w8WLIZJ.delete(CollectionsKt__CollectionsJVMKt.listOf(draft));
        }
        C1773240w8V.LIZIZ(draft);
        return zRemove;
    }

    @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentPublishManager
    public final void commitRetryTask(Context context, IMomentPublishModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("commitRetryTask publishId=");
        sb.append(model.getPublishId());
        C1771850w6G.LJIIIIZZ(StringBuilderCache.release(sb));
        if (model.isValid() && model.isIdleOrFailed() && context != null) {
            model.setIsDraft(true);
            model.moveToState(MomentPublishState.PENDING);
            model.setUpdateTime(System.currentTimeMillis());
            if (model.getVideoType() == 0 && !TextUtils.isEmpty(model.getFilePath())) {
                model.setVideoDuration(FileMetaInfoQueryManager.LJIIJ(1000, model.getFilePath()));
            }
            Task.callInBackground(new ACallableS422S0100000_35(model, 8));
        }
    }
}
