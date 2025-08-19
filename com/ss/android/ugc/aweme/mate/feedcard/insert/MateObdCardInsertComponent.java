package com.ss.android.ugc.aweme.mate.feedcard.insert;

import X.C0IQZ;
import X.C1025110cfq;
import X.C19390010ml;
import X.C19390110mm;
import X.C19390210mn;
import X.C19390610mr;
import X.C19390810mt;
import X.InterfaceC1659530tB6;
import Y.AObjectS175S0100000_38;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.friends.service.MateObdCardInsertState;
import com.ss.android.ugc.aweme.mate.feedcard.MateObdFeedAddMateCardManager;
import com.ss.android.ugc.aweme.mate.feedcard.exp.MateObdFeedCardSettings;
import com.ss.android.ugc.aweme.mate.feedcard.vm.MateObdFeedAddMateCardVM;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.RelationLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes33.dex */
public final class MateObdCardInsertComponent extends AbsFeedComponent {
    public boolean j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "MateObdCardInsertComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        this.j = false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MateObdCardInsertComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RelationLog.i("MateObdCardInserter", "MateObdCardInsertComponent 监听event bus");
        EventBusWrapper.register(this);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMateObdRequestEvent(C0IQZ event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i == 1 || i == 4) {
            C19390610mr.LIZ(FluencyScene.OBD_PAGE_SHOW);
            C19390810mt.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (!this.j) {
            MateObdCardInsertState mateObdCardInsertState = C19390810mt.LIZ;
            LifecycleOwner lifecycleOwner = C1025110cfq.LIZIZ;
            if (lifecycleOwner == null) {
                C19390810mt.LIZ = MateObdCardInsertState.DECISION_NO_INSERT;
            } else {
                RelationLog.i("MateObdCardInserter", "observeObdDataState");
                MateObdFeedAddMateCardManager mateObdFeedAddMateCardManager = MateObdFeedAddMateCardManager.LIZ;
                Observer<MateObdFeedAddMateCardVM.RequestState> observer = new Observer<MateObdFeedAddMateCardVM.RequestState>() { // from class: X.10mu
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj) {
                        int size;
                        Integer numValueOf;
                        InterfaceC1023790cdi interfaceC1023790cdiLIZJ;
                        MateObdCardInsertState mateObdCardInsertState2;
                        List<Aweme> listCt;
                        List<Aweme> listCt2;
                        List<Aweme> listCt3;
                        MateObdFeedAddMateCardVM.RequestState requestState = (MateObdFeedAddMateCardVM.RequestState) obj;
                        if (requestState != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("观察obd卡推人数据返回值，state=");
                            sb.append(requestState.name());
                            RelationLog.i("MateObdCardInserter", StringBuilderCache.release(sb));
                            if (C19390810mt.LIZ == MateObdCardInsertState.DECISION_MAKING_WAIT_REC) {
                                if (requestState == MateObdFeedAddMateCardVM.RequestState.Fail) {
                                    MateObdCardInsertState mateObdCardInsertState3 = C19390810mt.LIZ;
                                    C19390810mt.LIZ = MateObdCardInsertState.DECISION_NO_INSERT;
                                } else if (requestState == MateObdFeedAddMateCardVM.RequestState.Success) {
                                    if (C19390810mt.LIZJ()) {
                                        RelationLog.i("MateObdCardInserter", "insertWhenDataFetched 实验频控不允许插入");
                                        mateObdCardInsertState2 = MateObdCardInsertState.DECISION_NO_INSERT;
                                    } else {
                                        InterfaceC1023790cdi interfaceC1023790cdiLIZJ2 = C1025110cfq.LIZJ();
                                        int size2 = -1;
                                        if (interfaceC1023790cdiLIZJ2 != null && (listCt3 = interfaceC1023790cdiLIZJ2.ct(C19390810mt.LIZJ)) != null) {
                                            size = listCt3.size();
                                        } else {
                                            size = -1;
                                        }
                                        if (size <= MateObdFeedCardSettings.LIZIZ()) {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("insertWhenDataFetched dataSize=");
                                            InterfaceC1023790cdi interfaceC1023790cdiLIZJ3 = C1025110cfq.LIZJ();
                                            if (interfaceC1023790cdiLIZJ3 != null && (listCt2 = interfaceC1023790cdiLIZJ3.ct(C19390810mt.LIZJ)) != null) {
                                                size2 = listCt2.size();
                                            }
                                            sb2.append(size2);
                                            RelationLog.i("MateObdCardInserter", StringBuilderCache.release(sb2));
                                            mateObdCardInsertState2 = MateObdCardInsertState.DECISION_MAKING_WAIT_FEED;
                                        } else {
                                            MateObdFeedAddMateCardManager mateObdFeedAddMateCardManager2 = MateObdFeedAddMateCardManager.LIZ;
                                            if (((ArrayList) ((MateObdFeedAddMateCardVM) MateObdFeedAddMateCardManager.LIZIZ.getValue()).c).size() == 0) {
                                                RelationLog.i("MateObdCardInserter", "insertWhenDataFetched 推人数据为0");
                                                mateObdCardInsertState2 = MateObdCardInsertState.DECISION_NO_INSERT;
                                            } else {
                                                InterfaceC1023790cdi interfaceC1023790cdiLIZJ4 = C1025110cfq.LIZJ();
                                                if (interfaceC1023790cdiLIZJ4 != null && (listCt = interfaceC1023790cdiLIZJ4.ct(C19390810mt.LIZJ)) != null) {
                                                    Iterator<Aweme> it = listCt.iterator();
                                                    int i = 0;
                                                    while (true) {
                                                        if (!it.hasNext()) {
                                                            break;
                                                        }
                                                        Aweme next = it.next();
                                                        if (next != null && next.getAwemeType() == 4022) {
                                                            size2 = i;
                                                            break;
                                                        }
                                                        i++;
                                                    }
                                                    numValueOf = Integer.valueOf(size2);
                                                } else {
                                                    numValueOf = null;
                                                }
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("addCardIfNoInserted 是否已经插入 position=");
                                                sb3.append(numValueOf);
                                                RelationLog.i("MateObdCardInserter", StringBuilderCache.release(sb3));
                                                if ((numValueOf == null || numValueOf.intValue() < 0) && (interfaceC1023790cdiLIZJ = C1025110cfq.LIZJ()) != null) {
                                                    interfaceC1023790cdiLIZJ.rN(C19390810mt.LIZ(), MateObdFeedCardSettings.LIZIZ(), 0, C19390810mt.LIZJ);
                                                }
                                                mateObdCardInsertState2 = MateObdCardInsertState.DECISION_INSERT;
                                            }
                                        }
                                    }
                                    C19390810mt.LIZ = mateObdCardInsertState2;
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("observeRecData 数据返回插入结果currentInsertState=");
                                    sb4.append(C19390810mt.LIZ.name());
                                    sb4.append(", needNotifyNoInsert=");
                                    sb4.append(C19390810mt.LIZIZ);
                                    RelationLog.i("MateObdCardInserter", StringBuilderCache.release(sb4));
                                }
                                MateObdCardInsertState mateObdCardInsertState4 = C19390810mt.LIZ;
                                if (C19390810mt.LIZ == MateObdCardInsertState.DECISION_NO_INSERT && C19390810mt.LIZIZ) {
                                    EventBusWrapper.post(new Object() { // from class: X.0cdh
                                    });
                                    C19390810mt.LIZIZ = false;
                                }
                            }
                        }
                    }
                };
                MateObdFeedAddMateCardVM mateObdFeedAddMateCardVM = (MateObdFeedAddMateCardVM) MateObdFeedAddMateCardManager.LIZIZ.getValue();
                mateObdFeedAddMateCardVM.getClass();
                ((LiveData) mateObdFeedAddMateCardVM.b.getValue()).observe(lifecycleOwner, observer);
                MateObdFeedAddMateCardManager.LIZ().observe(lifecycleOwner, new AObjectS175S0100000_38(MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C19390110mm.LIZ, FluencyScene.OBD_CARD_DISLIKE), TuplesKt.to(C19390210mn.LIZ, FluencyScene.OBD_CARD_SELECTED), TuplesKt.to(C19390010ml.LIZ, FluencyScene.OBD_CARD_CLICK_ADD_MATE)), 244));
            }
            this.j = true;
        }
    }
}
