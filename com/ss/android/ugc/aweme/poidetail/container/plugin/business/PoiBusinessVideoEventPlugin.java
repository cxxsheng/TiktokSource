package com.ss.android.ugc.aweme.poidetail.container.plugin.business;

import X.C0Y1C;
import X.C0Y1L;
import X.C166S;
import X.C1906430zbK;
import X.C1908970zfQ;
import X.C1909100zfd;
import X.C1909120zff;
import X.C1910320zhb;
import X.C1911490zjU;
import X.C21629419e5;
import X.C2263808nB;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.ies.ugc.aweme.dito.baseview.DitoStickLayout;
import com.bytedance.ies.ugc.aweme.dito.core.DitoFragment;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.interact.AbstractInteractBehavior;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoExtUtilsKt;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.flowfeed.utils.p;
import com.ss.android.ugc.aweme.flowfeed.utils.q;
import com.ss.android.ugc.aweme.poi.coi.model.RelationPoiCommonItem;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import com.ss.android.ugc.aweme.poidetail.container.plugin.PoiDetailBizContainerPlugin;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.vivo.push.BuildConfig;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PoiBusinessVideoEventPlugin extends PoiDetailBizContainerPlugin {
    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJII(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        EventBusWrapper.register(this);
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.plugin.AbsDitoLifeCyclePlugin
    public final void LJIIIIZZ(C1906430zbK lifeData) {
        Intrinsics.checkNotNullParameter(lifeData, "lifeData");
        EventBusWrapper.unregister(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C21629419e5 event) throws JSONException {
        Object next;
        C1910320zhb c1910320zhb;
        String aid;
        boolean zAreEqual;
        String aid2;
        String aid3;
        Aweme awemeInfo;
        String aid4;
        Aweme aweme;
        String str;
        Object next2;
        Aweme awemeById;
        Aweme aweme2;
        String aid5;
        boolean zAreEqual2;
        String aid6;
        Aweme aweme3;
        Object next3;
        Aweme aweme4;
        p pVar;
        int i;
        DitoStickLayout ditoStickLayoutAW;
        String aid7;
        String aid8;
        boolean zAreEqual3;
        String aid9;
        String aid10;
        String aid11;
        String aid12;
        String aid13;
        String aid14;
        Aweme awemeInfo2;
        String subType;
        String aid15;
        String aid16;
        Aweme aweme5;
        Intrinsics.checkNotNullParameter(event, "event");
        int i2 = event.LIZ;
        int height = 0;
        String str2 = null;
        Object objLIZJ = null;
        str2 = null;
        if (i2 != 2) {
            if (i2 != 13) {
                if (i2 == 21) {
                    Object obj = event.LIZIZ;
                    if (obj instanceof Aweme) {
                        aweme3 = (Aweme) obj;
                    } else {
                        aweme3 = null;
                    }
                    List<BaseDitoModel<?>> listLJFF = DitoExtUtilsKt.LJFF(LJ());
                    Iterator<T> it = listLJFF.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next3 = it.next();
                            BaseDitoModel baseDitoModel = (BaseDitoModel) next3;
                            if (baseDitoModel instanceof C1908970zfQ) {
                                Aweme aweme6 = (Aweme) baseDitoModel.LIZJ();
                                if (aweme6 != null) {
                                    aid7 = aweme6.getAid();
                                } else {
                                    aid7 = null;
                                }
                                if (aweme3 != null) {
                                    aid8 = aweme3.getAid();
                                } else {
                                    aid8 = null;
                                }
                                zAreEqual3 = Intrinsics.areEqual(aid7, aid8);
                            } else if (baseDitoModel instanceof C2263808nB) {
                                Aweme aweme7 = (Aweme) baseDitoModel.LIZJ();
                                if (aweme7 != null) {
                                    aid9 = aweme7.getAid();
                                } else {
                                    aid9 = null;
                                }
                                if (aweme3 != null) {
                                    aid10 = aweme3.getAid();
                                } else {
                                    aid10 = null;
                                }
                                zAreEqual3 = Intrinsics.areEqual(aid9, aid10);
                            } else if (baseDitoModel instanceof C166S) {
                                Aweme aweme8 = (Aweme) baseDitoModel.LIZJ();
                                if (aweme8 != null) {
                                    aid11 = aweme8.getAid();
                                } else {
                                    aid11 = null;
                                }
                                if (aweme3 != null) {
                                    aid12 = aweme3.getAid();
                                } else {
                                    aid12 = null;
                                }
                                zAreEqual3 = Intrinsics.areEqual(aid11, aid12);
                            } else if (baseDitoModel instanceof C1909120zff) {
                                PoiUgcFeedItem poiUgcFeedItem = (PoiUgcFeedItem) baseDitoModel.LIZJ();
                                if (poiUgcFeedItem != null && (awemeInfo2 = poiUgcFeedItem.getAwemeInfo()) != null) {
                                    aid13 = awemeInfo2.getAid();
                                } else {
                                    aid13 = null;
                                }
                                if (aweme3 != null) {
                                    aid14 = aweme3.getAid();
                                } else {
                                    aid14 = null;
                                }
                                zAreEqual3 = Intrinsics.areEqual(aid13, aid14);
                            } else if (baseDitoModel instanceof C1909100zfd) {
                                DitoNode ditoNode = baseDitoModel.LIZIZ.LIZ;
                                if (ditoNode != null) {
                                    subType = ditoNode.getSubType();
                                } else {
                                    subType = null;
                                }
                                RelationPoiCommonItem relationPoiCommonItem = (RelationPoiCommonItem) baseDitoModel.LIZJ();
                                if (relationPoiCommonItem != null && (aweme5 = relationPoiCommonItem.getAweme()) != null) {
                                    aid15 = aweme5.getAid();
                                } else {
                                    aid15 = null;
                                }
                                if (aweme3 != null) {
                                    aid16 = aweme3.getAid();
                                } else {
                                    aid16 = null;
                                }
                                if (Intrinsics.areEqual(aid15, aid16)) {
                                    if (Intrinsics.areEqual(subType, "poi_detail_double_coi_cell")) {
                                        MutableLiveData mutableLiveDataLJJJJZ = LIZ().LJJJJZ(1, "coi_last_click_position");
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("coi_last_click_position", listLJFF.indexOf(baseDitoModel));
                                        mutableLiveDataLJJJJZ.setValue(jSONObject);
                                    }
                                }
                            } else {
                                continue;
                            }
                            if (zAreEqual3) {
                                break;
                            }
                        } else {
                            next3 = null;
                            break;
                        }
                    }
                    BaseDitoModel baseDitoModel2 = (BaseDitoModel) next3;
                    AbstractInteractBehavior<? extends View> abstractInteractBehaviorDW = LJ().a.dW();
                    if (abstractInteractBehaviorDW != null) {
                        abstractInteractBehaviorDW.LJIIIZ();
                    }
                    DitoFragment ditoFragmentLIZIZ = LIZIZ();
                    if (ditoFragmentLIZIZ != null && (ditoStickLayoutAW = ditoFragmentLIZIZ.aW()) != null) {
                        height = ditoStickLayoutAW.getHeight();
                    }
                    LJ().g.LJLIIL().setValue(new C1911490zjU(baseDitoModel2, height, true, 0.0f, 0, false, false, false, null, BuildConfig.VERSION_CODE));
                    Object obj2 = event.LIZIZ;
                    if ((obj2 instanceof Aweme) && (aweme4 = (Aweme) obj2) != null) {
                        String strLIZ = p.LIZ(event.LIZJ, aweme4.getAid());
                        q qVar = q.a.LIZ;
                        if (qVar == null || (pVar = qVar.LIZJ(strLIZ)) == null) {
                            pVar = new p(aweme4, new C0Y1C(1), strLIZ);
                        }
                        pVar.LJI = C0Y1L.LIZIZ().LIZ();
                        C0Y1L.LIZIZ().LIZLLL(null);
                        if (event.LJIIIZ) {
                            i = 4;
                        } else {
                            i = 3;
                        }
                        pVar.LIZIZ = i;
                        pVar.LIZLLL = event.LJFF;
                        qVar.LIZLLL(pVar, strLIZ);
                        return;
                    }
                    return;
                }
                return;
            }
            Object obj3 = event.LIZIZ;
            if (obj3 instanceof String) {
                str = (String) obj3;
            } else {
                str = null;
            }
            Iterator<T> it2 = DitoExtUtilsKt.LJFF(LJ()).iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    BaseDitoModel baseDitoModel3 = (BaseDitoModel) next2;
                    if (baseDitoModel3 instanceof C1908970zfQ) {
                        Aweme aweme9 = (Aweme) baseDitoModel3.LIZJ();
                        if (aweme9 != null) {
                            aid5 = aweme9.getAid();
                        } else {
                            aid5 = null;
                        }
                        zAreEqual2 = Intrinsics.areEqual(aid5, str);
                    } else if (baseDitoModel3 instanceof C2263808nB) {
                        Aweme aweme10 = (Aweme) baseDitoModel3.LIZJ();
                        if (aweme10 != null) {
                            aid6 = aweme10.getAid();
                        } else {
                            aid6 = null;
                        }
                        zAreEqual2 = Intrinsics.areEqual(aid6, str);
                    } else {
                        continue;
                    }
                    if (zAreEqual2) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            BaseDitoModel<?> baseDitoModel4 = (BaseDitoModel) next2;
            IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
            if (iAwemeServiceLJIJI != null && (awemeById = iAwemeServiceLJIJI.getAwemeById(str)) != null) {
                if (baseDitoModel4 != null) {
                    objLIZJ = baseDitoModel4.LIZJ();
                }
                if ((objLIZJ instanceof Aweme) && (aweme2 = (Aweme) objLIZJ) != null) {
                    aweme2.setUserDigg(awemeById.getUserDigg());
                    aweme2.setStatistics(awemeById.getStatistics());
                    aweme2.photosCurPos = awemeById.photosCurPos;
                }
            }
            LJ().g.LJLLLLLL().setValue(baseDitoModel4);
            return;
        }
        Object obj4 = event.LIZIZ;
        Iterator<T> it3 = DitoExtUtilsKt.LJFF(LJ()).iterator();
        while (true) {
            if (it3.hasNext()) {
                next = it3.next();
                BaseDitoModel baseDitoModel5 = (BaseDitoModel) next;
                if (baseDitoModel5 instanceof C1908970zfQ) {
                    Aweme aweme11 = (Aweme) baseDitoModel5.LIZJ();
                    if (aweme11 != null) {
                        aid = aweme11.getAid();
                    } else {
                        aid = null;
                    }
                    zAreEqual = Intrinsics.areEqual(aid, obj4);
                } else if (baseDitoModel5 instanceof C2263808nB) {
                    Aweme aweme12 = (Aweme) baseDitoModel5.LIZJ();
                    if (aweme12 != null) {
                        aid2 = aweme12.getAid();
                    } else {
                        aid2 = null;
                    }
                    zAreEqual = Intrinsics.areEqual(aid2, obj4);
                } else if (baseDitoModel5 instanceof C1909120zff) {
                    PoiUgcFeedItem poiUgcFeedItem2 = (PoiUgcFeedItem) baseDitoModel5.LIZJ();
                    if (poiUgcFeedItem2 != null && (awemeInfo = poiUgcFeedItem2.getAwemeInfo()) != null) {
                        aid3 = awemeInfo.getAid();
                    } else {
                        aid3 = null;
                    }
                    zAreEqual = Intrinsics.areEqual(aid3, obj4);
                } else if (baseDitoModel5 instanceof C1909100zfd) {
                    RelationPoiCommonItem relationPoiCommonItem2 = (RelationPoiCommonItem) baseDitoModel5.LIZJ();
                    if (relationPoiCommonItem2 != null && (aweme = relationPoiCommonItem2.getAweme()) != null) {
                        aid4 = aweme.getAid();
                    } else {
                        aid4 = null;
                    }
                    zAreEqual = Intrinsics.areEqual(aid4, obj4);
                } else {
                    continue;
                }
                if (zAreEqual) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        BaseDitoModel baseDitoModel6 = (BaseDitoModel) next;
        DitoViewModel ditoViewModelLJ = LJ();
        if (baseDitoModel6 != null && (c1910320zhb = baseDitoModel6.LIZIZ) != null) {
            str2 = c1910320zhb.LIZIZ;
        }
        DitoExtUtilsKt.LJIILIIL(ditoViewModelLJ, str2);
    }
}
