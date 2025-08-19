package com.ss.android.ugc.aweme.tools.beauty.manager;

import X.C1393010mFE;
import X.C1393170mFU;
import X.C1393560mG7;
import X.C2314321Fbf;
import com.ss.android.ugc.aweme.beauty.ComposerBeauty;
import com.ss.android.ugc.aweme.dependence.beauty.data.BeautyComposerInfo;
import com.ss.android.ugc.aweme.dependence.beauty.utils.SafeMutableLiveData;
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
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.beauty.manager.BeautySource$initComposerNodes$2$list$1", f = "BeautySource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class BeautySource$initComposerNodes$2$list$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super LikeSetArrayList<BeautyComposerInfo>>, Object> {
    public final /* synthetic */ ArrayList<BeautyCategory> $result;
    public int label;
    public final /* synthetic */ BeautySource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BeautySource$initComposerNodes$2$list$1(BeautySource beautySource, ArrayList<BeautyCategory> arrayList, Continuation<? super BeautySource$initComposerNodes$2$list$1> continuation) {
        super(2, continuation);
        this.this$0 = beautySource;
        this.$result = arrayList;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BeautySource$initComposerNodes$2$list$1(this.this$0, this.$result, continuation);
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
        BeautyCategory next5;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BeautySource beautySource = this.this$0;
            ArrayList<BeautyCategory> arrayList = this.$result;
            beautySource.getClass();
            Iterator<BeautyCategory> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().setSelected(false);
            }
            Iterator<BeautyCategory> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                for (ComposerBeauty composerBeauty : it2.next().getBeautyList()) {
                    if (composerBeauty.isCollectionType()) {
                        List<ComposerBeauty> childList2 = composerBeauty.getChildList();
                        if (childList2 != null) {
                            Iterator<T> it3 = childList2.iterator();
                            while (it3.hasNext()) {
                                BeautySource.LJJJLIIL((ComposerBeauty) it3.next());
                            }
                        }
                        BeautySource.LJJJLIIL(composerBeauty);
                    } else {
                        BeautySource.LJJJLIIL(composerBeauty);
                    }
                }
            }
            String strLJIIIZ = beautySource.LIZ.LJIIIZ(beautySource.LJJIII);
            if (strLJIIIZ != null) {
                Iterator<BeautyCategory> it4 = arrayList.iterator();
                while (true) {
                    if (it4.hasNext()) {
                        next5 = it4.next();
                        if (Intrinsics.areEqual(next5.getCategoryResponse().getId(), strLJIIIZ)) {
                            break;
                        }
                    } else {
                        next5 = null;
                        break;
                    }
                }
                BeautyCategory beautyCategory = next5;
                if (beautyCategory != null) {
                    beautyCategory.setSelected(true);
                } else {
                    BeautySource.LJJLIIIJLJLI(arrayList);
                }
            } else {
                BeautySource.LJJLIIIJLJLI(arrayList);
            }
            Iterator<BeautyCategory> it5 = arrayList.iterator();
            while (it5.hasNext()) {
                BeautyCategory next6 = it5.next();
                if (next6.getBeautyCategoryExtra().getExclusive()) {
                    String strLJIILIIL = beautySource.LIZ.LJIILIIL(beautySource.LJJIII, next6.getCategoryResponse().getId());
                    if (strLJIILIIL != null && strLJIILIIL.length() != 0) {
                        Iterator<T> it6 = next6.getBeautyList().iterator();
                        while (true) {
                            if (it6.hasNext()) {
                                next4 = it6.next();
                                if (Intrinsics.areEqual(((ComposerBeauty) next4).getEffect().getEffectId(), strLJIILIIL)) {
                                    break;
                                }
                            } else {
                                next4 = null;
                                break;
                            }
                        }
                        ComposerBeauty composerBeauty2 = (ComposerBeauty) next4;
                        if (composerBeauty2 != null) {
                            composerBeauty2.setSelected(true);
                        } else {
                            BeautySource.LJJLIIIJL(next6.getBeautyList());
                        }
                    } else {
                        BeautySource.LJJLIIIJL(next6.getBeautyList());
                    }
                } else {
                    Iterator<T> it7 = next6.getBeautyList().iterator();
                    while (it7.hasNext()) {
                        beautySource.LJJJJL((ComposerBeauty) it7.next());
                    }
                }
            }
            Iterator<BeautyCategory> it8 = arrayList.iterator();
            while (it8.hasNext()) {
                for (ComposerBeauty composerBeauty3 : it8.next().getBeautyList()) {
                    if (composerBeauty3.isCollectionType() && (childList = composerBeauty3.getChildList()) != null && !childList.isEmpty()) {
                        String strLJJJJLL = beautySource.LJJJJLL(composerBeauty3);
                        if (strLJJJJLL != null && strLJJJJLL.length() != 0) {
                            Iterator<T> it9 = childList.iterator();
                            while (true) {
                                if (it9.hasNext()) {
                                    next3 = it9.next();
                                    if (Intrinsics.areEqual(((ComposerBeauty) next3).getEffect().getResourceId(), strLJJJJLL)) {
                                        break;
                                    }
                                } else {
                                    next3 = null;
                                    break;
                                }
                            }
                            ComposerBeauty composerBeauty4 = (ComposerBeauty) next3;
                            if (composerBeauty4 != null) {
                                composerBeauty4.setSelected(true);
                                beautySource.LJJJJL(composerBeauty4);
                            } else {
                                BeautySource.LJJLIIIJJIZ(beautySource, childList);
                            }
                        } else {
                            BeautySource.LJJLIIIJJIZ(beautySource, childList);
                        }
                    }
                }
            }
            BeautySource beautySource2 = this.this$0;
            ArrayList<BeautyCategory> arrayList2 = this.$result;
            beautySource2.getClass();
            Iterator<BeautyCategory> it10 = arrayList2.iterator();
            while (it10.hasNext()) {
                for (ComposerBeauty composerBeauty5 : it10.next().getBeautyList()) {
                    Effect effect = composerBeauty5.getEffect();
                    C1393560mG7 c1393560mG7 = beautySource2.LJJ;
                    String resourceId = effect.getResourceId();
                    List<String> tags = effect.getTags();
                    if (tags == null) {
                        tags = new ArrayList<>();
                    }
                    composerBeauty5.setShowRedDot(c1393560mG7.LIZ(resourceId, effect.getTagsUpdatedAt(), tags));
                }
            }
            if (!C2314321Fbf.LIZIZ.LIZJ()) {
                BeautySource beautySource3 = this.this$0;
                ArrayList<BeautyCategory> arrayList3 = this.$result;
                beautySource3.getClass();
                Iterator<BeautyCategory> it11 = arrayList3.iterator();
                while (it11.hasNext()) {
                    for (ComposerBeauty composerBeauty6 : it11.next().getBeautyList()) {
                        if (composerBeauty6.isCollectionType()) {
                            List<ComposerBeauty> childList3 = composerBeauty6.getChildList();
                            if (childList3 != null && !childList3.isEmpty()) {
                                for (ComposerBeauty composerBeauty7 : childList3) {
                                    composerBeauty7.setDownloadState(beautySource3.LJIILJJIL.LIZJ(composerBeauty7, false));
                                }
                            }
                        } else {
                            composerBeauty6.setDownloadState(beautySource3.LJIILJJIL.LIZJ(composerBeauty6, false));
                        }
                    }
                }
            }
            C1393010mFE.LIZ(this.this$0.LJI, Boxing.boxBoolean(true));
            ArrayList arrayList4 = new ArrayList();
            BeautySource beautySource4 = this.this$0;
            ArrayList<BeautyCategory> arrayList5 = this.$result;
            beautySource4.getClass();
            Iterator<BeautyCategory> it12 = arrayList5.iterator();
            while (it12.hasNext()) {
                BeautyCategory next7 = it12.next();
                if (next7.getBeautyCategoryExtra().getExclusive()) {
                    Iterator<T> it13 = next7.getBeautyList().iterator();
                    while (true) {
                        if (it13.hasNext()) {
                            next = it13.next();
                            if (((ComposerBeauty) next).getSelected()) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    ComposerBeauty composerBeauty8 = (ComposerBeauty) next;
                    if (composerBeauty8 != null) {
                        BeautySource.LJJJLZIJ(composerBeauty8, beautySource4, arrayList4);
                    }
                } else {
                    for (ComposerBeauty composerBeauty9 : next7.getBeautyList()) {
                        if (!C1393170mFU.LJIIIIZZ(composerBeauty9)) {
                            if (beautySource4.LIZLLL(composerBeauty9)) {
                                BeautySource.LJJJLZIJ(composerBeauty9, beautySource4, arrayList4);
                            }
                        } else {
                            List<ComposerBeauty> childList4 = composerBeauty9.getChildList();
                            if (childList4 != null) {
                                Iterator<T> it14 = childList4.iterator();
                                while (true) {
                                    if (it14.hasNext()) {
                                        next2 = it14.next();
                                        if (((ComposerBeauty) next2).getSelected()) {
                                            break;
                                        }
                                    } else {
                                        next2 = null;
                                        break;
                                    }
                                }
                                ComposerBeauty composerBeauty10 = (ComposerBeauty) next2;
                                if (composerBeauty10 != null) {
                                    BeautySource.LJJJLZIJ(composerBeauty10, beautySource4, arrayList4);
                                }
                            }
                        }
                    }
                }
            }
            LikeSetArrayList likeSetArrayList = new LikeSetArrayList();
            BeautySource beautySource5 = this.this$0;
            beautySource5.LJJLI().LJ(arrayList4, new ALambdaS913S0100000_29(beautySource5, 591));
            Iterator it15 = arrayList4.iterator();
            boolean z = false;
            while (it15.hasNext()) {
                ComposerBeauty composerBeauty11 = (ComposerBeauty) it15.next();
                if (Intrinsics.areEqual(composerBeauty11.getEffect().getEffectId(), "EFFECT_ID_TYPE_FILTER")) {
                    likeSetArrayList.add(new BeautyComposerInfo("EFFECT_ID_TYPE_FILTER", "", "", ""));
                    if (composerBeauty11.needFaceDetect()) {
                        z = true;
                    }
                } else {
                    List<BeautyComposerInfo> listLJJJZ = beautySource5.LJJJZ(composerBeauty11, false, false);
                    if (!listLJJJZ.isEmpty()) {
                        composerBeauty11.setAdd2Nodes(true);
                        likeSetArrayList.addAll(listLJJJZ);
                        if (composerBeauty11.needFaceDetect()) {
                            z = true;
                        }
                    }
                }
            }
            SafeMutableLiveData<LikeSetConcurrentArrayList<ComposerBeauty>> safeMutableLiveData = beautySource5.LJIIZILJ;
            LikeSetConcurrentArrayList likeSetConcurrentArrayList = new LikeSetConcurrentArrayList();
            if (true ^ arrayList4.isEmpty()) {
                Iterator it16 = arrayList4.iterator();
                while (it16.hasNext()) {
                    Object next8 = it16.next();
                    if (next8 != null) {
                        likeSetConcurrentArrayList.add(next8);
                    }
                }
            }
            C1393010mFE.LIZ(safeMutableLiveData, likeSetConcurrentArrayList);
            beautySource5.LIZ.LJIIJJI(z);
            return likeSetArrayList;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
