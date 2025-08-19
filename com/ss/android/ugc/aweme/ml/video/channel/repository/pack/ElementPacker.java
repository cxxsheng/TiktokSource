package com.ss.android.ugc.aweme.ml.video.channel.repository.pack;

import X.C19910212oT;
import X.C19910412oV;
import X.C1B7A;
import X.InterfaceC19910312oU;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes42.dex */
public interface ElementPacker {
    int LIZ();

    boolean LIZIZ();

    boolean LIZJ(Aweme aweme);

    void LIZLLL();

    void LJ(Aweme aweme);

    String LJFF();

    boolean LJI(Aweme aweme);

    C1B7A LJII(InterfaceC19910312oU interfaceC19910312oU, boolean z, Function1<? super Aweme, Boolean> function1);

    void clear();

    String getKey();

    ConcurrentLinkedDeque<Aweme> getList();

    int getPriority();

    public static final class DefaultImpls {
        public static C1B7A LIZ(ElementPacker elementPacker, InterfaceC19910312oU packState, boolean z, final Function1<? super Aweme, Boolean> allowRepair) {
            int iLIZ;
            int size;
            Object next;
            Object objCreateFailure;
            Intrinsics.checkNotNullParameter(packState, "packState");
            Intrinsics.checkNotNullParameter(allowRepair, "allowRepair");
            ArrayList arrayList = new ArrayList();
            if (packState instanceof C19910412oV) {
                iLIZ = elementPacker.LIZ();
            } else if (packState instanceof C19910212oT) {
                iLIZ = ((C19910212oT) packState).LIZIZ;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            if (elementPacker.getList().size() < iLIZ) {
                if (!elementPacker.LIZIZ() && elementPacker.LIZ() % 2 == 0 && elementPacker.getList().size() % 2 != 0) {
                    size = elementPacker.getList().size() - 1;
                } else {
                    size = elementPacker.getList().size();
                }
            } else {
                size = iLIZ;
            }
            if (z) {
                if (size < 0) {
                    size = 0;
                }
                try {
                    List list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.take(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(elementPacker.getList()), new Function1<Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker$provideData$2$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Boolean invoke(Aweme aweme) {
                            Aweme aweme2 = aweme;
                            Function1<Aweme, Boolean> function1 = allowRepair;
                            Intrinsics.checkNotNull(aweme2);
                            return function1.invoke(aweme2);
                        }
                    }), size));
                    arrayList.addAll(list);
                    elementPacker.getList().removeAll(list);
                    size = list.size();
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.rep.pac2.ele5", "pro12d", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Result.m1865boximpl(objCreateFailure);
            } else {
                for (int i = 0; i < size; i++) {
                    Aweme awemePoll = elementPacker.getList().poll();
                    if (awemePoll != null) {
                        arrayList.add(awemePoll);
                    }
                }
            }
            if (iLIZ == size) {
                return new C1B7A(arrayList, C19910412oV.LIZ);
            }
            if (!Intrinsics.areEqual(elementPacker.LJFF(), elementPacker.getKey())) {
                int i2 = iLIZ - size;
                if (elementPacker.LJFF() == null) {
                    return new C1B7A(arrayList, new C19910212oT(elementPacker.getKey(), i2));
                }
                C19910212oT c19910212oT = new C19910212oT(elementPacker.getKey(), i2);
                ServiceManager.get();
                Set setCom_ss_android_ugc_aweme_ml_video_channel_repository_pack_ElementPacker = MonsterSingleTon.com_ss_android_ugc_aweme_ml_video_channel_repository_pack_ElementPacker(false);
                Intrinsics.checkNotNullExpressionValue(setCom_ss_android_ugc_aweme_ml_video_channel_repository_pack_ElementPacker, "getServices(...)");
                Iterator it = setCom_ss_android_ugc_aweme_ml_video_channel_repository_pack_ElementPacker.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((ElementPacker) next).getKey(), elementPacker.LJFF())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ElementPacker elementPacker2 = (ElementPacker) next;
                if (elementPacker2 == null) {
                    return new C1B7A(arrayList, c19910212oT);
                }
                C1B7A c1b7aLJII = elementPacker2.LJII(c19910212oT, true, new ElementPacker$provideData$patchResult$1(elementPacker));
                Iterator<T> it2 = c1b7aLJII.LIZ.iterator();
                while (it2.hasNext()) {
                    elementPacker.LJ((Aweme) it2.next());
                }
                arrayList.addAll(c1b7aLJII.LIZ);
                if (c1b7aLJII.LIZ.isEmpty()) {
                    elementPacker.LIZLLL();
                }
                InterfaceC19910312oU interfaceC19910312oU = c1b7aLJII.LIZIZ;
                C19910412oV c19910412oV = C19910412oV.LIZ;
                if (Intrinsics.areEqual(interfaceC19910312oU, c19910412oV)) {
                    return new C1B7A(arrayList, c19910412oV);
                }
                return new C1B7A(arrayList, new C19910212oT(elementPacker.getKey(), i2 - c1b7aLJII.LIZ.size()));
            }
            throw new Error("error: loop depend");
        }
    }
}
