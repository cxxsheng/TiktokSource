package com.ss.android.ugc.aweme.tools.draft.repository.handlers.restore;

import X.C0TW6;
import X.C426490GhA;
import X.C429090GlM;
import X.InterfaceC426510GhC;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.effect.EffectListModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.tools.draft.utils.DraftMobUtils;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.android.ugc.tools.CukaieManifest;
import com.vivo.push.BuildConfig;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class EffectOmitDataRestoreHandler implements InterfaceC426510GhC {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(BuildConfig.VERSION_CODE));

    @Override // X.InterfaceC426510GhC
    public final void LIZJ() {
    }

    @Override // X.InterfaceC426510GhC
    public final void LIZLLL(C426490GhA params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZ(C426490GhA params) {
        ArrayList<EffectPointModel> arrayListLIZ;
        Intrinsics.checkNotNullParameter(params, "params");
        EffectListModel effectListModelLJJJI = params.LIZ.LJJJI();
        if (effectListModelLJJJI != null && (arrayListLIZ = effectListModelLJJJI.LIZ()) != null && !arrayListLIZ.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator<EffectPointModel> it = arrayListLIZ.iterator();
            while (it.hasNext()) {
                EffectPointModel next = it.next();
                Intrinsics.checkNotNull(next);
                if (!C0TW6.LIZ(r0)) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                EffectPointModel effectPointModel = (EffectPointModel) next2;
                String resDir = effectPointModel.getResDir();
                if (resDir == null || resDir.length() == 0) {
                    if (effectPointModel.getSelectedColor() == 0) {
                        if (next2 != null) {
                            return C429090GlM.LJII;
                        }
                    }
                }
            }
            return C429090GlM.LJI;
        }
        return C429090GlM.LJI;
    }

    @Override // X.InterfaceC426510GhC
    public final C429090GlM LIZIZ(final C426490GhA params, Function1<? super Integer, Unit> progressCallback) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(progressCallback, "progressCallback");
        DraftMobUtils.LJIILIIL(params.LIZ, false, "EffectOmitData", null);
        C429090GlM c429090GlM = (C429090GlM) Single.create(new SingleOnSubscribe() { // from class: X.0TWc
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(final SingleEmitter<C429090GlM> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                InterfaceC752280TWd interfaceC752280TWd = (InterfaceC752280TWd) this.LIZ.LIZ.getValue();
                final C426490GhA c426490GhA = params;
                interfaceC752280TWd.LIZ(new IFetchEffectChannelListener() { // from class: X.0TXC
                    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectChannelListener
                    public final void onFail(ExceptionResult exceptionResult) {
                        emitter.onSuccess(C0GYN.LIZ(-402, c426490GhA.LIZJ.get()));
                    }

                    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                    public final void onSuccess(EffectChannelResponse effectChannelResponse) throws Resources.NotFoundException {
                        ArrayList<EffectPointModel> arrayListLIZ;
                        String resDir;
                        EffectChannelResponse effectChannelResponse2 = effectChannelResponse;
                        EffectListModel effectListModelLJJJI = c426490GhA.LIZ.LJJJI();
                        List<EffectCategoryResponse> categoryResponseList = null;
                        if (effectListModelLJJJI != null) {
                            arrayListLIZ = effectListModelLJJJI.LIZ();
                        } else {
                            arrayListLIZ = null;
                        }
                        if (effectChannelResponse2 != null) {
                            categoryResponseList = effectChannelResponse2.getCategoryResponseList();
                        }
                        if (arrayListLIZ != null && !arrayListLIZ.isEmpty() && categoryResponseList != null && !categoryResponseList.isEmpty()) {
                            ArrayList arrayList = new ArrayList();
                            Iterator<EffectPointModel> it = arrayListLIZ.iterator();
                            while (it.hasNext()) {
                                EffectPointModel next = it.next();
                                EffectPointModel effectPointModel = next;
                                if ((!C0TW6.LIZ(effectPointModel) && ((resDir = effectPointModel.getResDir()) == null || resDir.length() == 0)) || effectPointModel.getSelectedColor() == 0) {
                                    arrayList.add(next);
                                }
                            }
                            if (!arrayList.isEmpty()) {
                                for (EffectCategoryResponse effectCategoryResponse : categoryResponseList) {
                                    List<Effect> totalEffects = effectCategoryResponse.getTotalEffects();
                                    int size = totalEffects.size();
                                    for (int i = 0; i < size; i++) {
                                        ArrayList arrayList2 = new ArrayList();
                                        Iterator it2 = arrayList.iterator();
                                        while (it2.hasNext()) {
                                            Object next2 = it2.next();
                                            if (Intrinsics.areEqual(((EffectPointModel) next2).getKey(), totalEffects.get(i).getEffectId())) {
                                                arrayList2.add(next2);
                                            }
                                        }
                                        Iterator it3 = arrayList2.iterator();
                                        while (it3.hasNext()) {
                                            EffectPointModel effectPointModel2 = (EffectPointModel) it3.next();
                                            Effect effect = totalEffects.get(i);
                                            String key = effectCategoryResponse.getKey();
                                            effectPointModel2.setName(effect.getName());
                                            effectPointModel2.setKey(effect.getEffectId());
                                            effectPointModel2.setType(1);
                                            int[] intArray = C2182671ANq.LIZIZ;
                                            if (intArray == null) {
                                                intArray = CukaieManifest.LIZ().getResources().getIntArray(R.array.__res_0x7f03001c);
                                                C2182671ANq.LIZIZ = intArray;
                                            }
                                            effectPointModel2.setSelectedColor(intArray[i % intArray.length]);
                                            effectPointModel2.setResDir(effect.getUnzipPath());
                                            effectPointModel2.setDuration(C2182711ANu.LIZIZ(effect.getTags()));
                                            effectPointModel2.setCategory(key);
                                            effectPointModel2.setExtra(effect.getExtra());
                                        }
                                    }
                                }
                            }
                        }
                        emitter.onSuccess(C429090GlM.LJI);
                    }
                });
            }
        }).blockingGet();
        DraftMobUtils.LJIILIIL(params.LIZ, true, "EffectOmitData", null);
        Intrinsics.checkNotNull(c429090GlM);
        return c429090GlM;
    }
}
