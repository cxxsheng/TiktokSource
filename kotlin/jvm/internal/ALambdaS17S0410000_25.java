package kotlin.jvm.internal;

import X.C1105550ela;
import X.C1105560elb;
import X.C1105580eld;
import X.C1105590ele;
import X.C1133210fUC;
import X.C1133220fUD;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.promotion.campaign.bean.FamiliarActivityTriggerParam;
import com.ss.android.ugc.aweme.promotion.campaign.bean.FamiliarActivityTriggerResponse;
import com.ss.android.ugc.aweme.promotion.campaign.manager.SocialCampaignManager;
import com.ss.android.ugc.aweme.promotion.campaign.settings.RelationCampaignSettings;
import com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask;
import com.ss.android.ugc.aweme.ug_common.lottie.RemoteLottieView;
import com.ss.android.ugc.pendant_base.normalize.block.NormalizedLottieGuideBlock;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes19.dex */
public class ALambdaS17S0410000_25 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS17S0410000_25 aLambdaS17S0410000_25, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            ((NormalizedLottieGuideBlock) aLambdaS17S0410000_25.l3).f = ((C1133210fUC) aLambdaS17S0410000_25.l1).LIZIZ();
            DuxImageView duxImageView = ((NormalizedLottieGuideBlock) aLambdaS17S0410000_25.l3).e;
            if (duxImageView != null) {
                duxImageView.setVisibility(8);
            }
            RemoteLottieView remoteLottieView = ((NormalizedLottieGuideBlock) aLambdaS17S0410000_25.l3).d;
            if (remoteLottieView != null) {
                remoteLottieView.setVisibility(0);
            }
            if (aLambdaS17S0410000_25.z4) {
                ((RemoteLottieView) aLambdaS17S0410000_25.l2).cancelAnimation();
                ((RemoteLottieView) aLambdaS17S0410000_25.l2).setProgress(0.0f);
                ((RemoteLottieView) aLambdaS17S0410000_25.l2).playAnimation();
            } else {
                ((RemoteLottieView) aLambdaS17S0410000_25.l2).setProgress(1.0f);
            }
        } else {
            NormalizedLottieGuideBlock normalizedLottieGuideBlock = (NormalizedLottieGuideBlock) aLambdaS17S0410000_25.l3;
            normalizedLottieGuideBlock.f = null;
            normalizedLottieGuideBlock.LJJIJL(((C1133220fUD) aLambdaS17S0410000_25.l0).LIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS17S0410000_25 aLambdaS17S0410000_25, Object obj) {
        Set<Map.Entry<String, C1105560elb>> setEntrySet;
        C1105560elb c1105560elb;
        String strRelease;
        Map<String, C1105560elb> data = ((FamiliarActivityTriggerResponse) obj).getData();
        if (data != null) {
            setEntrySet = data.entrySet();
        } else {
            setEntrySet = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish: entries=");
        sb.append(setEntrySet);
        C1105550ela.LIZ(StringBuilderCache.release(sb));
        int i = 0;
        if (setEntrySet != null && !setEntrySet.isEmpty()) {
            FamiliarActivityTriggerParam familiarActivityTriggerParam = (FamiliarActivityTriggerParam) aLambdaS17S0410000_25.l2;
            Function0 function0 = (Function0) aLambdaS17S0410000_25.l0;
            Function2 function2 = (Function2) aLambdaS17S0410000_25.l3;
            Function2 function22 = (Function2) aLambdaS17S0410000_25.l1;
            boolean z = aLambdaS17S0410000_25.z4;
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                String topic = (String) entry.getKey();
                if (topic != null && !StringsKt__StringsKt.isBlank(topic) && (c1105560elb = (C1105560elb) entry.getValue()) != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("finish: topic=");
                    sb2.append(topic);
                    sb2.append(", topicResponseEntity=");
                    sb2.append(c1105560elb);
                    C1105550ela.LIZ(StringBuilderCache.release(sb2));
                    if (Intrinsics.areEqual(topic, familiarActivityTriggerParam.getTopic())) {
                        if (!familiarActivityTriggerParam.getClearTaskByBizCode() || c1105560elb.LIZIZ() == 0) {
                            function0.invoke();
                        }
                        if (function2 != null) {
                            function2.invoke(c1105560elb, familiarActivityTriggerParam.getToUserId());
                        }
                        List<String> listLJ = c1105560elb.LJ();
                        if (listLJ == null || (strRelease = listLJ.get(i)) == null) {
                            strRelease = "";
                        }
                        if (function22 != null) {
                            function22.invoke(strRelease, familiarActivityTriggerParam.getToUserId());
                        }
                        if (z && !familiarActivityTriggerParam.getNoDialog() && (!StringsKt__StringsKt.isBlank(strRelease))) {
                            SocialCampaignManager socialCampaignManager = SocialCampaignManager.LIZ;
                            Intrinsics.checkNotNullParameter(topic, "topic");
                            Map<String, String> map = SocialCampaignManager.LIZLLL;
                            String str = (String) ((LinkedHashMap) map).get(topic);
                            map.remove(topic);
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("getFEBuriedInfo: buriedInfo=");
                            sb3.append(str);
                            C1105550ela.LIZ(StringBuilderCache.release(sb3));
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("finish: buriedInfo=");
                            sb4.append(str);
                            sb4.append(", oldSchema=");
                            sb4.append(strRelease);
                            C1105550ela.LIZ(StringBuilderCache.release(sb4));
                            C1105590ele c1105590ele = (C1105590ele) RelationCampaignSettings.LIZIZ.getValue();
                            if (c1105590ele == null) {
                                c1105590ele = RelationCampaignSettings.LIZ;
                            }
                            if (!c1105590ele.LIZ()) {
                                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                                    try {
                                        strRelease = C1105580eld.LIZ(strRelease, str);
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro17.cam.ut.cam48", "merburi", "java/lang/Exception", ProfileManager.VERSION);
                                        C1105550ela.LIZ("mergeBuriedInfo error, " + e.getMessage());
                                    }
                                }
                            } else if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(strRelease);
                                sb5.append("&buriedInfo=");
                                sb5.append(str);
                                strRelease = StringBuilderCache.release(sb5);
                            }
                            C1105550ela.LIZ("finish: activity_id=" + familiarActivityTriggerParam.getActivityId() + ", topic=" + familiarActivityTriggerParam.getTopic() + ", buriedInfo=" + str + ", schema=" + strRelease + ", currentActivity=" + AppMonitor.INSTANCE.getCurrentActivity());
                            AbsSocialCampaignTask.Companion.LIZJ("schema", strRelease, familiarActivityTriggerParam.getRemindUserWhenResponseBack());
                        }
                        String strLJFF = c1105560elb.LJFF();
                        if (strLJFF != null) {
                            AbsSocialCampaignTask.Companion.LIZJ("toast", strLJFF, familiarActivityTriggerParam.getRemindUserWhenResponseBack());
                        }
                    }
                }
                i = 0;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS17S0410000_25(NormalizedLottieGuideBlock normalizedLottieGuideBlock, C1133210fUC c1133210fUC, boolean z, RemoteLottieView remoteLottieView, C1133220fUD c1133220fUD, int i) {
        super(1);
        this.$t = i;
        this.l3 = normalizedLottieGuideBlock;
        this.l1 = c1133210fUC;
        this.z4 = z;
        this.l2 = remoteLottieView;
        this.l0 = c1133220fUD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS17S0410000_25(FamiliarActivityTriggerParam familiarActivityTriggerParam, FamiliarActivityTriggerParam familiarActivityTriggerParam2, Function0<Unit> function0, Function2<? super C1105560elb, ? super String, Unit> function2, Function2<? super String, ? super String, Unit> function22, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l2 = familiarActivityTriggerParam;
        this.l0 = familiarActivityTriggerParam2;
        this.l3 = function0;
        this.l1 = function2;
        this.z4 = function22;
    }
}
