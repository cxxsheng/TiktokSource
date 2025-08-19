package com.ss.android.ugc.aweme.aggregation.repository;

import X.C1674340tYz;
import X.C21629519e6;
import X.InterfaceC1658660t9h;
import Y.ACallableS392S0100000_4;
import Y.ACallableS57S0101000_33;
import Y.AConsumerS120S0100000_33;
import Y.AFunctionS465S0100000_33;
import android.text.TextUtils;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aggregation.api.StoryFeedApiCall;
import com.ss.android.ugc.aweme.aggregation.repository.StoryFeedPagedRepo;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.story.model.StoryLoadDirection;
import com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.StoryGroupStruct;
import com.ss.android.ugc.aweme.feed.model.StoryStruct;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS133S0101000_33;
import kotlin.jvm.internal.ALambdaS61S1300000_33;
import kotlin.jvm.internal.ALambdaS78S1000000_27;
import kotlin.jvm.internal.ALambdaS7S1102000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes28.dex */
public final class StoryFeedPagedRepo extends StoryFeedRepository {
    public final int LJFF;
    public final StoryGroupStruct LJI;
    public int LJII;
    public StoryStruct[] LJIIIIZZ;
    public final ConcurrentHashMap<String, StoryGroupStruct> LJIIIZ;
    public List<? extends StoryStruct> LJIIJ;
    public final ConcurrentHashMap<Integer, Integer> LJIIJJI;
    public final CopyOnWriteArrayList<Integer> LJIIL;
    public final List<String> LJIILIIL;
    public final ConcurrentHashMap<Integer, Integer> LJIILJJIL;
    public final StoryFeedApiCall LJIILL;
    public final LinkedBlockingQueue<Pair<Integer, Long>> LJIILLIIL;
    public final AtomicBoolean LJIIZILJ;
    public final PublishSubject<Pair<Integer, Long>> LJIJ;
    public final PublishSubject<Pair<String, Integer>> LJIJI;
    public Disposable LJIJJ;
    public int LJIJJLI;
    public long LJIL;

    @Override // X.InterfaceC1658610t9c
    public final void onClear() {
        LJIILJJIL();
    }

