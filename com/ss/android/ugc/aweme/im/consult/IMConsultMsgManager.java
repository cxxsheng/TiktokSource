package com.ss.android.ugc.aweme.im.consult;

import X.C0FF8;
import X.C1740710vI2;
import X.C1747030vSE;
import X.C1858110yLO;
import X.C1858460yLx;
import X.C1858470yLy;
import X.C1858600yMB;
import X.C1858710yMM;
import X.C20433614qh;
import X.InterfaceC1733960v79;
import X.InterfaceC1858480yLz;
import X.InterfaceC1858510yM2;
import X.InterfaceC1858560yM7;
import X.InterfaceC1858570yM8;
import X.InterfaceC1858580yM9;
import X.InterfaceC1858650yMG;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.client.LiveConsultBoxModelImpl;
import com.bytedance.ies.im.core.client.LiveUserBoxModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.live.LiveConsultBox;
import com.bytedance.im.core.live.LiveUserBox;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.consult.IMConsultMsgManager;
import com.ss.android.ugc.aweme.im.consult.rips.IMConsultCustomBoxInteract;
import com.ss.android.ugc.aweme.im.consult.rips.IMConsultStaffBoxInteract;
import com.ss.android.ugc.aweme.im.consult.session.IMConsultSession;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS561S0200000_36;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class IMConsultMsgManager {
    public static volatile boolean LIZ;
    public static InterfaceC1733960v79 LIZIZ;
    public static InterfaceC1858650yMG LIZJ;
    public static InterfaceC1858650yMG LIZLLL;
    public static InterfaceC1858480yLz LJ;
    public static InterfaceC1858480yLz LJFF;

    public static void LIZJ() {
        LiveConsultBoxModelImpl liveConsultBoxModelImplLIZ = C1858460yLx.LIZ();
        IRequestListener<LiveConsultBox> iRequestListener = new IRequestListener<LiveConsultBox>() { // from class: X.0yMC
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getConsultBox error=");
                sb.append(iMError);
                IMLog.LIZJ(StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(LiveConsultBox liveConsultBox) {
                IMConsultCustomBoxInteract iMConsultCustomBoxInteractLIZ = C1858620yMD.LIZ(liveConsultBox);
                if (iMConsultCustomBoxInteractLIZ != null) {
                    InterfaceC1858650yMG interfaceC1858650yMG = IMConsultMsgManager.LIZJ;
                    if (interfaceC1858650yMG != null) {
                        interfaceC1858650yMG.LIZ(false, iMConsultCustomBoxInteractLIZ.a, iMConsultCustomBoxInteractLIZ);
                        return;
                    }
                    return;
                }
                IMLog.LIZJ("update ConsultBox null");
            }
        };
        liveConsultBoxModelImplLIZ.getClass();
        C20433614qh.LJIILL().LLJJIJIL(iRequestListener);
        LiveUserBoxModelImpl liveUserBoxModelImplLIZ = C1858470yLy.LIZ();
        IRequestListener<LiveUserBox> iRequestListener2 = new IRequestListener<LiveUserBox>() { // from class: X.0yMA
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getConsultBox error=");
                sb.append(iMError);
                IMLog.LIZJ(StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(LiveUserBox liveUserBox) {
                boolean z;
                IMLog.i("ripsSession/consultBox", "LiveUserBoxModel onSuccess");
                IMConsultStaffBoxInteract iMConsultStaffBoxInteractLIZ = C1858600yMB.LIZ(liveUserBox);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LiveUserBoxModel onSuccess1 ");
                sb.append(iMConsultStaffBoxInteractLIZ);
                IMLog.i("ripsSession/consultBox", StringBuilderCache.release(sb));
                if (iMConsultStaffBoxInteractLIZ != null) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("LiveUserBoxModel onSuccess2 ");
                    if (IMConsultMsgManager.LIZLLL == null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb2.append(z);
                    IMLog.i("ripsSession/consultBox", StringBuilderCache.release(sb2));
                    InterfaceC1858650yMG interfaceC1858650yMG = IMConsultMsgManager.LIZLLL;
                    if (interfaceC1858650yMG != null) {
                        interfaceC1858650yMG.LIZ(false, iMConsultStaffBoxInteractLIZ.a, iMConsultStaffBoxInteractLIZ);
                        return;
                    }
                    return;
                }
                IMLog.LIZJ("getUserBox rips null");
            }
        };
        liveUserBoxModelImplLIZ.getClass();
        C20433614qh.LJIILLIIL().J1(iRequestListener2);
    }

    public static void LIZIZ() {
        if (!LIZ) {
            LIZ = true;
            PlatformAbility.LIZIZ.getLive().LJIILJJIL(C1740710vI2.LIZIZ());
            LiveConsultBoxModelImpl liveConsultBoxModelImplLIZ = C1858460yLx.LIZ();
            InterfaceC1858510yM2 interfaceC1858510yM2 = new InterfaceC1858510yM2() { // from class: com.ss.android.ugc.aweme.im.consult.IMConsultMsgManager$init$1
                @Override // X.InterfaceC1858510yM2
                public final void LJJJLL(Conversation conversation) {
                    ConversationCoreInfo coreInfo;
                    IMConsultSession iMConsultSession;
                    InterfaceC1858480yLz interfaceC1858480yLz;
                    IMBaseSession iMBaseSessionLIZJ = C1747030vSE.LIZJ(conversation, "IMConsultMsgManager", false, false);
                    if ((iMBaseSessionLIZJ instanceof IMConsultSession) && (iMConsultSession = (IMConsultSession) iMBaseSessionLIZJ) != null && (interfaceC1858480yLz = IMConsultMsgManager.LJ) != null) {
                        interfaceC1858480yLz.LIZIZ(iMConsultSession);
                    }
                    IMLog.i("consult onDeleteConversation spUid 0");
                    if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
                        IMExtKt.LJIJJLI(new ALambdaS867S0100000_36(coreInfo, 297), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                                Exception e = exc;
                                Intrinsics.checkNotNullParameter(e, "e");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                return Unit.INSTANCE;
                            }
                        });
                    }
                }

                @Override // X.InterfaceC1858510yM2
                public final void W1(Conversation conversation) {
                    IMConsultSession iMConsultSession;
                    InterfaceC1858480yLz interfaceC1858480yLz;
                    IMBaseSession iMBaseSessionLIZJ = C1747030vSE.LIZJ(conversation, "IMConsultMsgManager", false, false);
                    if ((iMBaseSessionLIZJ instanceof IMConsultSession) && (iMConsultSession = (IMConsultSession) iMBaseSessionLIZJ) != null && (interfaceC1858480yLz = IMConsultMsgManager.LJ) != null) {
                        interfaceC1858480yLz.LIZ(iMConsultSession);
                    }
                    if (conversation != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("consult onUpdateConversationInBox ");
                        sb.append(conversation.getBadgeCount() - conversation.getReadBadgeCount());
                        IMLog.i(StringBuilderCache.release(sb));
                        IMExtKt.LJIJJLI(new ALambdaS867S0100000_36(conversation, 298), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                            @Override // kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                                Exception e = exc;
                                Intrinsics.checkNotNullParameter(e, "e");
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                return Unit.INSTANCE;
                            }
                        });
                    }
                    IMConsultMsgManager.LJFF(conversation);
                }

                @Override // X.InterfaceC1858510yM2
                public final void V1(List<? extends Conversation> list, boolean z) {
                    Intrinsics.checkNotNullParameter(list, "list");
                    InterfaceC1858480yLz interfaceC1858480yLz = IMConsultMsgManager.LJ;
                    if (interfaceC1858480yLz != null) {
                        interfaceC1858480yLz.LIZLLL(IMConsultMsgManager.LIZ(list, z));
                    }
                }

                @Override // X.InterfaceC1858510yM2
                public final void y1(List<? extends Conversation> list, boolean z) {
                    Intrinsics.checkNotNullParameter(list, "list");
                    InterfaceC1858480yLz interfaceC1858480yLz = IMConsultMsgManager.LJ;
                    if (interfaceC1858480yLz != null) {
                        interfaceC1858480yLz.LIZJ(IMConsultMsgManager.LIZ(list, z));
                    }
                }
            };
            liveConsultBoxModelImplLIZ.getClass();
            ((ConcurrentHashSet) LiveConsultBoxModelImpl.LIZLLL.getValue()).add(interfaceC1858510yM2);
            LiveConsultBoxModelImpl liveConsultBoxModelImplLIZ2 = C1858460yLx.LIZ();
            InterfaceC1858570yM8 interfaceC1858570yM8 = new InterfaceC1858570yM8() { // from class: X.0yME
                @Override // X.InterfaceC1858570yM8
                public final void LIZ(LiveConsultBox liveConsultBox) {
                    if (liveConsultBox == null) {
                        InterfaceC1858650yMG interfaceC1858650yMG = IMConsultMsgManager.LIZJ;
                        if (interfaceC1858650yMG != null) {
                            interfaceC1858650yMG.LIZ(true, "cusser_custom_box", null);
                            return;
                        }
                        return;
                    }
                    IMConsultCustomBoxInteract iMConsultCustomBoxInteractLIZ = C1858620yMD.LIZ(liveConsultBox);
                    if (iMConsultCustomBoxInteractLIZ != null) {
                        InterfaceC1858650yMG interfaceC1858650yMG2 = IMConsultMsgManager.LIZJ;
                        if (interfaceC1858650yMG2 != null) {
                            interfaceC1858650yMG2.LIZ(false, iMConsultCustomBoxInteractLIZ.a, iMConsultCustomBoxInteractLIZ);
                        }
                    } else {
                        IMLog.LIZJ("update ConsultBox null");
                    }
                    IMConsultMsgManager.LJFF(liveConsultBox.LIZIZ);
                }
            };
            liveConsultBoxModelImplLIZ2.getClass();
            ((ConcurrentHashSet) LiveConsultBoxModelImpl.LIZJ.getValue()).add(interfaceC1858570yM8);
            LiveUserBoxModelImpl liveUserBoxModelImplLIZ = C1858470yLy.LIZ();
            InterfaceC1858560yM7 interfaceC1858560yM7 = new InterfaceC1858560yM7() { // from class: X.0yLw
                @Override // X.InterfaceC1858560yM7
                public final void LJJJLL(Conversation conversation) {
                    IMConsultSession iMConsultSession;
                    InterfaceC1858480yLz interfaceC1858480yLz;
                    IMBaseSession iMBaseSessionLIZJ = C1747030vSE.LIZJ(conversation, "IMConsultMsgManager", false, false);
                    if ((iMBaseSessionLIZJ instanceof IMConsultSession) && (iMConsultSession = (IMConsultSession) iMBaseSessionLIZJ) != null && (interfaceC1858480yLz = IMConsultMsgManager.LJFF) != null) {
                        interfaceC1858480yLz.LIZIZ(iMConsultSession);
                    }
                }

                @Override // X.InterfaceC1858560yM7
                public final void W1(Conversation conversation) {
                    IMConsultSession iMConsultSession;
                    InterfaceC1858480yLz interfaceC1858480yLz;
                    IMBaseSession iMBaseSessionLIZJ = C1747030vSE.LIZJ(conversation, "IMConsultMsgManager", false, false);
                    if ((iMBaseSessionLIZJ instanceof IMConsultSession) && (iMConsultSession = (IMConsultSession) iMBaseSessionLIZJ) != null && (interfaceC1858480yLz = IMConsultMsgManager.LJFF) != null) {
                        interfaceC1858480yLz.LIZ(iMConsultSession);
                    }
                    IMConsultMsgManager.LJ(conversation);
                }

                @Override // X.InterfaceC1858560yM7
                public final void V1(List<? extends Conversation> list, boolean z) {
                    Intrinsics.checkNotNullParameter(list, "list");
                    InterfaceC1858480yLz interfaceC1858480yLz = IMConsultMsgManager.LJFF;
                    if (interfaceC1858480yLz != null) {
                        interfaceC1858480yLz.LIZLLL(IMConsultMsgManager.LIZ(list, z));
                    }
                }

                @Override // X.InterfaceC1858560yM7
                public final void y1(List<? extends Conversation> list, boolean z) {
                    Intrinsics.checkNotNullParameter(list, "list");
                    InterfaceC1858480yLz interfaceC1858480yLz = IMConsultMsgManager.LJFF;
                    if (interfaceC1858480yLz != null) {
                        interfaceC1858480yLz.LIZJ(IMConsultMsgManager.LIZ(list, z));
                    }
                }
            };
            liveUserBoxModelImplLIZ.getClass();
            ((ConcurrentHashSet) LiveUserBoxModelImpl.LIZLLL.getValue()).add(interfaceC1858560yM7);
            LiveUserBoxModelImpl liveUserBoxModelImplLIZ2 = C1858470yLy.LIZ();
            InterfaceC1858580yM9 interfaceC1858580yM9 = new InterfaceC1858580yM9() { // from class: com.ss.android.ugc.aweme.im.consult.IMConsultMsgManager$init$4
                @Override // X.InterfaceC1858580yM9
                public final void LIZ(LiveUserBox liveUserBox) {
                    ConversationCoreInfo coreInfo;
                    boolean z = true;
                    if (liveUserBox == null) {
                        InterfaceC1858650yMG interfaceC1858650yMG = IMConsultMsgManager.LIZLLL;
                        if (interfaceC1858650yMG != null) {
                            interfaceC1858650yMG.LIZ(true, "consult_staff_box", null);
                            return;
                        }
                        return;
                    }
                    IMLog.i("ripsSession/consultBox", "LiveUserBoxModel onLiveUserBoxUpdate");
                    IMConsultStaffBoxInteract iMConsultStaffBoxInteractLIZ = C1858600yMB.LIZ(liveUserBox);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LiveUserBoxModel onLiveUserBoxUpdate2 ");
                    sb.append(iMConsultStaffBoxInteractLIZ);
                    IMLog.i("ripsSession/consultBox", StringBuilderCache.release(sb));
                    if (iMConsultStaffBoxInteractLIZ != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("LiveUserBoxModel onLiveUserBoxUpdate3 ");
                        if (IMConsultMsgManager.LIZLLL != null) {
                            z = false;
                        }
                        sb2.append(z);
                        IMLog.i("ripsSession/consultBox", StringBuilderCache.release(sb2));
                        InterfaceC1858650yMG interfaceC1858650yMG2 = IMConsultMsgManager.LIZLLL;
                        if (interfaceC1858650yMG2 != null) {
                            interfaceC1858650yMG2.LIZ(false, iMConsultStaffBoxInteractLIZ.a, iMConsultStaffBoxInteractLIZ);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("consult user onConsultBoxUpdate ");
                        sb3.append(iMConsultStaffBoxInteractLIZ.r);
                        IMLog.i(StringBuilderCache.release(sb3));
                        Conversation conversation = liveUserBox.LIZIZ;
                        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
                            IMExtKt.LJIJJLI(new ALambdaS561S0200000_36(coreInfo, iMConsultStaffBoxInteractLIZ, 86), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                                    Exception e = exc;
                                    Intrinsics.checkNotNullParameter(e, "e");
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                    } else {
                        IMLog.LIZJ("getUserBox rips null");
                    }
                    IMConsultMsgManager.LJ(liveUserBox.LIZIZ);
                }
            };
            liveUserBoxModelImplLIZ2.getClass();
            ((ConcurrentHashSet) LiveUserBoxModelImpl.LIZJ.getValue()).add(interfaceC1858580yM9);
            return;
        }
        IMLog.LIZJ("already init");
    }

    public static void LJ(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(coreInfo.getOwner());
            c0ff8.LIZ.LIZIZ = coreInfo.getSecOwner();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "IMConsultMsgManager-ConsumerUser";
            IMUserRepository.LJIILJJIL(userRequestParam, null);
        }
    }

    public static void LJFF(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null) {
            String str = coreInfo.getExt().get("a:s_service_provider_uid");
            String str2 = coreInfo.getExt().get("a:s_service_provider_sec_uid");
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = str;
            userRequestParam.LIZIZ = str2;
            UserRequestParam userRequestParam2 = c0ff8.LIZ;
            userRequestParam2.LJ = "IMConsultMsgManager-SPUser";
            IMUserRepository.LJIILJJIL(userRequestParam2, null);
        }
    }

    public static C1858110yLO LIZ(List list, boolean z) {
        C1858110yLO c1858110yLO = new C1858110yLO();
        c1858110yLO.LIZIZ = z;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Conversation conversation = (Conversation) it.next();
            if (conversation.isConsultChat()) {
                IMBaseSession iMBaseSessionLIZJ = C1747030vSE.LIZJ(conversation, "IMConsultMsgManager", false, false);
                if ((iMBaseSessionLIZJ instanceof IMConsultSession) && iMBaseSessionLIZJ != null) {
                    arrayList.add(iMBaseSessionLIZJ);
                }
            }
        }
        c1858110yLO.LIZ = arrayList;
        return c1858110yLO;
    }

    public static void LIZLLL(Integer num, String str, boolean z, IRequestListener iRequestListener) {
        if (str == null) {
            return;
        }
        int i = C1858710yMM.LIZ;
        if (num != null && num.intValue() == i) {
            C1858460yLx.LIZ().getClass();
            C20433614qh.LJIILL().LJJIIJZLJL(str, z, iRequestListener);
            return;
        }
        int i2 = C1858710yMM.LIZIZ;
        if (num != null && num.intValue() == i2) {
            C1858470yLy.LIZ().getClass();
            C20433614qh.LJIILLIIL().LJJIIJZLJL(str, z, iRequestListener);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("role=");
        sb.append(num);
        sb.append(" is invalid");
        IMLog.LIZJ(StringBuilderCache.release(sb));
    }
}
