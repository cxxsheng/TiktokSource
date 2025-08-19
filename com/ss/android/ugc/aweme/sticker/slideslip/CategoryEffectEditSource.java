package com.ss.android.ugc.aweme.sticker.slideslip;

import X.C0G6C;
import X.C0G6O;
import X.C0G7Y;
import X.C414580G7h;
import X.C414600G7j;
import X.InterfaceC413960G4x;
import X.InterfaceC414540G7d;
import X.InterfaceC414560G7f;
import Y.AComparatorS63S0000000_9;
import Y.AConsumerS97S0100000_9;
import Y.AFunctionS443S0100000_9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.sticker.model.PropInfoData;
import com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* loaded from: classes2.dex */
public final class CategoryEffectEditSource extends DefaultStickerSource {
    public final Lazy<C0G6O> LJJIJ;
    public final Lazy<C0G6C> LJJIJIIJI;
    public final Lazy<InterfaceC414560G7f> LJJIJIIJIL;
    public final Lazy<InterfaceC413960G4x> LJJIJIL;
    public final List<EffectCategoryModel> LJJIJL;
    public final Mutex LJJIJLIJ;

    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource
    public final String LJJIFFI() {
        String str = this.LJI;
        if (str == null) {
            return "hot";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource
    public final void LJIJJLI(InterfaceC414540G7d repository) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.LJIILLIIL.add(repository.LJJIFFI().map(new AFunctionS443S0100000_9(AFLambdaS362S0000000_9.get$arr$(432), 13)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS893S0100000_9(this, 671), 74)));
    }

    public static final Pair<List<Effect>, Boolean> LJJIJIIJI(CategoryEffectEditSource categoryEffectEditSource, String str, List<? extends Effect> list) {
        CopyOnWriteArrayList<C0G7Y> copyOnWriteArrayList = categoryEffectEditSource.LJIILJJIL;
        ArrayList arrayList = new ArrayList();
        Iterator<C0G7Y> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            C0G7Y next = it.next();
            C0G7Y c0g7y = next;
            try {
                String key = C414600G7j.LIZIZ(categoryEffectEditSource).get(c0g7y.LIZIZ).getKey();
                if (key.length() == 0 && C414580G7h.LIZ && Intrinsics.areEqual(str, categoryEffectEditSource.LJJIFFI()) && c0g7y.LJ) {
                    key = categoryEffectEditSource.LJJIFFI();
                }
                if (Intrinsics.areEqual(str, key)) {
                    arrayList.add(next);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.sli3.cat11", "pocatdupd3sti1ifnee1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (!arrayList.isEmpty()) {
            categoryEffectEditSource.LJIILJJIL.removeAll(arrayList);
        }
        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS63S0000000_9(16));
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = listSortedWith.iterator();
        while (it2.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, ((C0G7Y) it2.next()).LIZ);
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            Object next2 = it3.next();
            if (hashSet.add(((Effect) next2).getEffectId())) {
                arrayList3.add(next2);
            }
        }
        if (!arrayList3.isEmpty()) {
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                arrayList4.add(((Effect) it4.next()).getId());
            }
            ArrayList arrayList5 = new ArrayList();
            for (Object obj : list) {
                if (!arrayList4.contains(((Effect) obj).getId())) {
                    arrayList5.add(obj);
                }
            }
            return new Pair<>(CollectionsKt___CollectionsKt.plus((Collection) arrayList3, (Iterable) arrayList5), Boolean.TRUE);
        }
        return new Pair<>(list, Boolean.FALSE);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x003d  */
    @Override // com.ss.android.ugc.aweme.sticker.repository.internals.main.DefaultStickerSource, com.ss.android.ugc.aweme.sticker.repository.api.IStickerSource
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final androidx.lifecycle.MutableLiveData LJIJJ(java.util.Map r13, java.lang.String r14, boolean r15, boolean r16) {
        /*
            r12 = this;
            java.lang.String r0 = "category"
            r4 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r1 = "video_uri"
            r10 = r13
            if (r10 == 0) goto L5b
            java.util.Set r0 = r10.keySet()
            if (r0 == 0) goto L5b
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L5b
            if (r10 == 0) goto L59
            java.lang.Object r0 = r10.get(r1)
            java.lang.String r0 = (java.lang.String) r0
        L1f:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
        L22:
            androidx.lifecycle.MutableLiveData r2 = r12.LJJ(r0)
            if (r15 == 0) goto L58
            java.lang.Object r0 = r2.getValue()
            if (r0 == 0) goto L3d
            java.lang.Object r0 = r2.getValue()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = (com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper) r0
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r1 = r0.LIZIZ
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper$STATUS r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.STATUS.ERROR
            if (r1 != r0) goto L58
        L3d:
            com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper r0 = com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper.LIZJ()
            r2.setValue(r0)
            X.0G7d r0 = r12.LJIILL
            if (r0 == 0) goto L58
            X.0G4p r3 = new X.0G4p
            r5 = 0
            r11 = 126(0x7e, float:1.77E-43)
            r9 = r16
            r6 = r5
            r7 = r5
            r8 = r5
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r0.LIZLLL(r3)
        L58:
            return r2
        L59:
            r0 = 0
            goto L1f
        L5b:
            r0 = r4
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.CategoryEffectEditSource.LJIJJ(java.util.Map, java.lang.String, boolean, boolean):androidx.lifecycle.MutableLiveData");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LJJIJ(com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel r16, boolean r17, java.lang.String r18, kotlin.coroutines.Continuation<? super kotlin.Unit> r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sticker.slideslip.CategoryEffectEditSource.LJJIJ(com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel, boolean, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CategoryEffectEditSource(Lazy<? extends C0G6O> filter, Lazy<? extends C0G6C> pin, Lazy<? extends InterfaceC414560G7f> categoryPreProcessor, Lazy<? extends InterfaceC413960G4x> categoryPostProcessor, List<? extends EffectCategoryModel> defaultCategories, PropInfoData propInfoData, String str) {
        super(propInfoData, str, defaultCategories, filter, pin, categoryPreProcessor, categoryPostProcessor, false);
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(pin, "pin");
        Intrinsics.checkNotNullParameter(categoryPreProcessor, "categoryPreProcessor");
        Intrinsics.checkNotNullParameter(categoryPostProcessor, "categoryPostProcessor");
        Intrinsics.checkNotNullParameter(defaultCategories, "defaultCategories");
        this.LJJIJ = filter;
        this.LJJIJIIJI = pin;
        this.LJJIJIIJIL = categoryPreProcessor;
        this.LJJIJIL = categoryPostProcessor;
        this.LJJIJL = defaultCategories;
        this.LJJIJLIJ = MutexKt.Mutex$default(false, 1, null);
    }
}
