package com.ss.android.ugc.aweme.video.simpreloader;

import X.C0UT0;
import X.C1232350i46;
import X.C13J7;
import X.C13MH;
import X.C20013413Cf;
import X.C20058513To;
import X.C20091813cf;
import X.C20101313eC;
import X.InterfaceC791210Uu4;
import Y.AObjectS131S0000000_40;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.rank.FeedAdVideoStrategyConfig;
import com.ss.android.ugc.aweme.commercialize.service.CommercializeFeedServiceImpl;
import com.ss.android.ugc.aweme.commercialize.service.ICommercializeFeedService;
import com.ss.android.ugc.aweme.player.sdk.smart.IADPlayTimePredictor;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;

/* loaded from: classes36.dex */
public class ADPlayTimePredictor implements IADPlayTimePredictor {
    public volatile int PlayTriggerCount;
    public volatile int preloadTriggerCount;

    public ADPlayTimePredictor() {
        if (PlayerSettingCenter.getPredictADQuickSlide().LIZLLL()) {
            C20091813cf.LJIJI.LIZ.LIZIZ(new InterfaceC791210Uu4() { // from class: X.13MI
                @Override // X.InterfaceC791210Uu4
                public final void accept(Object obj) {
                    this.a.lambda$new$1((C20058513To) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$new$1(C20058513To c20058513To) {
        triggerPredict(C1232350i46.LIZ.LIZJ(c20058513To.LIZIZ), IADPlayTimePredictor.TriggerType.Play);
    }

    public static /* synthetic */ Unit lambda$triggerPredict$0(String str) {
        C13J7.LIZ().LJJLIIIJL(str);
        return null;
    }

    private void triggerPredict(String str, IADPlayTimePredictor.TriggerType triggerType) {
        ICommercializeFeedService iCommercializeFeedServiceLJJJJZI;
        int i;
        if (!((C20013413Cf) FeedAdVideoStrategyConfig.LIZIZ.getValue()).LJII() || TextUtils.isEmpty(str) || (iCommercializeFeedServiceLJJJJZI = CommercializeFeedServiceImpl.LJJJJZI()) == null) {
            return;
        }
        if (triggerType == IADPlayTimePredictor.TriggerType.Preload) {
            i = 1;
        } else {
            i = 2;
        }
        iCommercializeFeedServiceLJJJJZI.LJIIIZ().LIZ(i, str, new AObjectS131S0000000_40(3));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.smart.IADPlayTimePredictor
    public void triggerPredict(SimVideoUrlModel simVideoUrlModel, IADPlayTimePredictor.TriggerType triggerType) {
        int iLIZJ;
        List<SimVideoUrlModel> arrayList;
        if (simVideoUrlModel != null && !TextUtils.isEmpty(simVideoUrlModel.getSourceId())) {
            String sourceId = simVideoUrlModel.getSourceId();
            C0UT0 predictADQuickSlide = PlayerSettingCenter.getPredictADQuickSlide();
            if (!predictADQuickSlide.LIZLLL()) {
                return;
            }
            int i = C13MH.LIZ[triggerType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    iLIZJ = 1;
                } else {
                    iLIZJ = predictADQuickSlide.LIZIZ();
                }
            } else {
                iLIZJ = predictADQuickSlide.LIZJ();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("triggerPredict sourceId = ");
            sb.append(sourceId);
            sb.append(",predictType = ");
            sb.append(triggerType);
            sb.append(",subListSize = ");
            sb.append(iLIZJ);
            sb.append(", des = ");
            sb.append(simVideoUrlModel.getDes());
            C20101313eC.LIZ("ADPlayTimePredictor", StringBuilderCache.release(sb));
            if (iLIZJ > 1) {
                if (triggerType == IADPlayTimePredictor.TriggerType.Preload) {
                    this.preloadTriggerCount++;
                    if (this.preloadTriggerCount > 1) {
                        int i2 = iLIZJ / 2;
                        if (this.preloadTriggerCount <= i2) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("no need triggerPredict ,preloadTriggerCount = ");
                            sb2.append(this.preloadTriggerCount);
                            sb2.append("subListSize / 2 = ");
                            sb2.append(i2);
                            C20101313eC.LIZ("ADPlayTimePredictor", StringBuilderCache.release(sb2));
                            return;
                        }
                        this.preloadTriggerCount = 1;
                    }
                } else {
                    this.PlayTriggerCount++;
                    if (this.PlayTriggerCount > 1) {
                        int i3 = iLIZJ / 2;
                        if (this.PlayTriggerCount <= i3) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("no need triggerPredict ,PlayTriggerCount = ");
                            sb3.append(this.PlayTriggerCount);
                            sb3.append("subListSize / 2 = ");
                            sb3.append(i3);
                            C20101313eC.LIZ("ADPlayTimePredictor", StringBuilderCache.release(sb3));
                            return;
                        }
                        this.PlayTriggerCount = 1;
                    }
                }
                List<SimVideoUrlModel> listLJ = C1232350i46.LIZ.LJ(sourceId);
                int i4 = 0;
                while (true) {
                    ArrayList arrayList2 = (ArrayList) listLJ;
                    if (i4 >= arrayList2.size()) {
                        break;
                    }
                    SimVideoUrlModel simVideoUrlModel2 = (SimVideoUrlModel) arrayList2.get(i4);
                    if (simVideoUrlModel2 != null && TextUtils.equals(simVideoUrlModel2.getSourceId(), sourceId)) {
                        if (i4 != -1) {
                            int iMin = Math.min(i4, arrayList2.size() - 1);
                            arrayList = arrayList2.subList(iMin, Math.min(iLIZJ + iMin, arrayList2.size()));
                        }
                    } else {
                        i4++;
                    }
                }
                arrayList = new ArrayList();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("try to triggerPredict , sourceId = ");
                sb4.append(sourceId);
                sb4.append(", sublist size = ");
                sb4.append(arrayList.size());
                C20101313eC.LIZ("ADPlayTimePredictor", StringBuilderCache.release(sb4));
                for (SimVideoUrlModel simVideoUrlModel3 : arrayList) {
                    if (simVideoUrlModel3 != null && simVideoUrlModel3.getScCategory() == 1) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("triggerPredict sourceId(t) = ");
                        sb5.append(sourceId);
                        sb5.append(", des = ");
                        sb5.append(simVideoUrlModel.getDes());
                        sb5.append(",predictType = ");
                        sb5.append(triggerType);
                        sb5.append(", sourceId = ");
                        sb5.append(simVideoUrlModel3.getSourceId());
                        sb5.append(", des = ");
                        sb5.append(simVideoUrlModel3.getDes());
                        C20101313eC.LIZ("ADPlayTimePredictor", StringBuilderCache.release(sb5));
                        triggerPredict(simVideoUrlModel3.getSourceId(), triggerType);
                    }
                }
                return;
            }
            if (simVideoUrlModel.getScCategory() == 1) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("triggerPredict sourceId = ");
                sb6.append(sourceId);
                sb6.append(",predictType = ");
                sb6.append(triggerType);
                sb6.append(", des = ");
                sb6.append(simVideoUrlModel.getDes());
                C20101313eC.LIZ("ADPlayTimePredictor", StringBuilderCache.release(sb6));
                triggerPredict(simVideoUrlModel.getSourceId(), triggerType);
            }
        }
    }
}
