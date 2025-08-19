package com.ss.android.ugc.aweme.tools.beauty.manager;

import X.C0LYB;
import X.C1393010mFE;
import X.C1393560mG7;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.tools.beauty.BeautyCategory;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.manager.PrimaryPanelBeautySource$initComposerNodes$2$list$1", f = "PrimaryPanelBeautySource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class PrimaryPanelBeautySource$initComposerNodes$2$list$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LikeSetArrayList<BeautyComposerInfo>>, Object> {
    public final /* synthetic */ ArrayList<BeautyCategory> $result;
    public int label;
    public final /* synthetic */ PrimaryPanelBeautySource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PrimaryPanelBeautySource$initComposerNodes$2$list$1(PrimaryPanelBeautySource primaryPanelBeautySource, ArrayList<BeautyCategory> arrayList, Continuation<? super PrimaryPanelBeautySource$initComposerNodes$2$list$1> continuation) {
        super(2, continuation);
        this.this$0 = primaryPanelBeautySource;
        this.$result = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PrimaryPanelBeautySource$initComposerNodes$2$list$1(this.this$0, this.$result, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super LikeSetArrayList<BeautyComposerInfo>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object next;
        Object next2;
        List<ComposerBeauty> childList;
        Object next3;
        Object next4;
        List<ComposerBeauty> childList2;
        Object next5;
        List<ComposerBeauty> childList3;
        Object next6;
        List<ComposerBeauty> beautyList;
        Object next7;
        BeautyCategory next8;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PrimaryPanelBeautySource primaryPanelBeautySource = this.this$0;
            ArrayList<BeautyCategory> arrayList = this.$result;
            primaryPanelBeautySource.getClass();
            Iterator<BeautyCategory> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().setSelected(false);
            }
            Iterator<BeautyCategory> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                for (ComposerBeauty composerBeauty : it2.next().getBeautyList()) {
                    if (composerBeauty.isBeautyMode()) {
                        List<ComposerBeauty> childList4 = composerBeauty.getChildList();
                        if (childList4 != null) {
                            Iterator<T> it3 = childList4.iterator();
                            while (it3.hasNext()) {
                                PrimaryPanelBeautySource.LJJJLZIJ((ComposerBeauty) it3.next());
                            }
                        }
                    } else {
                        PrimaryPanelBeautySource.LJJJLZIJ(composerBeauty);
                    }
                }
            }
            String strLJIIIZ = primaryPanelBeautySource.LIZ.LJIIIZ(primaryPanelBeautySource.LJJIIJ);
            if (strLJIIIZ != null) {
                Iterator<BeautyCategory> it4 = arrayList.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next8 = it4.next();
                        if (Intrinsics.areEqual(next8.getCategoryResponse().getId(), strLJIIIZ)) {
                            break;
                        }
                    } else {
                        next8 = null;
                        break;
                    }
                }
                BeautyCategory beautyCategory = next8;
                if (beautyCategory != null) {
                    beautyCategory.setSelected(true);
                } else {
                    PrimaryPanelBeautySource.LJLI(arrayList);
                }
            } else {
                PrimaryPanelBeautySource.LJLI(arrayList);
            }
            Iterator<BeautyCategory> it5 = arrayList.iterator();
            while (it5.hasNext()) {
                BeautyCategory next9 = it5.next();
                if (C0LYB.LIZ(next9) && !primaryPanelBeautySource.LIZ.LIZ() && next9 != null && (beautyList = next9.getBeautyList()) != null) {
                    String strLJIIJ = primaryPanelBeautySource.LIZ.LJIIJ(primaryPanelBeautySource.LJJIIJ, next9.getCategoryResponse().getId());
                    if (strLJIIJ != null && strLJIIJ.length() != 0) {
                        Iterator<T> it6 = beautyList.iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                next7 = it6.next();
                                if (Intrinsics.areEqual(((ComposerBeauty) next7).getCategoryExtra().getCategoryId(), strLJIIJ)) {
                                    break;
                                }
                            } else {
                                next7 = null;
                                break;
                            }
                        }
                        ComposerBeauty composerBeauty2 = (ComposerBeauty) next7;
                        if (composerBeauty2 != null) {
                            composerBeauty2.setSelected(true);
                        } else {
                            PrimaryPanelBeautySource.LJL(beautyList);
                        }
                    } else {
                        PrimaryPanelBeautySource.LJL(beautyList);
                    }
                }
            }
            Iterator<BeautyCategory> it7 = arrayList.iterator();
            while (it7.hasNext()) {
                BeautyCategory next10 = it7.next();
                if (C0LYB.LIZ(next10) && next10 != null) {
                    for (ComposerBeauty composerBeauty3 : next10.getBeautyList()) {
                        String strLJII = primaryPanelBeautySource.LIZ.LJII(primaryPanelBeautySource.LJJIIJ, composerBeauty3.getCategoryExtra().getCategoryId());
                        if (strLJII != null && strLJII.length() != 0 && (childList3 = composerBeauty3.getChildList()) != null) {
                            Iterator<T> it8 = childList3.iterator();
                            while (true) {
                                if (it8.hasNext()) {
                                    next6 = it8.next();
                                    if (Intrinsics.areEqual(((ComposerBeauty) next6).getEffect().getEffectId(), strLJII)) {
                                        break;
                                    }
                                } else {
                                    next6 = null;
                                    break;
                                }
                            }
                            ComposerBeauty composerBeauty4 = (ComposerBeauty) next6;
                            if (composerBeauty4 != null) {
                                composerBeauty4.setSelected(true);
                            }
                        }
                        List<ComposerBeauty> childList5 = composerBeauty3.getChildList();
                        if (childList5 != null) {
                            Iterator<T> it9 = childList5.iterator();
                            while (it9.hasNext()) {
                                primaryPanelBeautySource.LJJJJL((ComposerBeauty) it9.next());
                            }
                        }
                    }
                }
            }
            Iterator<BeautyCategory> it10 = arrayList.iterator();
            while (it10.hasNext()) {
                BeautyCategory next11 = it10.next();
                if (C0LYB.LIZ(next11) && next11 != null) {
                    Iterator<T> it11 = next11.getBeautyList().iterator();
                    while (it11.hasNext()) {
                        List<ComposerBeauty> childList6 = ((ComposerBeauty) it11.next()).getChildList();
                        if (childList6 != null) {
                            for (ComposerBeauty composerBeauty5 : childList6) {
                                if (composerBeauty5.isCollectionType() && (childList2 = composerBeauty5.getChildList()) != null && !childList2.isEmpty()) {
                                    String strLJIJ = primaryPanelBeautySource.LIZ.LJIJ(composerBeauty5, primaryPanelBeautySource.LJJIIJ);
                                    if (strLJIJ != null && strLJIJ.length() != 0) {
                                        Iterator<T> it12 = childList2.iterator();
                                        while (true) {
                                            if (it12.hasNext()) {
                                                next5 = it12.next();
                                                if (Intrinsics.areEqual(((ComposerBeauty) next5).getEffect().getResourceId(), strLJIJ)) {
                                                    break;
                                                }
                                            } else {
                                                next5 = null;
                                                break;
                                            }
                                        }
                                        ComposerBeauty composerBeauty6 = (ComposerBeauty) next5;
                                        if (composerBeauty6 != null) {
                                            composerBeauty6.setSelected(true);
                                            primaryPanelBeautySource.LJJJJL(composerBeauty6);
                                        } else {
                                            PrimaryPanelBeautySource.LJJZZI(primaryPanelBeautySource, childList2);
                                        }
                                    } else {
                                        PrimaryPanelBeautySource.LJJZZI(primaryPanelBeautySource, childList2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Iterator<BeautyCategory> it13 = arrayList.iterator();
            while (it13.hasNext()) {
                BeautyCategory next12 = it13.next();
                if (!C0LYB.LIZ(next12)) {
                    if (next12.getBeautyCategoryExtra().getExclusive()) {
                        String strLJIILIIL = primaryPanelBeautySource.LIZ.LJIILIIL(primaryPanelBeautySource.LJJIIJ, next12.getCategoryResponse().getId());
                        if (strLJIILIIL != null && strLJIILIIL.length() != 0) {
                            Iterator<T> it14 = next12.getBeautyList().iterator();
                            while (true) {
                                if (it14.hasNext()) {
                                    next4 = it14.next();
                                    if (Intrinsics.areEqual(((ComposerBeauty) next4).getEffect().getEffectId(), strLJIILIIL)) {
                                        break;
                                    }
                                } else {
                                    next4 = null;
                                    break;
                                }
                            }
                            ComposerBeauty composerBeauty7 = (ComposerBeauty) next4;
                            if (composerBeauty7 != null) {
                                composerBeauty7.setSelected(true);
                            } else {
                                PrimaryPanelBeautySource.LJJZZIII(next12.getBeautyList());
                            }
                        } else {
                            PrimaryPanelBeautySource.LJJZZIII(next12.getBeautyList());
                        }
                    } else {
                        Iterator<T> it15 = next12.getBeautyList().iterator();
                        while (it15.hasNext()) {
                            primaryPanelBeautySource.LJJJJL((ComposerBeauty) it15.next());
                        }
                    }
                }
            }
            Iterator<BeautyCategory> it16 = arrayList.iterator();
            while (it16.hasNext()) {
                for (ComposerBeauty composerBeauty8 : it16.next().getBeautyList()) {
                    if (composerBeauty8.isCollectionType() && (childList = composerBeauty8.getChildList()) != null && !childList.isEmpty()) {
                        String strLJJIIJ = primaryPanelBeautySource.LJJIIJ(composerBeauty8);
                        if (strLJJIIJ != null && strLJJIIJ.length() != 0) {
                            Iterator<T> it17 = childList.iterator();
                            while (true) {
                                if (it17.hasNext()) {
                                    next3 = it17.next();
                                    if (Intrinsics.areEqual(((ComposerBeauty) next3).getEffect().getResourceId(), strLJJIIJ)) {
                                        break;
                                    }
                                } else {
                                    next3 = null;
                                    break;
                                }
                            }
                            ComposerBeauty composerBeauty9 = (ComposerBeauty) next3;
                            if (composerBeauty9 != null) {
                                composerBeauty9.setSelected(true);
                                primaryPanelBeautySource.LJJJJL(composerBeauty9);
                            } else {
                                PrimaryPanelBeautySource.LJJZ(primaryPanelBeautySource, childList);
                            }
                        } else {
                            PrimaryPanelBeautySource.LJJZ(primaryPanelBeautySource, childList);
                        }
                    }
                }
            }
            PrimaryPanelBeautySource primaryPanelBeautySource2 = this.this$0;
            ArrayList<BeautyCategory> arrayList2 = this.$result;
            primaryPanelBeautySource2.getClass();
            Iterator<BeautyCategory> it18 = arrayList2.iterator();
            while (it18.hasNext()) {
                for (ComposerBeauty composerBeauty10 : it18.next().getBeautyList()) {
                    Effect effect = composerBeauty10.getEffect();
                    C1393560mG7 c1393560mG7 = primaryPanelBeautySource2.LJIJ;
                    String resourceId = effect.getResourceId();
                    List<String> tags = effect.getTags();
                    if (tags == null) {
                        tags = new ArrayList<>();
                    }
                    composerBeauty10.setShowRedDot(c1393560mG7.LIZ(resourceId, effect.getTagsUpdatedAt(), tags));
                }
            }
            PrimaryPanelBeautySource primaryPanelBeautySource3 = this.this$0;
            ArrayList<BeautyCategory> arrayList3 = this.$result;
            primaryPanelBeautySource3.getClass();
            Iterator<BeautyCategory> it19 = arrayList3.iterator();
            while (it19.hasNext()) {
                BeautyCategory next13 = it19.next();
                if (C0LYB.LIZ(next13)) {
                    Iterator<T> it20 = next13.getBeautyList().iterator();
                    while (it20.hasNext()) {
                        List<ComposerBeauty> childList7 = ((ComposerBeauty) it20.next()).getChildList();
                        if (childList7 != null) {
                            Iterator<T> it21 = childList7.iterator();
                            while (it21.hasNext()) {
                                PrimaryPanelBeautySource.LJLILLLLZI((ComposerBeauty) it21.next(), primaryPanelBeautySource3);
                            }
                        }
                    }
                } else {
                    Iterator<T> it22 = next13.getBeautyList().iterator();
                    while (it22.hasNext()) {
                        PrimaryPanelBeautySource.LJLILLLLZI((ComposerBeauty) it22.next(), primaryPanelBeautySource3);
                    }
                }
            }
            C1393010mFE.LIZ(this.this$0.LJFF, Boxing.boxBoolean(true));
            ArrayList arrayList4 = new ArrayList();
            PrimaryPanelBeautySource primaryPanelBeautySource4 = this.this$0;
            ArrayList<BeautyCategory> arrayList5 = this.$result;
            primaryPanelBeautySource4.getClass();
            Iterator<BeautyCategory> it23 = arrayList5.iterator();
            while (it23.hasNext()) {
                BeautyCategory next14 = it23.next();
                if (C0LYB.LIZ(next14)) {
                    Iterator<T> it24 = next14.getBeautyList().iterator();
                    while (true) {
                        if (it24.hasNext()) {
                            next = it24.next();
                            if (((ComposerBeauty) next).getSelected()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty11 = (ComposerBeauty) next;
                    if (composerBeauty11 != null) {
                        if (primaryPanelBeautySource4.LIZIZ.getBeautyEffectOptimize()) {
                            composerBeauty11.setAdd2Nodes(true);
                        }
                        List<ComposerBeauty> childList8 = composerBeauty11.getChildList();
                        if (childList8 != null) {
                            Iterator<T> it25 = childList8.iterator();
                            while (it25.hasNext()) {
                                PrimaryPanelBeautySource.LJJLIIIJILLIZJL((ComposerBeauty) it25.next(), primaryPanelBeautySource4, arrayList4);
                            }
                        }
                    }
                } else if (next14.getBeautyCategoryExtra().getExclusive()) {
                    Iterator<T> it26 = next14.getBeautyList().iterator();
                    while (true) {
                        if (it26.hasNext()) {
                            next2 = it26.next();
                            if (((ComposerBeauty) next2).getSelected()) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty12 = (ComposerBeauty) next2;
                    if (composerBeauty12 != null) {
                        PrimaryPanelBeautySource.LJJLIIIJ(composerBeauty12, primaryPanelBeautySource4, arrayList4);
                    }
                } else {
                    Iterator<T> it27 = next14.getBeautyList().iterator();
                    while (it27.hasNext()) {
                        PrimaryPanelBeautySource.LJJLIIIJILLIZJL((ComposerBeauty) it27.next(), primaryPanelBeautySource4, arrayList4);
                    }
                }
            }
            if (this.this$0.LIZIZ.getBeautyEffectOptimize()) {
                this.this$0.LJJLIL(this.$result);
            }
            LikeSetArrayList<BeautyComposerInfo> likeSetArrayList = new LikeSetArrayList<>();
            this.this$0.LJLIIIL(arrayList4, likeSetArrayList);
            return likeSetArrayList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
