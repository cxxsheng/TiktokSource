package com.bytedance.android.livesdk.vscore_impl.paidlive.scene.replay;

import X.C075J;
import X.C07NM;
import X.C07U1;
import X.C07U3;
import X.C1704406f9;
import X.C1912407Uh;
import X.C2556109tE;
import X.C289860BHp;
import X.C289910BHu;
import X.C907870Zck;
import X.InterfaceC1162704Zy;
import X.InterfaceC1913507Us;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoRef;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public /* synthetic */ class PaidReplayPrivilegeClarityScene$tryStart$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public PaidReplayPrivilegeClarityScene$tryStart$1(Object obj) {
        super(0, obj, PaidReplayPrivilegeClarityScene.class, "endTask", "endTask()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        VideoResolutionItem value;
        InterfaceC1162704Zy<VideoResolutionItem> interfaceC1162704ZyPl1;
        String string;
        String string2;
        C07U1 c07u1LLF;
        int iIntValue;
        Integer numLIZLLL;
        String strLIZ;
        VideoStateInquirer videoStateInquirer;
        Resolution resolution;
        String string3;
        final PaidReplayPrivilegeClarityScene paidReplayPrivilegeClarityScene = (PaidReplayPrivilegeClarityScene) this.receiver;
        paidReplayPrivilegeClarityScene.LJJ("enter room watching task end.");
        VideoContext videoContext = paidReplayPrivilegeClarityScene.a.getPaidScopeDataProvider().getVideoContext();
        String strAX0 = null;
        if (videoContext != null && (videoStateInquirer = videoContext.getVideoStateInquirer()) != null && (resolution = videoStateInquirer.getResolution()) != null && (string3 = resolution.toString(VideoRef.TYPE_VIDEO)) != null) {
            value = C907870Zck.LIZIZ(string3);
        } else {
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter = paidReplayPrivilegeClarityScene.getDataCenter();
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
            if (replayDataContextLIZIZ != null && (interfaceC1162704ZyPl1 = replayDataContextLIZIZ.pl1()) != null) {
                value = interfaceC1162704ZyPl1.getValue();
            } else {
                value = null;
            }
        }
        if (value != null) {
            String key = value.getKey();
            C075J c075jLL = paidReplayPrivilegeClarityScene.LL();
            if (c075jLL != null) {
                strLIZ = c075jLL.LIZ();
            } else {
                strLIZ = null;
            }
            if (!(!Intrinsics.areEqual(key, strLIZ))) {
                paidReplayPrivilegeClarityScene.LJJ("curNotPriClarity return");
                return;
            }
        }
        if (!paidReplayPrivilegeClarityScene.LJZI()) {
            paidReplayPrivilegeClarityScene.LJJ("enablePrivilegeLogic return");
            return;
        }
        IMainEpisode iMainEpisodeLJLIL = paidReplayPrivilegeClarityScene.LJLIL();
        if (iMainEpisodeLJLIL != null) {
            string = Long.valueOf(iMainEpisodeLJLIL.getId()).toString();
        } else {
            string = null;
        }
        C2556109tE c2556109tELLD = paidReplayPrivilegeClarityScene.LLD();
        if (c2556109tELLD != null) {
            string2 = Long.valueOf(c2556109tELLD.a).toString();
        } else {
            string2 = null;
        }
        HashMap map = (HashMap) ((C289860BHp) paidReplayPrivilegeClarityScene.F.getValue()).LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append(string2);
        map.put(StringBuilderCache.release(sb), 1);
        C289860BHp c289860BHp = (C289860BHp) paidReplayPrivilegeClarityScene.F.getValue();
        c289860BHp.getClass();
        C289910BHu.LJ(c289860BHp, map);
        if (!((Boolean) paidReplayPrivilegeClarityScene.G.getValue()).booleanValue()) {
            paidReplayPrivilegeClarityScene.LJJ("not support temp watch show guide");
            InterfaceC1913507Us interfaceC1913507Us = (InterfaceC1913507Us) paidReplayPrivilegeClarityScene.getAbility(InterfaceC1913507Us.class);
            if (interfaceC1913507Us != null) {
                C1912407Uh c1912407Uh = new C1912407Uh();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("当前内容支持");
                C07U1 c07u1LLF2 = paidReplayPrivilegeClarityScene.LLF();
                if (c07u1LLF2 != null) {
                    strAX0 = c07u1LLF2.AX0();
                }
                sb2.append(strAX0);
                c1912407Uh.LIZ(StringBuilderCache.release(sb2));
                c1912407Uh.LIZIZ = "切换";
                c1912407Uh.LIZJ = new ALambdaS834S0100000_3(paidReplayPrivilegeClarityScene, 439);
                interfaceC1913507Us.hA0(c1912407Uh, true);
            }
            C07U3 c07u3 = (C07U3) paidReplayPrivilegeClarityScene.getAbility(C07U3.class);
            if (c07u3 == null) {
                return;
            }
            C075J c075jLL2 = paidReplayPrivilegeClarityScene.LL();
            if (c075jLL2 != null && (numLIZLLL = c075jLL2.LIZLLL()) != null) {
                iIntValue = numLIZLLL.intValue();
            } else {
                iIntValue = 20;
            }
            c07u3.Bf0(iIntValue, new PaidReplayPrivilegeClarityScene$endTask$2(paidReplayPrivilegeClarityScene));
            return;
        }
        if (!((Boolean) paidReplayPrivilegeClarityScene.G.getValue()).booleanValue() || (c07u1LLF = paidReplayPrivilegeClarityScene.LLF()) == null) {
            return;
        }
        c07u1LLF.E90(true, new C07NM() { // from class: X.07UQ
            @Override // X.C07NM
            public final void LIZ() {
                paidReplayPrivilegeClarityScene.LJJ("auto change to paid resolution failed ");
            }

            @Override // X.C07NM
            public final void LIZIZ() {
                paidReplayPrivilegeClarityScene.LJJ("auto change to paid resolution success start temp watch ");
                paidReplayPrivilegeClarityScene.a.getPaidScopeDataProvider().LIZJ().invoke();
                C07UR.LIZJ(paidReplayPrivilegeClarityScene.g, new C1914207Uz());
            }
        });
    }
}