    @Override // X.InterfaceC1658610t9c
    public final int getTotalCount() {
        return this.LJIIJ.size();
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Observable<Pair<String, Integer>> LJIIJJI() {
        Observable<Pair<String, Integer>> observableSubscribeOn = this.LJIJI.subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    public final void LJIILJJIL() {
        this.LJIILLIIL.clear();
        this.LJIIZILJ.set(false);
        Disposable disposable = this.LJIJJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJIJJ = null;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final List<Aweme> LIZLLL() {
        Aweme story;
        List<? extends StoryStruct> list = this.LJIIJ;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (StoryStruct storyStruct : list) {
            if (storyStruct != null) {
                story = storyStruct.getStory();
            } else {
                story = null;
            }
            arrayList.add(story);
        }
        return arrayList;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final int LJ() {
        String aid;
        if (!PhotosService.LIZIZ.LIZ()) {
            return getTotalCount();
        }
        int totalCount = getTotalCount();
        Iterator<T> it = this.LJIIJ.iterator();
        int i = 0;
        int i2 = totalCount;
        while (it.hasNext()) {
            it.next();
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            int iLJIILLIIL = LJIILLIIL(i);
            if (iLJIILLIIL > 0) {
                i2 += iLJIILLIIL - 1;
            }
            i = i3;
        }
        InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aid:");
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" totalCount:");
        sb.append(totalCount);
        sb.append(" progressCount:");
        sb.append(i2);
        interfaceC1658660t9hLJIJJLI.log("StoryRepository", StringBuilderCache.release(sb));
        return i2;
    }

    public final void LJIJJLI() {
        List list = ArraysKt___ArraysKt.toList(this.LJIIIIZZ);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (!this.LJIIL.contains(Integer.valueOf(i))) {
                arrayList.add(obj);
            }
            i = i2;
        }
        this.LJIIJ = arrayList;
        this.LJIIJJI.clear();
        List listSorted = CollectionsKt___CollectionsKt.sorted(CollectionsKt___CollectionsKt.toList(this.LJIIL));
        int size = listSorted.size();
        int size2 = this.LJIIJ.size();
        for (int i3 = 0; i3 < size2; i3++) {
            int i4 = i3 + size;
            for (int i5 = size - 1; -1 < i5; i5--) {
                if (i4 <= ((Integer) listSorted.get(i5)).intValue()) {
                    i4--;
                }
            }
            this.LJIIJJI.put(Integer.valueOf(i3), Integer.valueOf(i4));
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Aweme LJI(int i) {
        StoryStruct storyStruct = (StoryStruct) CollectionsKt___CollectionsKt.getOrNull(this.LJIIJ, i);
        if (storyStruct != null) {
            return storyStruct.getStory();
        }
        return null;
    }

    public final Observable<StoryStruct> LJIILL(final int i) {
        this.LJIIZILJ.set(true);
        Observable<StoryStruct> observableDoFinally = LJIJ(i, 0, null, "").doFinally(new Action() { // from class: X.0tYu
            @Override // io.reactivex.functions.Action
            public final void run() {
                this.a.LJIIZILJ.set(false);
                Pair<Integer, Long> pairPoll = this.a.LJIILLIIL.poll();
                if (pairPoll != null) {
                    int i2 = i;
                    StoryFeedPagedRepo storyFeedPagedRepo = this.a;
                    InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("last task finish, next index ");
                    sb.append(i2);
                    sb.append(", ");
                    sb.append(pairPoll);
                    interfaceC1658660t9hLJIJJLI.log("StoryRepository", StringBuilderCache.release(sb));
                    storyFeedPagedRepo.LJIJ.onNext(pairPoll);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableDoFinally, "doFinally(...)");
        return observableDoFinally;
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final boolean LIZ(int i) {
        int iIntValue;
        Aweme awemeLJI = LJI(i);
        Integer num = this.LJIIJJI.get(Integer.valueOf(i));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = i;
        }
        int size = this.LJIIL.size();
        int size2 = ((ArrayList) this.LJIILIIL).size();
        if (C21629519e6.LJIILJJIL(awemeLJI) && iIntValue != -1 && !this.LJIIL.contains(Integer.valueOf(iIntValue)) && size + size2 < this.LJII - 1) {
            LJIIL(iIntValue);
            this.LJIIL.add(Integer.valueOf(iIntValue));
            InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(" checkInvalidStory index ");
            sb.append(i);
            sb.append(" invalidPositions ");
            sb.append(this.LJIIL);
            interfaceC1658660t9hLJIJJLI.log("StoryRepository", StringBuilderCache.release(sb));
            LJIJJLI();
            return true;
        }
        return false;
    }

    public final int LJIILLIIL(int i) {
        Aweme story;
        List<ImageUrlStruct> list;
        StoryStruct storyStruct = (StoryStruct) CollectionsKt___CollectionsKt.getOrNull(this.LJIIJ, i);
        if (storyStruct != null && (story = storyStruct.getStory()) != null && C21629519e6.LJJJJI(story) && (list = story.images) != null) {
            return list.size();
        }
        Integer num = this.LJIIJJI.get(Integer.valueOf(i));
        if (num != null) {
            Integer num2 = this.LJIILJJIL.get(Integer.valueOf(num.intValue()));
            if (num2 != null) {
                return num2.intValue();
            }
            return 0;
        }
        return 0;
    }

    public final void LJIJJ(StoryGroupStruct storyGroupStruct) {
        List<StoryStruct> storyList;
        Aweme story;
        String requestId;
        if (storyGroupStruct != null && (storyList = storyGroupStruct.getStoryList()) != null) {
            int i = 0;
            for (Object obj : storyList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                StoryStruct storyStruct = (StoryStruct) obj;
                if (storyStruct != null && (story = storyStruct.getStory()) != null) {
                    if (TextUtils.isEmpty(story.getRequestId())) {
                        Aweme aweme = this.LIZ;
                        if (aweme != null) {
                            requestId = aweme.getRequestId();
                        } else {
                            requestId = null;
                        }
                        story.setRequestId(requestId);
                    }
                    int offset = storyGroupStruct.getOffset() + i;
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(story.getAid());
                    sb.append(this.LJFF);
                    iRequestIdServiceLJ.LIZJ(offset, StringBuilderCache.release(sb), story.getRequestId());
                }
                i = i2;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final void LIZIZ(String str) {
        String aid;
        Aweme story;
        StoryGroupStruct storyGroupStruct;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            LJIILJJIL();
            List mutableList = ArraysKt___ArraysKt.toMutableList(this.LJIIIIZZ);
            ArraysKt___ArraysJvmKt.fill$default(this.LJIIIIZZ, (Object) null, 0, 0, 6, (Object) null);
            CollectionsKt__MutableCollectionsKt.removeAll(mutableList, (Function1) new ALambdaS78S1000000_27(str, 4));
            this.LJII = mutableList.size();
            this.LJIIIIZZ = (StoryStruct[]) mutableList.toArray(new StoryStruct[0]);
            if (this.LIZJ == 5 && (storyGroupStruct = this.LJIIIZ.get(str)) != null) {
                storyGroupStruct.setTotal(storyGroupStruct.getTotal() - 1);
                storyGroupStruct.getTotal();
            }
            Iterator it = mutableList.iterator();
            int i = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                StoryStruct storyStruct = (StoryStruct) it.next();
                if (storyStruct != null && (story = storyStruct.getStory()) != null) {
                    aid = story.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(aid, str)) {
                    if (i != -1) {
                        int size = this.LJIIL.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            Integer num = this.LJIIL.get(i2);
                            if (num.intValue() > i) {
                                this.LJIIL.set(i2, Integer.valueOf(num.intValue() - 1));
                            }
                        }
                    }
                } else {
                    i++;
                }
            }
            this.LJIIIZ.remove(str);
            ((ArrayList) this.LJIILIIL).remove(str);
            LJIJJLI();
            FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI().log("StoryRepository", "deleteItem size: " + this.LJII);
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final void LJII(Aweme aweme) {
        StoryGroupStruct storyGroupStruct;
        String aid = aweme.getAid();
        if (aid != null && !StringsKt__StringsKt.isBlank(aid)) {
            LJIILJJIL();
            if (this.LIZJ == 5 && (storyGroupStruct = this.LJIIIZ.get(aweme.getAid())) != null) {
                storyGroupStruct.setTotal(storyGroupStruct.getTotal() + 1);
                storyGroupStruct.getTotal();
            }
            List mutableList = ArraysKt___ArraysKt.toMutableList(this.LJIIIIZZ);
            ArraysKt___ArraysJvmKt.fill$default(this.LJIIIIZZ, (Object) null, 0, 0, 6, (Object) null);
            mutableList.add(new StoryStruct(aweme, true, ""));
            this.LJII = mutableList.size();
            this.LJIIIIZZ = (StoryStruct[]) mutableList.toArray(new StoryStruct[0]);
            String aid2 = aweme.getAid();
            if (aid2 != null && !((ArrayList) this.LJIILIIL).contains(aid2)) {
                ((ArrayList) this.LJIILIIL).add(aid2);
            }
            LJIJJLI();
            InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("insertItem size: ");
            sb.append(this.LJII);
            interfaceC1658660t9hLJIJJLI.log("StoryRepository", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final Observable<Aweme> LJIIIZ(int i) {
        int iIntValue;
        Observable map;
        Aweme story;
        Integer num = this.LJIIJJI.get(Integer.valueOf(i));
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = i;
        }
        if (iIntValue >= 0 && iIntValue < this.LJII) {
            StoryStruct storyStruct = (StoryStruct) ArraysKt___ArraysKt.getOrNull(this.LJIIIIZZ, iIntValue);
            if (storyStruct != null && (story = storyStruct.getStory()) != null) {
                map = Observable.fromCallable(new ACallableS392S0100000_4(story, 7)).doOnSubscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS133S0101000_33(this, iIntValue, 8), 25));
            } else {
                map = LJIIZILJ(iIntValue).map(new AFunctionS465S0100000_33(AFLambdaS385S0000000_27.get$arr$(29), 8));
            }
            Observable<Aweme> observableSubscribeOn = map.subscribeOn(Schedulers.io());
            Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
            return observableSubscribeOn;
        }
        InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load Story index ");
        sb.append(i);
        sb.append(" apiIndex ");
        sb.append(iIntValue);
        sb.append(" invalid ");
        interfaceC1658660t9hLJIJJLI.log("StoryRepository", StringBuilderCache.release(sb));
        Observable<Aweme> observableError = Observable.error((Callable<? extends Throwable>) new Callable() { // from class: X.01S6
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return new RuntimeException("load Story index invalid");
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        return observableError;
    }

    public final Observable<StoryStruct> LJIIZILJ(int i) {
        int i2;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (ArraysKt___ArraysKt.getOrNull(this.LJIIIIZZ, i) == null) {
            linkedHashSet.add(Integer.valueOf(i));
        }
        int i3 = 1;
        do {
            int i4 = i + i3;
            if (i4 <= this.LJII - 1 && ArraysKt___ArraysKt.getOrNull(this.LJIIIIZZ, i4) == null) {
                linkedHashSet.add(Integer.valueOf(i4));
            }
            int i5 = i - i3;
            if ((i5 >= 0 || (i5 = i5 + this.LJII) >= 0) && i5 <= this.LJII - 1 && ArraysKt___ArraysKt.getOrNull(this.LJIIIIZZ, i5) == null) {
                linkedHashSet.add(Integer.valueOf(i5));
            }
            int i6 = this.LJII;
            if (i4 >= i6 && (i2 = i4 - i6) <= i6 - 1 && ArraysKt___ArraysKt.getOrNull(this.LJIIIIZZ, i2) == null) {
                linkedHashSet.add(Integer.valueOf(i2));
            }
            i3++;
        } while (i3 <= 2);
        InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload index set ");
        sb.append(linkedHashSet);
        sb.append(", load index:");
        sb.append(i);
        interfaceC1658660t9hLJIJJLI.log("StoryRepository", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedHashSet, 10));
        Iterator it = linkedHashSet.iterator();
        while (it.hasNext()) {
            arrayList.add(Observable.defer(new ACallableS57S0101000_33(this, ((Number) it.next()).intValue(), 1)));
        }
        Observable<StoryStruct> observableDoOnSubscribe = Observable.concat(arrayList).doOnError(new AConsumerS120S0100000_33((Function1) AFLambdaS356S0000000_4.get$arr$(171), 25)).doOnSubscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 138), 25));
        Intrinsics.checkNotNullExpressionValue(observableDoOnSubscribe, "doOnSubscribe(...)");
        return observableDoOnSubscribe;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014a  */
    /* JADX WARN: Type inference failed for: r0v106 */
    /* JADX WARN: Type inference failed for: r0v107, types: [com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel] */
    /* JADX WARN: Type inference failed for: r0v179 */
    /* JADX WARN: Type inference failed for: r0v180 */
    /* JADX WARN: Type inference failed for: r0v46 */
    /* JADX WARN: Type inference failed for: r0v47, types: [com.ss.ugc.aweme.GeneralLabelStruct] */
    /* JADX WARN: Type inference failed for: r1v28, types: [com.ss.android.ugc.aweme.feed.model.Aweme] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(com.ss.android.ugc.aweme.feed.model.StoryGroupStruct r15) {
        /*
            Method dump skipped, instructions count: 1158
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aggregation.repository.StoryFeedPagedRepo.LJIILIIL(com.ss.android.ugc.aweme.feed.model.StoryGroupStruct):void");
    }

    @Override // com.ss.android.ugc.aweme.familiar.feed.api.story.repository.StoryFeedRepository
    public final int LJFF(int i, int i2) {
        String aid;
        int iLJIILLIIL;
        if (!PhotosService.LIZIZ.LIZ()) {
            return i;
        }
        int i3 = i2 + i;
        Iterator<T> it = this.LJIIJ.iterator();
        int i4 = 0;
        while (it.hasNext()) {
            it.next();
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            if (i4 < i && (iLJIILLIIL = LJIILLIIL(i4)) > 0) {
                i3 += iLJIILLIIL - 1;
            }
            i4 = i5;
        }
        InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aid:");
        Aweme aweme = this.LIZ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(" position:");
        sb.append(i);
        sb.append(" progressPosition:");
        sb.append(i3);
        interfaceC1658660t9hLJIJJLI.log("StoryRepository", StringBuilderCache.release(sb));
        return i3;
    }

    public final Observable<StoryGroupStruct> LJIJI(Aweme aweme, StoryGroupStruct storyGroupStruct, boolean z) {
        long headCursor;
        StoryLoadDirection storyLoadDirection;
        if (z) {
            headCursor = storyGroupStruct.getTailCursor();
        } else {
            headCursor = storyGroupStruct.getHeadCursor();
        }
        String strValueOf = String.valueOf(headCursor);
        C1674340tYz c1674340tYz = new C1674340tYz(aweme, this.LIZIZ, this.LIZJ, storyGroupStruct.getMinCursor(), storyGroupStruct.getMaxCursor(), storyGroupStruct.getNeedNormal(), storyGroupStruct.getHasInsertId());
        if (z) {
            storyLoadDirection = StoryLoadDirection.LOAD_MORE;
        } else {
            storyLoadDirection = StoryLoadDirection.LOAD_PRE;
        }
        Intrinsics.checkNotNullParameter(storyLoadDirection, "<set-?>");
        c1674340tYz.LJIILJJIL = storyLoadDirection;
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c1674340tYz.LJIILIIL = strValueOf;
        StoryFeedApiCall storyFeedApiCall = this.LJIILL;
        storyFeedApiCall.getClass();
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("cursor", c1674340tYz.LJIILIIL), TuplesKt.to("direct", String.valueOf(c1674340tYz.LJIILJJIL.getValue())));
        String str = c1674340tYz.LJIIJJI;
        if (str != null && !TextUtils.isEmpty(str)) {
            mapMutableMapOf.put("has_insert_id", c1674340tYz.LJIIJJI);
        }
        Observable<StoryGroupStruct> observableDoOnError = storyFeedApiCall.LIZ(c1674340tYz, mapMutableMapOf).doOnNext(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 139), 25)).doOnError(new AConsumerS120S0100000_33((Function1) new ALambdaS61S1300000_33(this, storyGroupStruct, aweme, strValueOf, 1), 25));
        Intrinsics.checkNotNullExpressionValue(observableDoOnError, "doOnError(...)");
        return observableDoOnError;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Observable<StoryStruct> LJIJ(final int i, int i2, StoryGroupStruct storyGroupStruct, String str) {
        Pair pair;
        int size;
        boolean z;
        long headCursor;
        Observable<StoryGroupStruct> observableLJIJI;
        Observable observableFlatMap;
        List<StoryStruct> storyList;
        FamiliarFeedService familiarFeedService = FamiliarFeedService.INSTANCE;
        InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI = familiarFeedService.getFamiliarStoryService().LJIJJLI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loopLoad times,index:");
        sb.append(i);
        sb.append(", loopCount:");
        sb.append(i2);
        sb.append(' ');
        interfaceC1658660t9hLJIJJLI.log("StoryRepository", StringBuilderCache.release(sb));
        if (ArraysKt___ArraysKt.getOrNull(this.LJIIIIZZ, i) != null) {
            Observable<StoryStruct> observableFromCallable = Observable.fromCallable(new ACallableS57S0101000_33(this, i, 2));
            Intrinsics.checkNotNullExpressionValue(observableFromCallable, "fromCallable(...)");
            return observableFromCallable;
        }
        if (i2 >= 2) {
            InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI2 = familiarFeedService.getFamiliarStoryService().LJIJJLI();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("loopLoadNearby count over limit, index:");
            sb2.append(i);
            interfaceC1658660t9hLJIJJLI2.log("StoryRepository", StringBuilderCache.release(sb2));
            Observable<StoryStruct> observableError = Observable.error((Callable<? extends Throwable>) new Callable() { // from class: X.01Rz
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("loopLoadNearby count over limit,index:");
                    sb3.append(i);
                    sb3.append(' ');
                    return new RuntimeException(StringBuilderCache.release(sb3));
                }
            });
            Intrinsics.checkNotNull(observableError);
            return observableError;
        }
        if (storyGroupStruct != null && ((storyList = storyGroupStruct.getStoryList()) == null || storyList.isEmpty())) {
            InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI3 = familiarFeedService.getFamiliarStoryService().LJIJJLI();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("loopLoad stop, because last request StoryGroupStruct.storyList is empty , index:");
            sb3.append(i);
            interfaceC1658660t9hLJIJJLI3.log("StoryRepository", StringBuilderCache.release(sb3));
            Observable<StoryStruct> observableError2 = Observable.error((Callable<? extends Throwable>) new Callable() { // from class: X.01UK
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("loopLoad stop, because last request StoryGroupStruct.storyList is empty , index:");
                    sb4.append(i);
                    return new RuntimeException(StringBuilderCache.release(sb4));
                }
            });
            Intrinsics.checkNotNull(observableError2);
            return observableError2;
        }
        if (i == 0) {
            StoryGroupStruct storyGroupStructM842clone = this.LJI.m842clone();
            Intrinsics.checkNotNullExpressionValue(storyGroupStructM842clone, "clone(...)");
            storyGroupStructM842clone.setTailCursor(-1L);
            pair = new Pair(-1, storyGroupStructM842clone);
        } else {
            int iAbs = UserPublishActiveness.INVALID_VALUE;
            Pair pair2 = null;
            for (StoryGroupStruct storyGroupStruct2 : this.LJIIIZ.values()) {
                Intrinsics.checkNotNullExpressionValue(storyGroupStruct2, "next(...)");
                StoryGroupStruct storyGroupStruct3 = storyGroupStruct2;
                List<StoryStruct> storyList2 = storyGroupStruct3.getStoryList();
                if (storyList2 != null && (size = storyList2.size()) > 0) {
                    if (Math.abs(storyGroupStruct3.getOffset() - i) < iAbs && storyGroupStruct3.getHeadCursor() != 0) {
                        iAbs = Math.abs(storyGroupStruct3.getOffset() - i);
                        pair2 = new Pair(Integer.valueOf(storyGroupStruct3.getOffset()), storyGroupStruct3);
                    }
                    int offset = (storyGroupStruct3.getOffset() + size) - 1;
                    int i3 = offset - i;
                    if (Math.abs(i3) < iAbs && storyGroupStruct3.getTailCursor() != 0) {
                        iAbs = Math.abs(i3);
                        pair2 = new Pair(Integer.valueOf(offset), storyGroupStruct3);
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            if (pair2 != null) {
                arrayList.add(pair2);
            }
            StoryGroupStruct storyGroupStructM842clone2 = this.LJI.m842clone();
            Intrinsics.checkNotNullExpressionValue(storyGroupStructM842clone2, "clone(...)");
            storyGroupStructM842clone2.setTailCursor(-1L);
            arrayList.add(new Pair(-1, storyGroupStructM842clone2));
            pair = (Pair) CollectionsKt___CollectionsKt.first(CollectionsKt___CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: X.0E3H
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    Pair o1 = (Pair) obj;
                    Pair o2 = (Pair) obj2;
                    Intrinsics.checkNotNullParameter(o1, "o1");
                    Intrinsics.checkNotNullParameter(o2, "o2");
                    return Math.abs(((Number) o1.getFirst()).intValue() - i) - Math.abs(((Number) o2.getFirst()).intValue() - i);
                }
            }));
        }
        if (((Number) pair.getFirst()).intValue() <= i) {
            z = true;
        } else {
            z = false;
        }
        StoryGroupStruct storyGroupStruct4 = (StoryGroupStruct) pair.getSecond();
        if (z) {
            headCursor = storyGroupStruct4.getTailCursor();
        } else {
            headCursor = storyGroupStruct4.getHeadCursor();
        }
        String strValueOf = String.valueOf(headCursor);
        if (TextUtils.equals(str, strValueOf)) {
            InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI4 = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("loopLoad stop, because last request nearby cursor is same to last , index:");
            sb4.append(i);
            interfaceC1658660t9hLJIJJLI4.log("StoryRepository", StringBuilderCache.release(sb4));
            observableFlatMap = Observable.error((Callable<? extends Throwable>) new Callable() { // from class: X.01UL
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("loopLoad stop, because last request nearby cursor is same to last , index:");
                    sb5.append(i);
                    return new RuntimeException(StringBuilderCache.release(sb5));
                }
            });
        } else {
            InterfaceC1658660t9h interfaceC1658660t9hLJIJJLI5 = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIJJLI();
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("loopLoad: index ");
            sb5.append(i);
            sb5.append(" isForward ");
            sb5.append(z);
            sb5.append(" cursor ");
            sb5.append(strValueOf);
            interfaceC1658660t9hLJIJJLI5.log("StoryRepository", StringBuilderCache.release(sb5));
            Aweme aweme = this.LIZ;
            int iIntValue = ((Number) pair.getFirst()).intValue();
            if (aweme == null) {
                observableLJIJI = Observable.error((Callable<? extends Throwable>) new Callable() { // from class: X.01S7
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return new RuntimeException("no valid story found");
                    }
                });
                Intrinsics.checkNotNullExpressionValue(observableLJIJI, "error(...)");
            } else if (iIntValue >= 0) {
                observableLJIJI = LJIJI(aweme, (StoryGroupStruct) pair.getSecond(), z);
            } else {
                StoryGroupStruct storyGroupStructM842clone3 = this.LJI.m842clone();
                Intrinsics.checkNotNullExpressionValue(storyGroupStructM842clone3, "clone(...)");
                storyGroupStructM842clone3.setTailCursor(-1L);
                observableLJIJI = LJIJI(aweme, storyGroupStructM842clone3, true);
            }
            observableFlatMap = observableLJIJI.flatMap(new AFunctionS465S0100000_33(new ALambdaS7S1102000_33(this, i, i2, strValueOf, 1), 8));
        }
        Intrinsics.checkNotNull(observableFlatMap);
        return observableFlatMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StoryFeedPagedRepo(int i, int i2, int i3, Aweme aweme, String enterFrom) {
        super(enterFrom, aweme, i);
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.LJFF = i2;
        StoryGroupStruct storyGroupStruct = (aweme == null || (storyGroupStruct = aweme.getStoryGroup()) == null) ? new StoryGroupStruct(CollectionsKt__CollectionsKt.emptyList(), 0, 0) : storyGroupStruct;
        this.LJI = storyGroupStruct;
        i3 = i3 <= 0 ? storyGroupStruct.getTotal() : i3;
        this.LJII = i3;
        StoryStruct[] storyStructArr = new StoryStruct[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            storyStructArr[i4] = null;
        }
        this.LJIIIIZZ = storyStructArr;
        this.LJIIIZ = new ConcurrentHashMap<>();
        this.LJIIJ = CollectionsKt__CollectionsKt.emptyList();
        this.LJIIJJI = new ConcurrentHashMap<>();
        this.LJIIL = new CopyOnWriteArrayList<>();
        this.LJIILIIL = new ArrayList();
        this.LJIILJJIL = new ConcurrentHashMap<>();
        this.LJIILL = new StoryFeedApiCall();
        this.LJIILLIIL = new LinkedBlockingQueue<>();
        this.LJIIZILJ = new AtomicBoolean(false);
        PublishSubject<Pair<Integer, Long>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIJ = publishSubjectCreate;
        PublishSubject<Pair<String, Integer>> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJIJI = publishSubjectCreate2;
        LJIJJ(this.LJI);
        LJIILIIL(this.LJI);
        LJIIL(this.LJI.getOffset());
    }
}
