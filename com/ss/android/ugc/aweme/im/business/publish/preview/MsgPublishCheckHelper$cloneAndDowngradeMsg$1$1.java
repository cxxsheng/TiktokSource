package com.ss.android.ugc.aweme.im.business.publish.preview;

import X.C1727100uw5;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.abtest.FormatMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.abtest.IMMsgPublishConfigSetting;
import com.ss.android.ugc.aweme.im.abtest.IMPetAIMsgPublishExp;
import com.ss.android.ugc.aweme.im.abtest.ShareMergeMsgDefaultTextConfigExperiment;
import com.ss.android.ugc.aweme.im.business.publish.ActionType;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final /* synthetic */ class MsgPublishCheckHelper$cloneAndDowngradeMsg$1$1 extends FunctionReferenceImpl implements Function4<Message, Integer, Integer, Integer, Pair<? extends Boolean, ? extends String>> {
    public MsgPublishCheckHelper$cloneAndDowngradeMsg$1$1(Object obj) {
        super(4, obj, C1727100uw5.class, "shouldDowngradeMsgContent", "shouldDowngradeMsgContent(Lcom/bytedance/im/core/model/Message;III)Lkotlin/Pair;", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Pair<? extends Boolean, ? extends String> invoke(Message message, Integer num, Integer num2, Integer num3) {
        return invoke(message, num.intValue(), num2.intValue(), num3.intValue());
    }

    public final Pair<Boolean, String> invoke(Message p0, int i, int i2, int i3) {
        List list;
        Map<String, List<Integer>> mapLJII;
        List<Integer> list2;
        List list3;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        String strLIZ = ShareMergeMsgDefaultTextConfigExperiment.LIZ(i, i2);
        boolean z = true;
        if (C1727100uw5.LIZIZ(p0)) {
            p0.setRefMsg(null);
            strLIZ = IMMsgPublishConfigSetting.LIZJ().LJIJ();
        } else {
            if (i3 != ActionType.FORMAT.getValue() ? !(i3 != ActionType.PET_AI.getValue() ? (list = (List) ((Map) IMMsgPublishConfigSetting.LJI.getValue()).get(String.valueOf(i))) == null || (!list.isEmpty() && !list.contains(Integer.valueOf(i2))) : (mapLJII = IMPetAIMsgPublishExp.LIZ().LJII()) == null || (list2 = mapLJII.get(String.valueOf(i))) == null || (!list2.isEmpty() && !list2.contains(Integer.valueOf(i2)))) : !((list3 = (List) ((Map) FormatMsgPublishConfigSetting.LIZJ.getValue()).get(String.valueOf(i))) == null || (!list3.isEmpty() && !list3.contains(Integer.valueOf(i2))))) {
                z = false;
            }
            return TuplesKt.to(Boolean.valueOf(z), strLIZ);
        }
        p0.setExt(null);
        p0.setLocalExt(null);
        return TuplesKt.to(Boolean.valueOf(z), strLIZ);
    }
}
